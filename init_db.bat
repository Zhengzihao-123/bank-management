@echo off
cd /d "D:\JavaWeb\Project\bank-management"
"C:\mysql9.0\mysql-9.5.0-winx64\bin\mysql.exe" --default-character-set=utf8mb4 -u root -p123456 < src/main/resources/sql/init.sql
"C:\mysql9.0\mysql-9.5.0-winx64\bin\mysql.exe" --default-character-set=utf8mb4 -u root -p123456 < src/main/resources/sql/procedures.sql
echo Database initialization completed