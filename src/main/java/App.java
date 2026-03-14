package com.example;

import com.example.model.User;
import com.example.service.GreetingService;

public class App {
    public static void main(String[] args) {
        GreetingService service = new GreetingService();
        User user = new User("Skill4_FullStack_80053");
        System.out.println(service.greet(user));
    }
}
