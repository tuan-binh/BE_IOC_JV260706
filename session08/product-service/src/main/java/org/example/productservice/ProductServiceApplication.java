package org.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    // BTTH:
    /*
        Xây dựng hệ thống đặt phòng
        eureke-server
        booking-service (gọi sang đảm bảo tính ổn định - openfeign, resilience4j)
            booking:
                - id
                - customer_name
                - roomid
            API: lấy đơn booking theo id
            Response:
                - id
                - customer_name
                - room (thông tin đầy đủ của phòng)
        room-service: (cung cấp thông tin phòng thôi) - giả lập trường hợp service này chết
            room:
                - id
                - name (tên phòng P301)
                - status
            API: lấy phòng theo id



    */

}
