package com.example.apptext1;


public class PanicRequest {
    private String userId;
    private String location;
    private String timestamp;

    public PanicRequest(String userId, String location, String timestamp) {
        this.userId = userId;
        this.location = location;
        this.timestamp = timestamp;
    }

    public String getUserId() { return userId; }
    public String getLocation() { return location; }
    public String getTimestamp() { return timestamp; }
}
