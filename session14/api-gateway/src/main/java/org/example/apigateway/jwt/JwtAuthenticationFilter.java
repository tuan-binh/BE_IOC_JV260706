package org.example.apigateway.jwt;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.example.apigateway.routes.RouteValidator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {
    private final RouteValidator routeValidator;
    private final JwtUtils jwtUtils;
    private final AccessTokenBlacklist accessTokenBlacklist;

    @Value("${security.jwt.key-protected}")
    private String keyProtected;


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // lấy request ra để can thiệp
        ServerHttpRequest request = exchange.getRequest();

        // kiểm tra xem request này có cần xác thực hay không
        if (routeValidator.isSecured.test(request)) {
            // kiểm tra luôn header có mang theo token hay không dựa vào Header có trường là AUTHORIZATION
            if (!request.getHeaders().containsHeader("AUTHORIZATION")) {
                return onError(exchange, HttpStatus.UNAUTHORIZED);
            }

            String headers = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            if (headers != null && headers.startsWith("Bearer ")) {
                String token = headers.substring(7);

                try {

                    if (!jwtUtils.validationToken(token)) {
                        return onError(exchange, HttpStatus.UNAUTHORIZED);
                    }

                    // cần kiểm tra xem token có ở trong blacklist hay không
                    return accessTokenBlacklist.contains(token)
                            .map(revoked -> revoked ? HttpStatus.UNAUTHORIZED : HttpStatus.OK)
                            .onErrorReturn(HttpStatus.SERVICE_UNAVAILABLE)
                            .defaultIfEmpty(HttpStatus.SERVICE_UNAVAILABLE)
                            .flatMap(status -> {
                                // trường hợp lỗi
                                if(status != HttpStatus.OK) {
                                    return onError(exchange,status);
                                }

                                // trường hợp thành công
                                Claims claims = jwtUtils.extractAllClaims(token);

                                // Kiểm tra có đủ quyền hạn hay không
                                // cần đường dẫn --> lấy danh sách role cần phải có
                                String path = request.getURI().getPath();
                                List<String> requiredRoles = routeValidator.getRequiredRoles(path);

                                // lấy danh sách quyền hạn của người dùng bằng cách lấy từ claims
                                if (!requiredRoles.isEmpty()) {

                                    List<?> roles = claims.get("roles", List.class);

                                    // kiẻm tra xem có roles của người dùng hay không
                                    List<String> userRoles = roles == null
                                            ? List.of()
                                            : roles.stream().map(String.class::cast).toList();
                                    // so sánh
//                                    boolean hasPermisson = userRoles.stream().anyMatch(requiredRoles::contains);
//
//                                    if (
//                                            (!requiredRoles.isEmpty() || !userRoles.isEmpty())
//                                                    && !hasPermisson
//                                    ) {
//                                        return onError(exchange, HttpStatus.FORBIDDEN);
//                                    }

                                    if(requiredRoles.stream().noneMatch(userRoles::contains)) {
                                        return onError(exchange, HttpStatus.FORBIDDEN);
                                    }

                                    Long userId = claims.get("userId", Long.class);

                                    // modify lại request để gửi đến microservice tiếp theo
                                    ServerHttpRequest modifyRequest = exchange.getRequest().mutate()
                                            .header("X-Auth-UserId",String.valueOf(userId))
                                            .header("X-Key-Protected",keyProtected)
                                            .build();

                                    return chain.filter(exchange.mutate().request(modifyRequest).build());
                                } else {
                                    return chain.filter(exchange);
                                }
                            });


                } catch (Exception e) {
                    return onError(exchange, HttpStatus.UNAUTHORIZED);
                }
            } else {
                return onError(exchange, HttpStatus.UNAUTHORIZED);
            }
        }
        return chain.filter(exchange);
    }

    public Mono<Void> onError(ServerWebExchange exchange, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        return response.setComplete();
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
