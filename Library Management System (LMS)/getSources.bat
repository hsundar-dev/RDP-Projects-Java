@echo off
setlocal enabledelayedexpansion
set "root=%cd%"

>sources.txt (
  for /R %%f in (*.java) do (
    set "file=%%f"
    set "file=!file:%root%\=!"
    echo !file!
  )
)
endlocal
