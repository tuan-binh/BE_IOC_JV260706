package org.example.identityservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IdentityServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IdentityServiceApplication.class, args);
    }

    // Clone về session13 và thực hiện lại 3 chức năng cốt lõi là refresh token, bảo về service con, logout sử dụng redis

}
