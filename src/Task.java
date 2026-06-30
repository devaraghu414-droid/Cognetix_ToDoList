public class Task {
    private String description;
    private String status; // "Pending" or "Completed"

    public Task(String description) {
        this.description = description;
        this.status = "Pending"; // default status is Pending
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void toggleStatus() {
        if ("Pending".equals(this.status)) {
            this.status = "Completed";
        } else {
            this.status = "Pending";
        }
    }

    @Override
    public String toString() {
        return description + " [" + status + "]";
    }
}
