package com.example.service;

import com.example.model.User;
import com.example.util.StringUtil;

public class GreetingService {
    public String greet(User user) {
        String name = user == null ? "" : user.getName();
        String cleaned = StringUtil.safeTrim(name);
        if (cleaned.isEmpty()) {
            return "Hello, guest!";
        }
        return "Hello, " + cleaned + "!";
    }
}
