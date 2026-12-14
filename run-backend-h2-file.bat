@echo off
setlocal
cd /d "%~dp0backend"

if exist ".m2\repository" set "MAVEN_REPO=.m2\repository"
if not defined MAVEN_REPO if exist "..\.m2\repository" set "MAVEN_REPO=..\.m2\repository"
if not defined MAVEN_REPO set "MAVEN_REPO=%USERPROFILE%\.m2\repository"

set "JAVA_VERSION_RAW="
for /f "tokens=3" %%V in ('mvn -version ^| findstr /B /C:"Java version:"') do set "JAVA_VERSION_RAW=%%V"
if not defined JAVA_VERSION_RAW (
  echo Could not detect the Java version used by Maven.
  echo Check that Maven is installed and JAVA_HOME points to JDK 17 or newer.
  exit /b 1
)
for /f "delims=." %%M in ("%JAVA_VERSION_RAW%") do set "JAVA_MAJOR=%%M"
if %JAVA_MAJOR% LSS 17 (
  echo Java %JAVA_VERSION_RAW% is too old. JDK 17 or newer is required.
  exit /b 1
)
if %JAVA_MAJOR% GTR 23 set "JAVA_MAJOR=23"

echo Using Maven local repository: %MAVEN_REPO%
echo Building for Java %JAVA_MAJOR% with Maven Java %JAVA_VERSION_RAW%
call mvn -o -Dmaven.repo.local="%MAVEN_REPO%" -Djava.version=%JAVA_MAJOR% clean package -DskipTests
if errorlevel 1 exit /b %errorlevel%

set "JAR_FILE="
for %%F in (target\*.jar) do set "JAR_FILE=%%F"
if not defined JAR_FILE (
  echo Backend jar was not found under backend\target.
  exit /b 1
)

set "JAVA_EXE=java"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"

if not exist data mkdir data
echo Starting backend on http://localhost:8080
echo H2 data folder: %CD%\data
"%JAVA_EXE%" -jar "%JAR_FILE%" --spring.profiles.active=h2-file
