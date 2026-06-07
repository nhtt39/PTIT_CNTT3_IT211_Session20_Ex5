package btvn.it211_ss20_ex5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients

public class It211Ss20Ex5Application {

    public static void main(String[] args) {
        SpringApplication.run(It211Ss20Ex5Application.class, args);
    }

}
