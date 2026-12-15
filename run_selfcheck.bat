@echo off
cd /d "%~dp0"
chcp 65001 >nul
if not exist out mkdir out
(for /r "src" %%f in (*.java) do @echo "%%f") > out\sources.txt
javac -encoding UTF-8 -d out @out/sources.txt
if errorlevel 1 exit /b 1
java -cp out ru.edu.pr01.SelfCheck
