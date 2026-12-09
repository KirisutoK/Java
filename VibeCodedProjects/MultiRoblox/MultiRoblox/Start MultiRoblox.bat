@echo off
rem Double-click this file to open MultiRoblox.
cd /d "%~dp0"
where javaw >nul 2>nul
if errorlevel 1 (
  echo Java was not found on this computer.
  echo Install Java from https://adoptium.net and then try again.
  pause
  exit /b 1
)
start "" javaw -jar "%~dp0MultiRoblox.jar"
