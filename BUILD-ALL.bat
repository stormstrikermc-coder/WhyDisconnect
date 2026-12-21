@echo off
setlocal
cd /d "%~dp0"

echo ==========================================
echo  WhyDisconnect - Stxrm Studios
echo  Building all configured Minecraft targets
echo ==========================================
echo.
echo This helper uses the currently selected Java runtime.
echo JDK 21 is required for the 1.21.x projects; JDK 25 is required for 26.x.
echo If a target cannot be built with this runtime, use the GitHub Actions matrix.
echo.

set "FAILED=0"
call :build_target "1.21"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.1"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.2"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.3"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.4"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.5"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.6"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.7"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.8"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.9"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.10"
if errorlevel 1 set "FAILED=1"
call :build_target "1.21.11"
if errorlevel 1 set "FAILED=1"
call :build_target "26.1"
if errorlevel 1 set "FAILED=1"
call :build_target "26.1.1"
if errorlevel 1 set "FAILED=1"
call :build_target "26.1.2"
if errorlevel 1 set "FAILED=1"
call :build_target "26.2"
if errorlevel 1 set "FAILED=1"
call :build_target "26.3"
if errorlevel 1 set "FAILED=1"
call :build_target "26.4"
if errorlevel 1 set "FAILED=1"
call :build_target "26.4.1"
if errorlevel 1 set "FAILED=1"
echo.
if "%FAILED%"=="1" (
  echo One or more builds failed. Review the output above.
  exit /b 1
)
echo All configured targets built successfully.
exit /b 0

:build_target
echo.
echo --- Minecraft %~1 ---
call gradlew.bat -p "versions\%~1" clean build
if errorlevel 1 (
  echo FAILED: Minecraft %~1
  exit /b 1
)
echo PASSED: Minecraft %~1
exit /b 0
