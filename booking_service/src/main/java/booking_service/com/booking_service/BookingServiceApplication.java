package booking_service.com.booking_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookingServiceApplication {

	public static void main(String[] args) {
		System.out.println("Booking Service started");
		SpringApplication.run(BookingServiceApplication.class, args);
	}
}
