package seating_service.com.demo.Config;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import seating_service.com.demo.Service.SQSConsumerService;

@Component
public class SQSPoller {
    private final SQSConsumerService consumerService;

    public SQSPoller(SQSConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    @Scheduled(fixedDelay = 5000)
    public void poll() {
        consumerService.pollMessages();
    }
}
