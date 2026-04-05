@echo off
setlocal

cd /d "%~dp0\CMSC 330 Project 1 Skeleton"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
  echo.
  echo Compilation failed. Fix errors, then run this launcher again.
  pause
  exit /b 1
)

echo.
echo Starting Project 1 application...
java Main

if errorlevel 1 (
  echo.
  echo Application exited with an error.
) else (
  echo.
  echo Application closed.
)

pause
endlocal
