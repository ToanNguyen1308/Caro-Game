@echo off
setlocal enabledelayedexpansion

cd /d "%~dp0\.."

if not exist "out\production\carogame" mkdir "out\production\carogame"

set "SOURCES="
for /r "src" %%f in (*.java) do (
    set "SOURCES=!SOURCES! "%%f""
)

echo Building Caro Game...
javac -encoding UTF-8 -d out\production\carogame !SOURCES!

if %ERRORLEVEL% NEQ 0 (
    echo Build failed.
    exit /b 1
)

echo Build successful.
exit /b 0
