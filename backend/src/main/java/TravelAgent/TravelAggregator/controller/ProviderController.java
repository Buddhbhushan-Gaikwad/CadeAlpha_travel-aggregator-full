package TravelAgent.TravelAggregator.controller;

import TravelAgent.TravelAggregator.entity.Provider;
import TravelAgent.TravelAggregator.service.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/providers")
public class ProviderController {

    @Autowired
    private ProviderService providerService;

    // ✅ Create new provider
    @PostMapping
    public Provider createProvider(@RequestBody Provider provider) {
        return providerService.saveProvider(provider);
    }

    // ✅ Get all providers
    @GetMapping
    public List<Provider> getAllProviders() {
        return providerService.getAllProviders();
    }

    // ✅ Get provider by ID
    @GetMapping("/{id}")
    public Optional<Provider> getProviderById(@PathVariable Long id) {
        return providerService.getProviderById(id);
    }

    // ✅ Get providers by type (e.g., cab, bus, train, flight)
    @GetMapping("/type/{type}")
    public List<Provider> getProvidersByType(@PathVariable String type) {
        return providerService.getProvidersByType(type);
    }

    // ✅ Update provider
    @PutMapping("/{id}")
    public Provider updateProvider(@PathVariable Long id, @RequestBody Provider updatedProvider) {
        return providerService.updateProvider(id, updatedProvider);
    }

    // ✅ Delete provider
    @DeleteMapping("/{id}")
    public String deleteProvider(@PathVariable Long id) {
        boolean deleted = providerService.deleteProvider(id);
        return deleted ? "Provider deleted successfully." : "Provider not found.";
    }
}
