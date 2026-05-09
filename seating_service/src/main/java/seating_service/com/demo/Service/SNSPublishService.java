package seating_service.com.demo.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import seating_service.com.demo.Event.SeatReservedEvent;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import tools.jackson.databind.ObjectMapper;

@Service
public class SNSPublishService{
    private final SnsClient snsClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SNSPublishService(SnsClient snsClient) {
        this.snsClient = snsClient;
    }

    @Value("${aws.sns.topic.arn}")
    private String topicArn;

    public void publishSeatReservedEvent(SeatReservedEvent event){
        try{
            System.out.println("The topic name is: "+topicArn);
            String message = objectMapper.writeValueAsString(event);
            PublishRequest publishRequest = PublishRequest
                    .builder()
                    .topicArn(topicArn)
                    .message(message)
                    .build();
            snsClient.publish(publishRequest);
        }
        catch (Exception e){
            System.out.println("Error while creating event");
            throw new RuntimeException("Failed to publish event", e);
        }
    }
}
