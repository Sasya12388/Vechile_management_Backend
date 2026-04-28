package com.snist.vehiclerentalsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VehiclerentalsystemApplication {

    public static void main(String[] args) {

        SpringApplication.run(VehiclerentalsystemApplication.class, args);

        System.out.println("=========================================");
        System.out.println("🚗 Vehicle Rental System Backend Running");
        System.out.println("👉 URL: http://localhost:8080");
        System.out.println("=========================================");
    }
}