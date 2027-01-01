package org.example.apigateway.routes;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

@Component
public class RouteValidator {

    AntPathMatcher antPathMatcher = new AntPathMatcher();

    // danh sách đường dẫn ko cần quyền hạn
    public static final List<String> openAPIEndpoints = List.of(
            "/api/v1/auth/login",
            "/api/v1/auth/register",
            "/api/v1/auth/refresh"
    );

    // danh sách đường dẫn cần phân quyền
    public static final Map<String, List<String>> protectedRoute = Map.of(
            "/api/v1/categories/**", List.of("ROLE_ADMIN")
            // định nghĩa thêm các thường dẫn cần phân quyền thì thêm ở đây
    );

    // phương thức cần kiêm tra xem đường dẫn nào cần xác thực thì làm
    public Predicate<ServerHttpRequest> isSecured = req -> {
        String path = req.getURI().getPath();
        return openAPIEndpoints.stream().noneMatch(uri -> antPathMatcher.match(uri, path));
    };

    // lấy ra danh sách quyền hạn của đường dẫn hiện tại
    public List<String> getRequiredRoles(String path) {
        return protectedRoute.entrySet()
                .stream().filter(entry -> antPathMatcher.match(entry.getKey(),path))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(Collections.emptyList());
    }

}
