package com.parkgrid.billing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BillingService1Application {

    public static void main(String[] args) {
        SpringApplication.run(BillingService1Application.class, args);
    }
}