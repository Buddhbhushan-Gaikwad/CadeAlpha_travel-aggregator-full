package TravelAgent.TravelAggregator.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "provider")
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long providerId;

    private String name;

    private String type; // cab/bus/train/flight

    private Double rating;

    private String websiteUrl; // redirect link to external site

    private Boolean isPartnered; // true = uses API, false = manual redirect

    // Constructors
    public Provider() {}

    public Provider(String name, String type, Double rating, String websiteUrl, Boolean isPartnered) {
        this.name = name;
        this.type = type;
        this.rating = rating;
        this.websiteUrl = websiteUrl;
        this.isPartnered = isPartnered;
    }

    // Getters and setters
    public Long getProviderId() { return providerId; }
    public void setProviderId(Long providerId) { this.providerId = providerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }
    public Boolean getIsPartnered() { return isPartnered; }
    public void setIsPartnered(Boolean isPartnered) { this.isPartnered = isPartnered; }
}