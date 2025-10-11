package TravelAgent.TravelAggregator.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "history")
public class History {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historyId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String fromCity;
    private String toCity;
    private String mode;
    private LocalDate date;
    private Double price;

    // Constructors
    public History() {}

    public History(User user, String fromCity, String toCity, String mode, LocalDate date, Double price) {
        this.user = user;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.mode = mode;
        this.date = date;
        this.price = price;
    }

    // Getters and setters
    public Long getHistoryId() { return historyId; }
    public void setHistoryId(Long historyId) { this.historyId = historyId; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }
    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
