package org.example.categoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CategoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CategoryServiceApplication.class, args);
    }

    // Làm lại identity-service và gateway có filter
    // và category thì thực hiện thêm sửa xóa có phân quyền với vai trò là ADMIN

}
