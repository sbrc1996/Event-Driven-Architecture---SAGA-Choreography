package booking_service.com.booking_service.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookingResponse {
    private String bookingId;
    private String status;

    @Override
    public String toString() {
        return "BookingResponse{" +
                "bookingId='" + bookingId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
