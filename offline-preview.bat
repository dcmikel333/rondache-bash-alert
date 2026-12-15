@echo off
cd /d "%~dp0"
where javac >nul 2>&1 || (echo Install a JDK and add it to PATH. & pause & exit /b 1)
if not exist build\offline mkdir build\offline
javac --release 11 -d build\offline src\main\java\com\rondachealert\BashState.java src\main\java\com\rondachealert\BashRenderer.java offline\Preview.java
if errorlevel 1 (pause & exit /b 1)
java -cp build\offline com.rondachealert.Preview
