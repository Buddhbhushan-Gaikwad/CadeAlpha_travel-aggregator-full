package TravelAgent.TravelAggregator.controller;

import TravelAgent.TravelAggregator.entity.Booking;
import TravelAgent.TravelAggregator.entity.User;
import TravelAgent.TravelAggregator.entity.Provider;
import TravelAgent.TravelAggregator.repository.BookingRepository;
import TravelAgent.TravelAggregator.repository.ProviderRepository;
import TravelAgent.TravelAggregator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private UserService userService;

    // ✅ Create booking (with existing user & provider)
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking bookingRequest) {
        if (bookingRequest.getUser() == null || bookingRequest.getUser().getUserId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("User information missing.");
        }

        if (bookingRequest.getProvider() == null || bookingRequest.getProvider().getProviderId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Provider information missing.");
        }

        Optional<User> userOpt = userService.getUserById(bookingRequest.getUser().getUserId());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("User not found with ID: " + bookingRequest.getUser().getUserId());
        }

        Optional<Provider> providerOpt = providerRepository.findById(bookingRequest.getProvider().getProviderId());
        if (providerOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Provider not found with ID: " + bookingRequest.getProvider().getProviderId());
        }

        // ✅ Link both
        bookingRequest.setUser(userOpt.get());
        bookingRequest.setProvider(providerOpt.get());

        Booking savedBooking = bookingRepository.save(bookingRequest);
        return ResponseEntity.ok(savedBooking);
    }

    // ✅ Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // ✅ Delete booking by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // ✅ Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        return booking.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
