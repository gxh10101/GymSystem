package com.gym.entity;

/**
 * 会员卡实体类
 */
public class Card {
    private int id;
    private int memberId;
    private String memberName;
    private String cardType;
    private double money;
    private String expireTime;
    private String createTime;

    public Card() {
    }

    public Card(int id, int memberId, String memberName, String cardType,
                double money, String expireTime, String createTime) {
        this.id = id;
        this.memberId = memberId;
        this.memberName = memberName;
        this.cardType = cardType;
        this.money = money;
        this.expireTime = expireTime;
        this.createTime = createTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public String getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
