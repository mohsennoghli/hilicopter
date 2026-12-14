@echo off
setlocal
cd /d "%~dp0frontend"

if not exist "node_modules\@angular\cli\bin\ng" (
  echo frontend\node_modules is missing.
  echo Without internet, copy a complete node_modules folder from a machine where npm install was already done.
  exit /b 1
)

set "NODE_EXE=node"
if exist "C:\node14\node-v14.21.3-win-x64\node.exe" set "NODE_EXE=C:\node14\node-v14.21.3-win-x64\node.exe"

echo Using Node executable: %NODE_EXE%
"%NODE_EXE%" --version
echo Starting frontend on http://localhost:4200
"%NODE_EXE%" node_modules\@angular\cli\bin\ng serve --proxy-config proxy.conf.json --host 0.0.0.0 --port 4200
