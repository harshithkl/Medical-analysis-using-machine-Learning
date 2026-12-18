@echo off
cd /d "%~dp0"
if not exist bin mkdir bin
javac -d bin src\campus\lostfound\exception\*.java src\campus\lostfound\interfaces\*.java src\campus\lostfound\model\*.java src\campus\lostfound\util\*.java src\campus\lostfound\service\*.java src\campus\lostfound\main\*.java
if errorlevel 1 (
    echo [ERROR] Compilation failed.
    pause
    exit /b 1
)
java -cp bin campus.lostfound.main.CampusLostFoundApp
