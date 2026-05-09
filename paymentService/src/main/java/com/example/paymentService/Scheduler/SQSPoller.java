package com.example.paymentService.Scheduler;

import com.example.paymentService.Service.SQSConsumer;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SQSPoller {
    private final SQSConsumer consumer;

    public SQSPoller(SQSConsumer consumer) {
        this.consumer = consumer;
    }

    @Scheduled(fixedDelay = 5000)
    public void poll() {
        consumer.pollMessages();
    }
}
