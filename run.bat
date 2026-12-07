@echo off
rem Compile the 6 folders together, then start the program
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out
javac -encoding US-ASCII -d out Person1_Patients_Reception\*.java Person2_Clinics_Hall\*.java Person3_Queue\*.java Person4_Doctor_RecentCalls\*.java Person5_Login_Accounts_MainWindow\*.java Extra_Design_Languages\*.java
if errorlevel 1 (
    pause
    exit /b 1
)
java -cp out MainWindow
