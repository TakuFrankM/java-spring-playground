package org.example.javaspringplayground;

import org.springframework.boot.SpringApplication;

public class TestJavaSpringPlaygroundApplication {

    static void main(String[] args) {
        SpringApplication.from(JavaSpringPlaygroundApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
