package TravelAgent.TravelAggregator.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long id;

    // Option 1: Store User as entity for API usage
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    @JsonIgnoreProperties({"bookings", "password"})
    private User user;

    // Option 2: Store userId separately for automation service
    @Column(name = "user_id", nullable = false)
    private Long userId;

    // Option 1: Store Provider as entity for API usage
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", insertable = false, updatable = false)
    @JsonIgnoreProperties({"bookings"})
    private Provider provider;

    // Option 2: Store provider name separately for automation
    @Column(name = "provider", nullable = false)
    private String providerName;

    @Column(name = "from_city", nullable = false)
    private String fromCity;

    @Column(name = "to_city", nullable = false)
    private String toCity;

    @Column(nullable = false)
    private String mode; // Cab, Bus, Train, Flight

    @Column(name = "booking_ref", nullable = false)
    private String bookingRef;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "raw_screenshot_path")
    private String rawScreenshotPath;

    @Column(name = "booking_date")
    private LocalDate date;

    // ✅ Default constructor
    public Booking() {}

    // ✅ Constructor for automation service
    public Booking(Long userId, String providerName, String fromCity, String toCity,
                   String mode, String bookingRef, String status, BigDecimal price, LocalDate date) {
        this.userId = userId;
        this.providerName = providerName;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.mode = mode;
        this.bookingRef = bookingRef;
        this.status = status;
        this.price = price;
        this.date = date;
    }

    // ✅ Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Provider getProvider() { return provider; }
    public void setProvider(Provider provider) { this.provider = provider; }

    public String getProviderName() { return providerName; }
    public void setProviderName(String providerName) { this.providerName = providerName; }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getBookingRef() { return bookingRef; }
    public void setBookingRef(String bookingRef) { this.bookingRef = bookingRef; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getRawScreenshotPath() { return rawScreenshotPath; }
    public void setRawScreenshotPath(String rawScreenshotPath) { this.rawScreenshotPath = rawScreenshotPath; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
