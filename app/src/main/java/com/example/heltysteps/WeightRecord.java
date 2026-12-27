package com.example.heltysteps;

public class WeightRecord {
    private String timestamp;
    private float weight;

    public WeightRecord(String timestamp, float weight) {
        this.timestamp = timestamp;
        this.weight = weight;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public float getWeight() {
        return weight;
    }
}
