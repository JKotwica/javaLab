package com.piotrowski_kotwica.javalab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class JavaLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaLabApplication.class, args);
    }

    public static List<Person> clients = new ArrayList<>();
}
