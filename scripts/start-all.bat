@echo off
chcp 65001 >nul
title Sonic launcher
rem Everything runs on this laptop, so 127.0.0.1 is used and Wi-Fi changes do not matter.
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"
set /p MYSQL_PASSWORD=Type your MySQL root password and press Enter: 
cls
set SONIC_SERVER_HOST=127.0.0.1
set SONIC_SERVER_PORT=3000
set EUREKA_INSTANCE_IPADDRESS=127.0.0.1
set MYSQL_HOST=127.0.0.1
set MYSQL_PORT=3306
set MYSQL_DATABASE=sonic
set MYSQL_USERNAME=root
set LDAP_USER_ENABLE=false
set PYTHONIOENCODING=UTF-8
if exist "%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
set S=C:\sonic\sonic-server
cd /d C:\sonic\run
echo 1 of 6: eureka
start "1 EUREKA" cmd /k java -Xmx512m -jar %S%\sonic-server-eureka\target\sonic-server-eureka.jar
timeout /t 25 /nobreak
echo 2 of 6: controller
start "2 CONTROLLER" cmd /k java -Xmx768m -jar %S%\sonic-server-controller\target\sonic-server-controller.jar
timeout /t 40 /nobreak
echo 3 of 6: folder
start "3 FOLDER" cmd /k java -Xmx512m -jar %S%\sonic-server-folder\target\sonic-server-folder.jar
timeout /t 10 /nobreak
echo 4 of 6: gateway
start "4 GATEWAY" cmd /k java -Xmx512m -jar %S%\sonic-server-gateway\target\sonic-server-gateway.jar
echo 5 of 6: web page
start "5 WEB" cmd /k C:\sonic\start-web.bat
timeout /t 40 /nobreak
echo 6 of 6: agent
set /p AGENTKEY=<C:\sonic\agent-key.txt
cd /d C:\sonic\sonic-agent
start "6 AGENT" cmd /k java -Dfile.encoding=utf-8 -jar sonic-agent-windows-x86_64.jar --sonic.agent.host=127.0.0.1 --sonic.server.host=127.0.0.1 --sonic.server.port=3000 --sonic.agent.key=%AGENTKEY%
echo.
echo Six windows are open. Keep them open. Sonic: http://localhost:3002
pause
