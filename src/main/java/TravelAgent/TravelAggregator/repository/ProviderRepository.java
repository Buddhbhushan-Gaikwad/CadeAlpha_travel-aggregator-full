package TravelAgent.TravelAggregator.repository;

import TravelAgent.TravelAggregator.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
    List<Provider> findByTypeIgnoreCase(String type);
}
