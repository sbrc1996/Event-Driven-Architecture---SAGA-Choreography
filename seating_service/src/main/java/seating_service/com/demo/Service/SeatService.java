package seating_service.com.demo.Service;

import org.springframework.stereotype.Service;
import seating_service.com.demo.Event.SeatReservedEvent;
import seating_service.com.demo.Repository.SeatRepository;
import seating_service.com.demo.RequestDTO.SeatReservationRequest;
import seating_service.com.demo.ResponseDTO.SeatReservationResponse;

@Service
public class SeatService {
    private final SeatRepository  seatRepository;
    private final SNSPublishService  snsPublishService;

    public SeatService(SeatRepository seatRepository, SNSPublishService snsPublishService) {
        this.seatRepository = seatRepository;
        this.snsPublishService = snsPublishService;
    }

    public SeatReservationResponse reserveSeats(SeatReservationRequest request){
        String bookingId = request.getBookingId();
        String showId = request.getShowId();

        for (String seat : request.getSeats()) {

            int updated = seatRepository.reserveSeat(showId, seat, bookingId);

            if (updated == 0) {
                // ❌ seat already taken → rollback previous seats
                seatRepository.releaseSeats(bookingId);
                return new SeatReservationResponse(bookingId, "FAILED");
            }
        }
        //Create the event to be published onto the SNS topic on Success
        SeatReservedEvent event = new SeatReservedEvent(
            request.getBookingId(), request.getShowId(), request.getSeats(), "CONFIRMED"
        );
        snsPublishService.publishSeatReservedEvent(event);
        return new SeatReservationResponse(bookingId, "RESERVED");
    }
}
