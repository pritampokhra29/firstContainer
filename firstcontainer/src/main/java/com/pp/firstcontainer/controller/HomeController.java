package com.pp.firstcontainer.controller;

import java.util.logging.Logger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    public static final Logger logger = Logger.getLogger(HomeController.class.getName());

    @GetMapping("/home")
    public String home() {
        logger.info("Home endpoint accessed");
        return "Hello, World!";
    }
}