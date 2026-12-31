package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) throws InterruptedException {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var service = context.getBean(ReportService.class);
            var pool = context.getBean(ExecutorService.class);
            // what the login filter does in a web program
            SecurityContextHolder.getContext().setAuthentication(
                    UsernamePasswordAuthenticationToken.authenticated("anna", null,
                            AuthorityUtils.createAuthorityList("ROLE_CLERK")));
            System.out.println("same thread:  " + service.daily());
            try {
                System.out.println("other thread: " + pool.submit(service::daily).get());
            } catch (ExecutionException e) {
                System.out.println("other thread: " + e.getCause().getClass().getSimpleName());
                System.out.println("    " + e.getCause().getMessage());
            }
        }
    }
}
