package com.buka;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class test {
    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("admin"));
       // System.out.println(new BCryptPasswordEncoder().encode("$2a$10$5tC20Ox/ZOCy4u44oA4J5.7p4cguQu6itAwW4fyBguS9/w3kQqZD2"));
    }
}
