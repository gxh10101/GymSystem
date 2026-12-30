package com.gym.entity;

/**
 * 私教教练实体。
 */
public class Coach {
    private final String name;
    private final String emoji;
    private final String specialty;

    public Coach(String name, String emoji, String specialty) {
        this.name = name;
        this.emoji = emoji;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getSpecialty() {
        return specialty;
    }

    @Override
    public String toString() {
        return emoji + " " + name + " · " + specialty;
    }
}
