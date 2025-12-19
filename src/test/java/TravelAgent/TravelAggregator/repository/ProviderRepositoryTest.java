package TravelAgent.TravelAggregator.repository;

import TravelAgent.TravelAggregator.entity.Provider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

@DataJpaTest
class ProviderRepositoryTest {

    @Autowired
    ProviderRepository providerRepository;

    @Test
    void shouldFindProvidersByTypeIgnoreCase() {
        List<Provider> providers =
                providerRepository.findByTypeIgnoreCase("BUS");

        assertFalse(providers.isEmpty());
    }
}
