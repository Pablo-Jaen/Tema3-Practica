@echo off
chcp 65001 >nul
cd /d "%~dp0"
java -Dstdout.encoding=UTF-8 -Dstdin.encoding=UTF-8 -jar programa.jar
pause