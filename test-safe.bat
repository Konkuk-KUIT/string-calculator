@echo off
setlocal

set "PROJECT_DIR=%~dp0"
if "%PROJECT_DIR:~-1%"=="\" set "PROJECT_DIR=%PROJECT_DIR:~0,-1%"
set "SAFE_DRIVE=X:"

subst %SAFE_DRIVE% "%PROJECT_DIR%" >nul 2>&1
if errorlevel 1 (
  echo Failed to create virtual drive %SAFE_DRIVE%.
  exit /b 1
)

pushd %SAFE_DRIVE%\ >nul
if errorlevel 1 (
  echo Failed to enter virtual drive %SAFE_DRIVE%.
  subst %SAFE_DRIVE% /d >nul 2>&1
  exit /b 1
)

call gradlew.bat test
set "EXIT_CODE=%ERRORLEVEL%"

popd >nul
subst %SAFE_DRIVE% /d >nul 2>&1

exit /b %EXIT_CODE%
