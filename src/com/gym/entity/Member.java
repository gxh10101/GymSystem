package com.gym.entity;

/**
 * 会员实体类
 */
public class Member {
    private int id;
    private String name;
    private String gender;
    private String phone;
    private String joinTime;
    private String type;
    private String expireTime;
    private String remark;

    public Member() {
    }

    public Member(int id, String name, String gender, String phone, String joinTime,
                  String type, String expireTime, String remark) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.joinTime = joinTime;
        this.type = type;
        this.expireTime = expireTime;
        this.remark = remark;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getJoinTime() {
        return joinTime;
    }

    public void setJoinTime(String joinTime) {
        this.joinTime = joinTime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
