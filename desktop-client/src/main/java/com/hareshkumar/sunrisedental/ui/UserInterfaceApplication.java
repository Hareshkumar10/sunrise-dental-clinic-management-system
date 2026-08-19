package com.hareshkumar.sunrisedental.ui;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.PWA;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@PWA(name = "Sunrise Dental Clinic", shortName = "Sunrise Dental")
public class UserInterfaceApplication implements AppShellConfigurator {
    public static void main(String[] args) {
        SpringApplication.run(UserInterfaceApplication.class, args);
    }
}
