package TravelAgent.TravelAggregator.service;

import TravelAgent.TravelAggregator.entity.Provider;
import TravelAgent.TravelAggregator.repository.ProviderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProviderServiceTest {

    @Mock
    ProviderRepository providerRepository;

    @InjectMocks
    ProviderService providerService;

    @Test
    void shouldUpdateProviderFields() {

        Provider existing = new Provider();
        existing.setName("OldName");

        Provider updated = new Provider();
        updated.setName("NewName");
        updated.setType("train");
        updated.setRating(4.1);
        updated.setIsPartnered(false);

        when(providerRepository.findById(1L))
                .thenReturn(Optional.of(existing));
        when(providerRepository.save(any()))
                .thenReturn(updated);

        Provider result = providerService.updateProvider(1L, updated);

        assertEquals("NewName", result.getName());
        assertEquals("train", result.getType());
        assertFalse(result.getIsPartnered());
    }
}

