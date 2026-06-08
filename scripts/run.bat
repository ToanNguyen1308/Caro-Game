@echo off
setlocal

cd /d "%~dp0\.."

if not exist "out\production\carogame\caro\view\App.class" (
    call scripts\build.bat
    if %ERRORLEVEL% NEQ 0 exit /b 1
)

echo Starting Caro Game...
java -cp out\production\carogame caro.view.App
