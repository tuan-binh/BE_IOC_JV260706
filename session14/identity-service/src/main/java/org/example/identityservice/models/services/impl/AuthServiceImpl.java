package org.example.identityservice.models.services.impl;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.example.identityservice.exceptions.HttpBadRequestException;
import org.example.identityservice.exceptions.HttpNotFoundException;
import org.example.identityservice.models.constants.RoleName;
import org.example.identityservice.models.dto.requests.LoginReq;
import org.example.identityservice.models.dto.requests.RefreshReq;
import org.example.identityservice.models.dto.requests.RegisterReq;
import org.example.identityservice.models.dto.responses.JwtRes;
import org.example.identityservice.models.entities.RefreshToken;
import org.example.identityservice.models.entities.Role;
import org.example.identityservice.models.entities.User;
import org.example.identityservice.models.repositories.RefreshTokenRepository;
import org.example.identityservice.models.repositories.RoleRepository;
import org.example.identityservice.models.repositories.UserRepository;
import org.example.identityservice.models.services.AuthService;
import org.example.identityservice.security.jwt.AccessTokenBlacklist;
import org.example.identityservice.security.jwt.JwtUtils;
import org.example.identityservice.security.principal.MyUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager manager;
    private final AccessTokenBlacklist accessTokenBlacklist;

    @Override
    @Transactional
    public void register(RegisterReq req) {
        if (userRepository.findByUsername(req.username()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        Role defaultRole = roleRepository.findByRoleName(RoleName.ROLE_USER)
                .orElseThrow(() -> new IllegalStateException("Default role ROLE_USER is missing"));

        User user = User.builder()
                .fullName(req.fullName())
                .username(req.username())
                .password(passwordEncoder.encode(req.password()))
                .status(true)
                .roles(Set.of(defaultRole))
                .build();
        userRepository.save(user);
    }

    @Override
    public JwtRes login(LoginReq req) {
        Authentication authentication = manager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(req.username(), req.password())
        );
        MyUserDetails principal = (MyUserDetails) authentication.getPrincipal();
        assert principal != null;
        Set<String> roles = principal.getUser().getRoles()
                .stream().map(role -> role.getRoleName().name())
                .collect(Collectors.toSet());

        // Đây chính là mã refresh token
        String refreshToken = UUID.randomUUID().toString();

        RefreshToken entityRefresh = RefreshToken.builder()
                .refreshToken(refreshToken)
                .expiresAt(Instant.now().plus(14, ChronoUnit.DAYS))
                .isRevoked(false)
                .user(principal.getUser())
                .build();

        refreshTokenRepository.save(entityRefresh);

        return new JwtRes(
                jwtUtils.generateToken(principal),
                // đây chính là refreshtoken
                refreshToken,
                "Bearer",
                roles
        );
    }

    @Override
    public JwtRes refreshToken(RefreshReq req) {
        // tìm kiếm xem đã có refreshtoken này chưa
        RefreshToken token = refreshTokenRepository.findByRefreshToken(req.refreshToken())
                .orElseThrow(() -> new HttpNotFoundException("Refresh Token not found"));

        if (
                token.getIsRevoked().equals(true)
                        || token.getUser().getStatus().equals(false)
        ) {
            throw new HttpBadRequestException("Invalid Refresh Token");
        }

        // revoked tất cả những cái cũ
        refreshTokenRepository.revokedRefreshTokenByUserId(token.getUser().getId());
        // cấp lại 2 cái mới (access token, refreshtoken)
        String refreshToken = UUID.randomUUID().toString();

        RefreshToken entityRefresh = RefreshToken.builder()
                .refreshToken(refreshToken)
                .expiresAt(Instant.now().plus(14, ChronoUnit.DAYS))
                .isRevoked(false)
                .user(token.getUser())
                .build();

        refreshTokenRepository.save(entityRefresh);

        return new JwtRes(
                jwtUtils.generateToken(MyUserDetails.create(token.getUser())),
                // đây chính là refreshtoken
                refreshToken,
                "Bearer",
                token.getUser().getRoles().stream().map(role -> role.getRoleName().name()).collect(Collectors.toSet())
        );
    }

    @Override
    public void logout(String accessToken) {
        // có accessToken
        // có thể lấy được user id dựa vào cách parseToken ra và lấy claims ra -> lấy userId
        Claims claims = jwtUtils.parseAccessToken(accessToken);
        Long userId = claims.get("userId", Long.class);

        // vô hiệu quá tất cả refresh token của người dùng
        refreshTokenRepository.revokedRefreshTokenByUserId(userId);

        // có access token lưu nó vào redis để biết được là đã logout
        accessTokenBlacklist.revoked(accessToken, claims.getExpiration().toInstant());
    }
}
