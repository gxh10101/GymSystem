package com.gym.entity;

/**
 * 收费记录实体类
 */
public class Record {
    private int id;
    private String memberName;
    private String phone;
    private String cardType;
    private double money;
    private String payTime;
    private String operator;

    public Record() {
    }

    public Record(int id, String memberName, String phone, String cardType,
                  double money, String payTime, String operator) {
        this.id = id;
        this.memberName = memberName;
        this.phone = phone;
        this.cardType = cardType;
        this.money = money;
        this.payTime = payTime;
        this.operator = operator;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public String getPayTime() {
        return payTime;
    }

    public void setPayTime(String payTime) {
        this.payTime = payTime;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }
}
