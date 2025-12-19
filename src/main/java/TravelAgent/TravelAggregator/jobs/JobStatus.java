package TravelAgent.TravelAggregator.jobs;

public class JobStatus {
    private String status; // PENDING, RUNNING, COMPLETED, FAILED
    private Long bookingId;
    private String message;

    public JobStatus() {}
    public JobStatus(String status, Long bookingId, String message) {
        this.status = status;
        this.bookingId = bookingId;
        this.message = message;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
