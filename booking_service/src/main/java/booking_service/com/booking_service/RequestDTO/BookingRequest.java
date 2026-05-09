package booking_service.com.booking_service.RequestDTO;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookingRequest {
    private String userId;
    private String showId;
    private List<String> seats;

    @Override
    public String toString() {
        return "BookingRequest{" +
                "userId='" + userId + '\'' +
                ", showId='" + showId + '\'' +
                ", seats=" + seats +
                '}';
    }
}
