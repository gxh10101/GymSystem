-- ============================================================
-- 健身房会员管理系统 数据库初始化脚本（MySQL 8.0）
-- 库名：gym_db
-- ============================================================

CREATE DATABASE IF NOT EXISTS gym_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE gym_db;

-- 管理员表
DROP TABLE IF EXISTS admin;
CREATE TABLE admin (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(32) NOT NULL UNIQUE,
    password VARCHAR(32) NOT NULL,
    name     VARCHAR(32)
);

-- 会员表
DROP TABLE IF EXISTS member;
CREATE TABLE member (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(32) NOT NULL,
    gender      VARCHAR(4),
    phone       VARCHAR(20),
    join_time   DATE,
    type        VARCHAR(32),
    expire_time DATE,
    remark      VARCHAR(100)
);

-- 会员卡表
DROP TABLE IF EXISTS card;
CREATE TABLE card (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    member_id   INT,
    member_name VARCHAR(32),
    card_type   VARCHAR(32),
    money       DECIMAL(10,2),
    expire_time DATE,
    create_time DATETIME
);

-- 收费记录表
DROP TABLE IF EXISTS record;
CREATE TABLE record (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    member_name VARCHAR(32),
    phone       VARCHAR(20),
    card_type   VARCHAR(32),
    money       DECIMAL(10,2),
    pay_time    DATETIME,
    operator    VARCHAR(32)
);

-- 私教表
DROP TABLE IF EXISTS coach;
CREATE TABLE coach (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    name      VARCHAR(32),
    emoji     VARCHAR(8),
    specialty  VARCHAR(32)
);

-- 私教预约表
DROP TABLE IF EXISTS booking;
CREATE TABLE booking (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    coach_name VARCHAR(32),
    emoji      VARCHAR(8),
    specialty   VARCHAR(32),
    date       DATE,
    slot       VARCHAR(20)
);

-- 初始管理员：admin / 123456
INSERT INTO admin (username, password, name) VALUES ('admin', '123456', '系统管理员');

-- 示例会员
INSERT INTO member (name, gender, phone, join_time, type, expire_time, remark)
VALUES ('张伟', '男', '13800000001', '2026-09-01', '年卡', '2027-08-31', '老会员'),
       ('李娜', '女', '13800000002', '2026-10-12', '季卡', '2027-01-11', ''),
       ('王强', '男', '13800000003', '2026-12-15', '月卡', '2027-01-14', '体验会员');

-- 示例收费记录（售价与参考站点一致）
INSERT INTO record (member_name, phone, card_type, money, pay_time, operator)
VALUES ('张伟', '13800000001', '年卡', 599.0, '2026-09-01 10:20:00', '管理员'),
       ('李娜', '13800000002', '季卡', 279.0, '2026-10-12 15:05:00', '管理员');

-- 私教
INSERT INTO coach (name, emoji, specialty)
VALUES ('李教练', '💪', '增肌 · 力量'),
       ('王教练', '🔥', '减脂 · 有氧'),
       ('陈教练', '🧘', '瑜伽 · 普拉提'),
       ('刘教练', '🥊', '搏击 · 团课');

-- 示例预约
INSERT INTO booking (coach_name, emoji, specialty, date, slot)
VALUES ('李教练', '💪', '增肌 · 力量', '2026-12-29', '19:00-20:00');
