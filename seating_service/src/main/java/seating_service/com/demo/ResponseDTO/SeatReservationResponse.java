package seating_service.com.demo.ResponseDTO;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SeatReservationResponse {
    private String bookingId;
    private String status;

    @Override
    public String toString() {
        return "SeatReservationResponse{" +
                "bookingId='" + bookingId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
