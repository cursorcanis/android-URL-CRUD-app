@echo off
echo ========================================
echo   Copy APK to Samsung S22+
echo ========================================
echo.

set APK_PATH=app\build\outputs\apk\debug\app-debug.apk

if not exist "%APK_PATH%" (
    echo ERROR: APK file not found!
    echo Please build the APK first in Android Studio:
    echo   Build ^> Build Bundle^(s^) / APK^(s^) ^> Build APK^(s^)
    echo.
    pause
    exit /b 1
)

echo APK file found: %APK_PATH%
echo.
echo Please ensure your Samsung S22+ is connected via USB
echo and File Transfer mode is enabled.
echo.
pause

echo.
echo Attempting to copy to phone...
echo.

REM Try common MTP paths for Samsung phones
set PHONE_PATHS[0]="%USERPROFILE%\Alfredo's S22+\Internal storage\Download"
set PHONE_PATHS[1]="%USERPROFILE%\Alfredo's S22+\Download"
set PHONE_PATHS[2]="This PC\Alfredo's S22+\Internal storage\Download"

echo Trying to copy to: Alfredo's S22+\Internal storage\Download
xcopy /Y "%APK_PATH%" "%USERPROFILE%\Alfredo's S22+\Internal storage\Download\" 2>nul

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo   SUCCESS! APK copied to phone!
    echo ========================================
    echo.
    echo Next steps:
    echo 1. On your phone, open "My Files" app
    echo 2. Go to "Downloads" folder
    echo 3. Tap on "app-debug.apk"
    echo 4. Tap "Install"
    echo.
) else (
    echo.
    echo Could not automatically copy the file.
    echo.
    echo Please manually copy the APK file from:
    echo   %CD%\%APK_PATH%
    echo.
    echo To your phone's Download folder using File Explorer.
    echo.
)

pause
