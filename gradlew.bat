@echo off
setlocal
set DIST_URL=https://services.gradle.org/distributions/gradle-9.2.1-bin.zip
set CACHE=%USERPROFILE%\.gradle\wrapper\dists\gradle-9.2.1-bin\local
if not exist "%CACHE%\gradle-9.2.1\bin\gradle.bat" (
  mkdir "%CACHE%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest '%DIST_URL%' -OutFile '%CACHE%\gradle.zip'; Expand-Archive -Force '%CACHE%\gradle.zip' '%CACHE%'; Remove-Item '%CACHE%\gradle.zip'"
)
call "%CACHE%\gradle-9.2.1\bin\gradle.bat" %*
