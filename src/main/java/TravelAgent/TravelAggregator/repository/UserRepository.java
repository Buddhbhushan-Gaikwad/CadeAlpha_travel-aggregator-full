package TravelAgent.TravelAggregator.repository;

import TravelAgent.TravelAggregator.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (for login/authentication)
    Optional<User> findByEmail(String email);

    // Check if email already exists
    boolean existsByEmail(String email);
    boolean existsById(Long userId);

    void deleteById(Long userId);
}
