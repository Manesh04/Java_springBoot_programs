package com.example.annotations_practical.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@Controller
@RestController
@RequestMapping("/home")
public class PageController {

    /*
    @RestController is the mixture of the @Controller & @ResponseBody

    @Controller return type considered as page return

    @RequestMapping is used for map the class
     */

    @RequestMapping("/page1")
    @ResponseBody
    public String home(){
        System.out.println("This method for @Controller example");
        return "home";
    }

//    @RequestMapping("/page2")
    @GetMapping("/page2") //Also we can use this method instead of @RequestMapping
    public List<String> home2(){
        System.out.println("This method for @RestController example");

        return List.of("Manish","Vaibhav","Akshay","Vikas","Ashish");
    }

}
