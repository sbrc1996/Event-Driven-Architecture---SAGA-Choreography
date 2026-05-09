package booking_service.com.booking_service.Service;

import booking_service.com.booking_service.Event.BookingCreatedEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import tools.jackson.databind.ObjectMapper;

@Service
public class SnsPublisher {
    private final SnsClient snsClient;
    private final ObjectMapper objectMapper;

    public SnsPublisher(SnsClient snsClient, ObjectMapper objectMapper) {
        this.snsClient = snsClient;
        this.objectMapper = objectMapper;
    }
    @Value("${aws.sns.topic.arn}")
    private String topicArn;

    public void publishBookingCreatedEvent(BookingCreatedEvent event){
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
