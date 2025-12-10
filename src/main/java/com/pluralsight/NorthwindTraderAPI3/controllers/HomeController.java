package com.pluralsight.NorthwindTraderAPI3.controllers;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
public class HomeController {

    @RequestMapping(path = "/greetings", method = RequestMethod.GET)
    public String index(@RequestParam(defaultValue = "World") String country){
        return "Hello" + country;
    }

}
