package com.example.ratelimitter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsController {
    @GetMapping
    public String getBook() throws InterruptedException {
        Thread.sleep(200);
        return "This is a good book";
    }
}
