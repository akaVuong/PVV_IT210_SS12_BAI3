package org.example.java_web_session12_bai3.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfo {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    public void printInfo() {
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Hotline: " + hotline);
    }
}
