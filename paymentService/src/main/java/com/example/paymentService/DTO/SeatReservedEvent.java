package com.example.paymentService.DTO;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatReservedEvent {
    private String bookingId;
    private String showId;
    private List<String> seats;
    private String status;
}
