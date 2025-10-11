package TravelAgent.TravelAggregator.controller;

import TravelAgent.TravelAggregator.dto.SearchRequest;
import TravelAgent.TravelAggregator.entity.Provider;
import TravelAgent.TravelAggregator.service.ProviderService;
import TravelAgent.TravelAggregator.service.SeleniumHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/auto-search")
@CrossOrigin(origins = "http://localhost:5173")
public class AutoSearchController {

    private static final Logger logger = LoggerFactory.getLogger(AutoSearchController.class);

    @Autowired
    private ProviderService providerService;

    @PostMapping("/testMapping")
    public ResponseEntity<String> autoSearch(@RequestBody SearchRequest request) {
        // Fetch **all providers** matching type
        List<Provider> providers = providerService.getProvidersByType(request.getMode());

        if (providers == null || providers.isEmpty()) {
            logger.warn("No provider found for type: {}", request.getMode());
            return ResponseEntity.badRequest().body("No provider found.");
        }

        // Pick the first provider from the list
        Provider provider = providers.get(0);

        logger.info("Triggering Selenium for provider: {}", provider.getName());
        logger.info("URL: {}, From: {}, To: {}, Date: {}",
                provider.getWebsiteUrl(), request.getFrom(), request.getTo(), request.getDate());

        try {
            SeleniumHelper.openWebsiteAndSearch(
                    provider.getWebsiteUrl(),
                    request.getFrom(),
                    request.getTo(),
                    request.getDate()
            );
        } catch (Exception e) {
            logger.error("Error triggering Selenium: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body("Selenium execution failed.");
        }

        return ResponseEntity.ok("Automation triggered for provider: " + provider.getName());
    }
}
