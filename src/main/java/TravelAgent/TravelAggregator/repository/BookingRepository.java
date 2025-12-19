package TravelAgent.TravelAggregator.repository;

import TravelAgent.TravelAggregator.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ✅ Correct method using User's actual PK field name
    List<Booking> findByUserUserId(Long userId);

    // ✅ Optional: Using explicit JPQL query (safer)
    @Query("SELECT b FROM Booking b WHERE b.user.userId = :userId")
    List<Booking> findBookingsByUserId(@Param("userId") Long userId);

    // ✅ Search bookings by fromCity, toCity and mode
    List<Booking> findByFromCityAndToCityAndMode(String fromCity, String toCity, String mode);
}
