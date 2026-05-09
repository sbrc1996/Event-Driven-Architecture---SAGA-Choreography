package seating_service.com.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import seating_service.com.demo.RequestDTO.SeatReservationRequest;
import seating_service.com.demo.ResponseDTO.SeatReservationResponse;
import seating_service.com.demo.Service.SeatService;

@RestController
@RequestMapping("/seats")
public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }
    @PostMapping("/reserve")
    public SeatReservationResponse reserveSeats(@RequestBody SeatReservationRequest request) {
        return seatService.reserveSeats(request);
    }
}
