package com.example.service;

import com.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    @Test
    void greetsNamedUser() {
        GreetingService service = new GreetingService();
        String result = service.greet(new User(" Alice "));
        assertEquals("Hello, Alice!", result);
    }

    @Test
    void greetsGuestWhenNameMissing() {
        GreetingService service = new GreetingService();
        String result = service.greet(new User("  "));
        assertEquals("Hello, guest!", result);
    }
}
