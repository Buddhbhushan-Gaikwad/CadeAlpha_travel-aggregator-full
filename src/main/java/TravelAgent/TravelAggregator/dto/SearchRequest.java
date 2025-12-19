package TravelAgent.TravelAggregator.dto;

public class SearchRequest {
    private String from;
    private String to;
    private String date;
    private String mode;

    // Default constructor
    public SearchRequest() {
    }

    // Parameterized constructor (optional)
    public SearchRequest(String from, String to, String date, String mode) {
        this.from = from;
        this.to = to;
        this.date = date;
        this.mode = mode;
    }

    // Getters and Setters
    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    @Override
    public String toString() {
        return "SearchRequest{" +
                "from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", date='" + date + '\'' +
                ", mode='" + mode + '\'' +
                '}';
    }
}
