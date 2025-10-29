package com.toll.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.Duration;

@Entity
@Table(name = "reader_details")
public class ReaderDetails {

    @Id
    private String tagId;

    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private long durationSeconds;
    private double totalAmount;
    private double basePrice = 20.0; // ₹20 base price for first 30 minutes

    public void calculateCharges() {
        if (entryTime != null && exitTime != null) {
            durationSeconds = Duration.between(entryTime, exitTime).getSeconds();
            long minutes = durationSeconds / 60;
            if (minutes <= 30) {
                totalAmount = basePrice;
            } else {
                long extra = (minutes - 30) / 15; // ₹10 per extra 15 mins
                totalAmount = basePrice + (extra * 10);
            }
        }
    }

    // Getters and Setters
    public String getTagId() { return tagId; }
    public void setTagId(String tagId) { this.tagId = tagId; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }

    public LocalDateTime getExitTime() { return exitTime; }
    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }

    public long getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(long durationSeconds) { this.durationSeconds = durationSeconds; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
}