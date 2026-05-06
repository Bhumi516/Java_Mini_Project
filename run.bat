@echo off
echo Compiling...
javac -cp src src/library/*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)
echo Running Library Management System...
java -cp src library.Launcher
pause
