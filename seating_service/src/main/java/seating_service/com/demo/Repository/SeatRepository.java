package seating_service.com.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import seating_service.com.demo.Entity.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat,String> {

    @Transactional
    @Modifying
    @Query("""
        UPDATE Seat s
        SET s.status = 'RESERVED',
            s.bookingId = :bookingId,
            s.reservedAt = CURRENT_TIMESTAMP
        WHERE s.showId = :showId
          AND s.seatNumber = :seatNumber
          AND s.status = 'AVAILABLE'
    """)
    int reserveSeat(@Param("showId") String showId,
                    @Param("seatNumber") String seatNumber,
                    @Param("bookingId") String bookingId);

    @Transactional
    @Modifying
    @Query("""
        UPDATE Seat s
        SET s.status = 'AVAILABLE',
            s.bookingId = NULL,
            s.reservedAt = NULL
        WHERE s.bookingId = :bookingId
    """)
    void releaseSeats(@Param("bookingId") String bookingId);
}
