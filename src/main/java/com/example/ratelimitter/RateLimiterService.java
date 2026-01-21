package com.example.ratelimitter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public  class RateLimiterService {
    @Value("${rate-limiter.max-requests}") // Can be used to externalize max request
    private final int maxRequestCount = 5;
    RateCounter rateCounter = new RateCounter();

    public boolean isMaximum(){
        return rateCounter.get() >= maxRequestCount;
    }

    public void addRequestCount(){
        rateCounter.increment();
    }

    public void reduceRequestCount(){
        rateCounter.decrement();
    }

    @Override
    public String toString() {
        return "RateLimiterService{" +
                "maxRequestCount=" + maxRequestCount +
                ", rateCounterRequests=" + rateCounter.get() +
                '}';
    }
}
