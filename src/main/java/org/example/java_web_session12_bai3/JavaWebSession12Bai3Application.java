package org.example.java_web_session12_bai3;

import org.example.java_web_session12_bai3.config.HospitalInfo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JavaWebSession12Bai3Application {

    public static void main(String[] args) {

        SpringApplication.run(JavaWebSession12Bai3Application.class, args);
    }

    @Bean
    public CommandLineRunner run(HospitalInfo hospitalInfo) {
        return args -> {
            hospitalInfo.printInfo();
        };
    }

}
