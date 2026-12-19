@echo off
rem One-command launcher (Windows): starts the Spring Boot backend and the React frontend.
setlocal
cd /d "%~dp0"

rem --- Java (fall back to Eclipse Adoptium install) ---
if not defined JAVA_HOME (
  for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk-*") do set "JAVA_HOME=%%~D"
)
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
where java >nul 2>nul || (echo [ERROR] Java 11+ not found. Install a JDK or set JAVA_HOME. & exit /b 1)

rem --- Maven (fall back to C:\Program Files\Maven\*) ---
where mvn >nul 2>nul || (
  for /d %%D in ("C:\Program Files\Maven\apache-maven-*") do set "PATH=%%~D\bin;%PATH%"
)
where mvn >nul 2>nul || (echo [ERROR] Maven not found. Install it or add it to PATH. & exit /b 1)

rem --- Node ---
where npm >nul 2>nul || (echo [ERROR] Node.js 18+ not found. Install it from https://nodejs.org & exit /b 1)

echo Starting backend in a new window (http://localhost:8080, Swagger: /swagger-ui.html)...
start "cookie-backend" /D "%~dp0backend" cmd /k "mvn spring-boot:run"

echo Starting frontend (http://localhost:5173)...
cd frontend
if not exist node_modules call npm install || exit /b 1
start "" /B cmd /c "timeout /t 6 >nul & start http://localhost:5173"
call npm run dev
