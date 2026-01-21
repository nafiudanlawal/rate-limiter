package com.example.ratelimitter;

import java.util.concurrent.atomic.AtomicInteger;

public class RateCounter {

    private final AtomicInteger count;

    public RateCounter() {
        count = new AtomicInteger(0);
    }
    public Integer get(){
        return count.get();
    }

    public void increment(){
        count.incrementAndGet();
    }

    public void decrement(){
        count.decrementAndGet();
    }
}
