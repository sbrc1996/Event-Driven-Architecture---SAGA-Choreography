package seating_service.com.demo.Service;

import org.springframework.stereotype.Service;
import seating_service.com.demo.RequestDTO.SeatReservationRequest;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class SQSConsumerService {
    private final SqsClient sqsClient;
    private final SeatService seatService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final String queueUrl =
            "https://sqs.ap-south-1.amazonaws.com/606065959233/seatingServiceSQS";

    public SQSConsumerService(SqsClient sqsClient, SeatService seatService) {
        this.sqsClient = sqsClient;
        this.seatService = seatService;
    }

    public void pollMessages(){
        ReceiveMessageRequest request = ReceiveMessageRequest.builder()
                .queueUrl(queueUrl)
                .maxNumberOfMessages(10)
                .waitTimeSeconds(10) // long polling
                .build();
        List<Message> messages = sqsClient.receiveMessage(request).messages();
        for (Message message : messages) {
            try {
                System.out.println("The message polled from the SQS is: " + message);
                SeatReservationRequest event = objectMapper.readValue(message.body(), SeatReservationRequest.class);
                System.out.println("The message is: " + event);

                //process the event in the service class
                processEvent(event);

                //delete the event from the queue
                deleteEvent(message);
            } catch (Exception e) {
                throw new RuntimeException("Error in processing request: "+e);
            }
        }
    }

    private void deleteEvent(Message message) {
        System.out.println("Deleting message");
        DeleteMessageRequest deleteRequest = DeleteMessageRequest.builder()
                .queueUrl(queueUrl)
                .receiptHandle(message.receiptHandle())
                .build();
        sqsClient.deleteMessage(deleteRequest);
    }

    private void processEvent(SeatReservationRequest event) {
        seatService.reserveSeats(event);
    }
}
