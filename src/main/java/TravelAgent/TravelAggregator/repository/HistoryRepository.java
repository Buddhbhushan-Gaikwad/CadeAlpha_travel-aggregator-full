package TravelAgent.TravelAggregator.repository;

import TravelAgent.TravelAggregator.entity.History;
import TravelAgent.TravelAggregator.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistoryRepository extends JpaRepository<History, Long> {

    // Get all history for a specific user
    List<History> findByUser(User user);
}
