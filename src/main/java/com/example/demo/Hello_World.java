package com.example.demo;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello_World {
    @RequestMapping("/")
    public String Hello(){
        return "<b><i><p style='color:red;font-size:20px'>Hello Babak</b></i></p>";
    }
    @RequestMapping("/sv")
    public String Svenska() {
        return "Hej Vardet";
    }
    @RequestMapping("/en")
    public String English(){
        return "Hello World wide";
    }
}
