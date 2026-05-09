package seating_service.com.demo.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SeatReservedEvent {
    private String bookingId;
    private String showId;
    private List<String> seats;
    private String status;
}
