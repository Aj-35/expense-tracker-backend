package com.example.etbackend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
        String pt = "admin1234";
        pt = encoder.encode(pt);
        System.out.print(pt);
    }
}
