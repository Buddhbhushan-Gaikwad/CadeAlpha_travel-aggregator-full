package TravelAgent.TravelAggregator.service;

import TravelAgent.TravelAggregator.entity.Booking;
import TravelAgent.TravelAggregator.entity.User;
import TravelAgent.TravelAggregator.repository.UserRepository;
import TravelAgent.TravelAggregator.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setPassword(updatedUser.getPassword());
            return userRepository.save(user);
        }).orElse(null);
    }

    public boolean deleteUser(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            // पहले bookings delete करो
            List<Booking> bookings = bookingRepository.findByUserUserId(user.getUserId());
            bookingRepository.deleteAll(bookings);

            // अब user delete करो
            userRepository.delete(user);
            return true;
        }
        return false;
    }
}
