package com.example.demo.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.CustomerDTO;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;

@RestController
public class HelloWorld {

    private static final Log LOGGER = LogFactory.getLog(HelloWorld.class);

    @Autowired
    DataSource dataSource;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    @GetMapping
    public String hello() {
        String msg = "Hello World";
        return msg;
    }

    @GetMapping("/info")
    public List<String> into() {
        try {
            Connection cn = dataSource.getConnection();
            Statement stmt = cn.createStatement();
            ResultSet res = stmt.executeQuery("select * from ms_customer");
            List<String> data = new ArrayList<>();
            while (res.next()) {
                String code = res.getString("code");
                data.add(code);
            }
            res.close();
            stmt.close();
            cn.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @PostMapping("/create")
    public String create(@RequestBody CustomerDTO dto) {
        try {
            Connection cn = dataSource.getConnection();
            PreparedStatement stmt = cn
                    .prepareStatement("insert into ms_customer(code, name, last_name, age) values(?, ?, ?, ?)");
            stmt.setString(1, dto.getCode());
            stmt.setString(2, dto.getName());
            stmt.setString(3, dto.getLastName());
            stmt.setInt(4, dto.getAge());
            int cnt = stmt.executeUpdate();
            cn.commit();
            stmt.close();
            cn.close();
            return "Create " + cnt + " record";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Create " + dto.getCode();
    }

    @GetMapping("/auth-info")
    public String authInfo() {
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("demo");
        // String resp = restTemplate.getForObject("lb://auth/info", String.class);
        LOGGER.info("call auth info service");
        return circuitBreaker.executeSupplier(() -> {
            try {
                return restTemplate.getForObject("lb://auth/info", String.class);
            } catch (Exception e) {
                return fallback();
            }
        });
    }

    private String fallback() {
        return "Fallback response";
    }

}