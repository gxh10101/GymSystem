@echo off
chcp 65001 >nul
title 健身房会员管理系统启动器
cd /d D:\Java\GymSystem

REM 1. 检查私有 MySQL 实例（端口 3307）是否已在运行
tasklist /FI "IMAGENAME eq mysqld.exe" | find /I "mysqld.exe" >nul
if errorlevel 1 (
    echo 正在启动本地 MySQL 实例（端口 3307）...
    start "gym-mysql" /D "D:\Java\GymSystem" "D:\Mysql\bin\mysqld.exe" --basedir=D:\Mysql --datadir=D:\Java\GymSystem\db-data --port=3307 --mysqlx=OFF --console
    timeout /t 8 /nobreak >nul
)

REM 2. 启动系统登录窗口
start "" "D:\Java\jdk\bin\java.exe" -cp "out;lib\mysql-connector-j-8.0.33.jar" com.gym.view.LoginFrame
echo 系统已启动，登录账号 admin / 123456
timeout /t 3 /nobreak >nul
