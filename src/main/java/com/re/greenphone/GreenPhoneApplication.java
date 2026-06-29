package com.re.greenphone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class GreenPhoneApplication {

    public static void main(String[] args) {
        SpringApplication.run(GreenPhoneApplication.class, args);
    }

}
