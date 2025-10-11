package TravelAgent.TravelAggregator.service;

import TravelAgent.TravelAggregator.entity.Booking;
import TravelAgent.TravelAggregator.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserUserId(userId);
        // या explicitly: bookingRepository.findBookingsByUserId(userId);
    }

    public List<Booking> searchBookings(String fromCity, String toCity, String mode) {
        return bookingRepository.findByFromCityAndToCityAndMode(fromCity, toCity, mode);
    }
}
