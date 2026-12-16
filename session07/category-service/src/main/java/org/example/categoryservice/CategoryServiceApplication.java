package org.example.categoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CategoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CategoryServiceApplication.class, args);
    }

    // Xây dựng ứng dụng quản lý danh mục và sản phẩm

    /*
        - eureka-server
        - config-server
        - yêu cầu: sử dụng đọc từ github
        - api-gateway
        (2 service đều phải tách cấu hình lên github)
        - category-service
        - entitis:
            - id
            - name
        - yêu cầu:
            - API lấy danh sách mục
            - API lấy danh mục theo id
        - product-service
        - entities:
            - id
            - name
            - price
            - stock
            - categoryId
        - API
           - lấy danh sách sản phẩm
           - thêm mới sản phẩm
        --> sử dụng openfeign để giao tiếp

    */

}
