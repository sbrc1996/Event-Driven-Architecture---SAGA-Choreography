package com.example.paymentService.Service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class SQSConsumer {
    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper =  new ObjectMapper();
    private final String queueUrl =
            "https://sqs.ap-south-1.amazonaws.com/606065959233/paymentServiceSQS";

    public SQSConsumer(SqsClient sqsClient) {
        this.sqsClient = sqsClient;
    }

    public void pollMessages(){
        ReceiveMessageRequest request = ReceiveMessageRequest.builder()
                .queueUrl(queueUrl)
                .maxNumberOfMessages(10)
                .waitTimeSeconds(10)
                .build();
        List<Message> messages =
                sqsClient.receiveMessage(request).messages();

        for (Message message : messages){
            try {
                System.out.println("The message polled is: " + message);
            } catch (Exception e) {
                throw new RuntimeException("Error polling message: "+e);
            }
        }
    }
}
