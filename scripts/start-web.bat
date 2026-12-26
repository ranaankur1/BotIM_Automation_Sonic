@echo off
title 5 WEB
cd /d C:\sonic\sonic-client-web
echo Checking internet connection to npm...
nslookup registry.npmjs.org >nul 2>&1
curl -s -o nul -m 20 https://registry.npmjs.org/vite
if errorlevel 1 (
  echo.
  echo Cannot reach registry.npmjs.org. Fix the internet connection, then run this file again.
  pause
  exit /b 1
)
if exist install-ok.txt goto run
echo Installing packages. This can take a few minutes.
call npm cache verify
call npm ci --fetch-retries=5 --fetch-timeout=120000 --maxsockets=5
if errorlevel 1 (
  echo.
  echo Install failed. Run this file again.
  pause
  exit /b 1
)
if not exist node_modules\vite\bin\vite.js (
  echo.
  echo Install is incomplete. Run this file again.
  pause
  exit /b 1
)
echo done> install-ok.txt
:run
call npx -y node@18 node_modules\vite\bin\vite.js
pause
