@echo off
setlocal
cd /d "%~dp0"
set "FAILED=0"

echo ==========================================
echo  WhyDisconnect - Stxrm Studios
echo  Building all configured Minecraft targets
echo ==========================================

call :build_target "1.21.11" "21"
if errorlevel 1 set "FAILED=1"
call :build_target "26.4.1" "25"
if errorlevel 1 set "FAILED=1"

if "%FAILED%"=="1" (
  echo.
  echo One or more target builds failed. Review the output above.
  exit /b 1
)
echo.
echo All configured target builds succeeded.
exit /b 0

:build_target
echo.
echo --- Minecraft %~1 (requires JDK %~2) ---
call gradlew.bat -p "versions\%~1" clean build
set "RESULT=%ERRORLEVEL%"
if "%RESULT%"=="0" (
  echo Build passed for Minecraft %~1.
) else (
  echo Build failed for Minecraft %~1.
)
exit /b %RESULT%
