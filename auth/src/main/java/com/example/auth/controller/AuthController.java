package com.example.auth.controller;

import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.Login;
import com.example.auth.model.User;
import com.example.auth.repository.UserRepo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@RestController
public class AuthController {
    private static final Log LOGGER = LogFactory.getLog(AuthController.class);

    private String _secret = "5367566859703373367639792F423F452848284D6251655468576D5A71347437";

    @Autowired
    UserRepo user;

    @GetMapping("/info")
    public String info() {
        LOGGER.info("return from info");
        return "It Work";
    }

    @PostMapping("/login")
    public String login(@RequestBody Login body) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", new ArrayList<>());
        Optional<User> userOption = user.findByEmail(body.getUsername());
        if (userOption.isPresent()) {
            User usr = userOption.get();
            if (usr.getPassword().equals(body.getPassword())) {
                String token = Jwts.builder()
                        .setClaims(claims)
                        .setSubject(usr.getEmail())
                        .setIssuedAt(new Date())
                        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                        .signWith(getSignKey())
                        .compact();
                return token;
            } else {
                return "invalid password";
            }
        } else {
            return "invalid user";
        }

    }

    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(_secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
