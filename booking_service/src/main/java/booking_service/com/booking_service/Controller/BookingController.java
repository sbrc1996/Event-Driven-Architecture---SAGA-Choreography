package booking_service.com.booking_service.Controller;

import booking_service.com.booking_service.RequestDTO.BookingRequest;
import booking_service.com.booking_service.ResponseDTO.BookingResponse;
import booking_service.com.booking_service.Service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse createBooking(@RequestBody BookingRequest request){
        return  bookingService.createBooking(request);
    }

    @GetMapping("/{id}")
    public BookingResponse getBooking(@PathVariable String id){
        return bookingService.getBooking(id);
    }
}
