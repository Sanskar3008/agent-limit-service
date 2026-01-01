package com.rmo.agent_limit_service.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.util.Date;

public class JwtGenerator {
    public static void main(String[] args) {
        String secret = "mysecretkey123456789012345678901"; // updated 32+ char secret

        String jwt = Jwts.builder()
                .setSubject("11111111-1111-1111-1111-111111111111")
                .setExpiration(new Date(1893456000L * 1000)) // expiration in ms
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();

        System.out.println("JWT: " + jwt);
    }
}


