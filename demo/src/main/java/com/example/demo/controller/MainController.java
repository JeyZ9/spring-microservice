package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/main")
public class MainController {

    @RequestMapping("/")
    public String index() {
        return "Hello World from main";
    }

    @RequestMapping(method = RequestMethod.POST)
    public String save(
            @RequestBody Map<String, Object> body,
            @RequestParam(name = "age", required = true) String age) {
        String name = body.get("name").toString();
        return "Save success " + name + ", " + age;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/user/{code}")
    public String info(
            @PathVariable String code) {
        return "your code = " + code;
    }
}

// /main/code/007/room/1234