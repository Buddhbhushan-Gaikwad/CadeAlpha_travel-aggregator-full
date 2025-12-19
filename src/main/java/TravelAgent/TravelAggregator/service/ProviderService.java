package TravelAgent.TravelAggregator.service;

import TravelAgent.TravelAggregator.entity.Provider;
import TravelAgent.TravelAggregator.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    // ✅ Create / Save provider
    public Provider saveProvider(Provider provider) {
        return providerRepository.save(provider);
    }

    // ✅ Get all providers
    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

    // ✅ Get provider by ID
    public Optional<Provider> getProviderById(Long id) {
        return providerRepository.findById(id);
    }

    // ✅ Get providers by type
    public List<Provider> getProvidersByType(String type) {
        return providerRepository.findByTypeIgnoreCase(type);
    }

    // ✅ Update provider
    public Provider updateProvider(Long id, Provider updatedProvider) {
        return providerRepository.findById(id).map(provider -> {
            provider.setName(updatedProvider.getName());
            provider.setType(updatedProvider.getType());
            provider.setRating(updatedProvider.getRating());
            provider.setWebsiteUrl(updatedProvider.getWebsiteUrl());
            provider.setIsPartnered(updatedProvider.getIsPartnered());
            return providerRepository.save(provider);
        }).orElse(null);
    }

    // ✅ Delete provider
    public boolean deleteProvider(Long id) {
        if (providerRepository.existsById(id)) {
            providerRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
