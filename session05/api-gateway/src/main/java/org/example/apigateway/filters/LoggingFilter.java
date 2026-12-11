package org.example.apigateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
// tìm hiểu thêm về reactor có 2 loại là Mono<1 giá trị> và Flux<nhiều giá trị>

@Slf4j
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = System.currentTimeMillis();
        ServerHttpRequest request = exchange.getRequest();

        // Xử lý tiền tố (Pre filter)
        log.info(">>> [PRE-FILTER] Incomming request: {}, {} | Headers: {}",
                request.getMethod(),
                request.getURI(),
                request.getHeaders());


        // Sau khi xử lý tiền tố đưa đến service đích
        return chain.filter(exchange)
                .doOnError(throwable -> {
                    long duration = System.currentTimeMillis() - startTime;
                    log.error("!!! [ERROR-FILTER] Request failed: {}, {} | Error: {} | Time: {} ms",
                            request.getMethod(),
                            request.getURI(),
                            throwable.getMessage(),
                            duration);
                })
                .doFinally(signalType -> {
                    long duration = System.currentTimeMillis() - startTime;
                    ServerHttpResponse response = exchange.getResponse();

                    log.info("<<< [POST-FILTER] Outgoing Resposne: {} {} | Status: {} | Time: {} ms",
                            request.getMethod(),
                            request.getURI(),
                            response.getStatusCode(),
                            duration);

                });
    }

    @Override
    public int getOrder() {
        return -1;
    }

    // BÀI TẬP THỰC HÀNH: Clone bài hôm trước chữa thêm cho thầy 1 service về gateway có thêm filter log sử dụng cấu hình routing liệt kê
    // (không phải dynamic routing)
}
