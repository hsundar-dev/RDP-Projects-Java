@echo off
setlocal enabledelayedexpansion
set "root=%cd%"
chcp 65001

>sources.txt (
  for /R %%f in (*.java) do (
    set "file=%%f"
    set "file=!file:%root%\=!"
    echo !file!
  )
)
javac -d out @sources.txt
cd out
java Main
pause