package seating_service.com.demo.RequestDTO;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SeatReservationRequest {
    private String bookingId;
    private String userId;
    private String showId;
    private List<String> seats;
    private String status;
}
