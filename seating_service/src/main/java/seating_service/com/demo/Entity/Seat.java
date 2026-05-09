package seating_service.com.demo.Entity;

import jakarta.persistence.*;
import lombok.*;
import seating_service.com.demo.Enum.SeatStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="seats",
        uniqueConstraints = @UniqueConstraint (columnNames = {"showId", "seatNumber"}))
@Getter
@Setter
public class Seat {
    @Id
    private String id;
    private String showId;
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    private String bookingId;
    private LocalDateTime reservedAt;
    private LocalDateTime createdAt;

    public Seat(String showId, String seatNumber){
        this.id = UUID.randomUUID().toString();
        this.showId = showId;
        this.seatNumber = seatNumber;
        this.status = SeatStatus.AVAILABLE;
        this.createdAt = LocalDateTime.now();
    }
}
