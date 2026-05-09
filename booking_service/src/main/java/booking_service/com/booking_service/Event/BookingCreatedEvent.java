package booking_service.com.booking_service.Event;

import java.util.List;

public class BookingCreatedEvent {
    private String bookingId;
    private String userId;
    private String showId;
    private List<String> seats;
    private String status;

    public BookingCreatedEvent(String bookingId, String userId, String showId,
                               List<String> seats, String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.showId = showId;
        this.seats = seats;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public String getShowId() {
        return showId;
    }

    public List<String> getSeats() {
        return seats;
    }

    public String getStatus() {
        return status;
    }
}
