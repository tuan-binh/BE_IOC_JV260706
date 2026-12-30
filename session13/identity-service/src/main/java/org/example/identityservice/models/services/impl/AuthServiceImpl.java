package org.example.identityservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.identityservice.models.constants.RoleName;
import org.example.identityservice.models.dto.requests.LoginReq;
import org.example.identityservice.models.dto.requests.RegisterReq;
import org.example.identityservice.models.dto.responses.JwtRes;
import org.example.identityservice.models.entities.Role;
import org.example.identityservice.models.entities.User;
import org.example.identityservice.models.repositories.RoleRepository;
import org.example.identityservice.models.repositories.UserRepository;
import org.example.identityservice.models.services.AuthService;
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

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager manager;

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

        return new JwtRes(
                jwtUtils.generateToken(principal),
                "Bearer",
                roles
        );
    }
}
