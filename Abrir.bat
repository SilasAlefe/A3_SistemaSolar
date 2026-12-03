@echo off
setlocal
cd /d "%~dp0"
set "JAVA=java"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
where.exe "%JAVA%" >nul 2>&1
if errorlevel 1 if exist "%ProgramFiles%\JetBrains\PyCharm 2025.2.0.1\jbr\bin\java.exe" set "JAVA=%ProgramFiles%\JetBrains\PyCharm 2025.2.0.1\jbr\bin\java.exe"
"%JAVA%" -cp "classes;lib/*" SistemaSolar
if errorlevel 1 (
    echo Verifique se o Java 17 ou superior de 64 bits esta instalado.
    pause
)
