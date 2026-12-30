package com.gym.entity;

/**
 * 私教预约记录。
 */
public class Booking {
    private String coachName;
    private String emoji;
    private String specialty;
    private String date;
    private String slot;

    public Booking() {
    }

    public Booking(String coachName, String emoji, String specialty, String date, String slot) {
        this.coachName = coachName;
        this.emoji = emoji;
        this.specialty = specialty;
        this.date = date;
        this.slot = slot;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getEmoji() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }
}
