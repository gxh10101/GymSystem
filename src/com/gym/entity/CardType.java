package com.gym.entity;

/**
 * 会员卡类型配置：名称、期限天数、售价、原价。
 */
public class CardType {
    private final String name;
    private final int days;
    private final double price;
    private final double originalPrice;

    public CardType(String name, int days, double price, double originalPrice) {
        this.name = name;
        this.days = days;
        this.price = price;
        this.originalPrice = originalPrice;
    }

    public String getName() {
        return name;
    }

    public int getDays() {
        return days;
    }

    public double getPrice() {
        return price;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    @Override
    public String toString() {
        return name;
    }
}
