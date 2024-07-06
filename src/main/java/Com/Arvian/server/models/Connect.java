package Com.Arvian.server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Connect {
    @JsonProperty("requester")
    private String requester;
    @JsonProperty("receiver")
    private String receiver;
    @JsonProperty("status")
    private String status; // "// PENDING", "APPROVED", "REJECTED"
    @JsonProperty("note")
    private String note; // Limited to 500 characters

    public Connect(String requester, String receiver, String status, String note) {
        this.requester = requester;
        this.receiver = receiver;
        this.status = status;
        this.note = note;
    }

    public Connect(String requester, String receiver) {
        this.requester = requester;
        this.receiver = receiver;
    }

    public Connect() {
    }

    // Getters and setters for each field

    public String getRequester() {
        return requester;
    }

    public void setRequester(String requester) {
        this.requester = requester;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        if (note.length() > 500) {
            throw new IllegalArgumentException("Note cannot be longer than 5 characters");
        }
        this.note = note;
    }
}