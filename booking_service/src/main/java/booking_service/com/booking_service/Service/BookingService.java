package booking_service.com.booking_service.Service;

import booking_service.com.booking_service.Entity.Booking;
import booking_service.com.booking_service.Enums.BookingStatus;
import booking_service.com.booking_service.Event.BookingCreatedEvent;
import booking_service.com.booking_service.Repository.BookingRepository;
import booking_service.com.booking_service.RequestDTO.BookingRequest;
import booking_service.com.booking_service.ResponseDTO.BookingResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final SnsPublisher snsPublisher;

    public BookingService(BookingRepository bookingRepository, SnsPublisher snsPublisher) {
        this.bookingRepository = bookingRepository;
        this.snsPublisher = snsPublisher;
    }

    public BookingResponse getBooking(String bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return new BookingResponse(bookingId,booking.getStatus().name());
    }

    public BookingResponse createBooking (BookingRequest request){
        String seats = request.getSeats().stream()
                .collect(Collectors.joining(","));

        Booking booking = new Booking(
                request.getUserId(),
                request.getShowId(),
                seats,
                BookingStatus.PENDING,
                LocalDateTime.now()
        );
        bookingRepository.save(booking);

        //Create Event
        BookingCreatedEvent event = new BookingCreatedEvent(
                booking.getId(),
                booking.getUserId(),
                booking.getShowId(),
                request.getSeats(),
                booking.getStatus().name()
        );
        // 🔥 publish event to SNS
        snsPublisher.publishBookingCreatedEvent(event);

        return new BookingResponse(booking.getId(),booking.getStatus().name());
    }
}
