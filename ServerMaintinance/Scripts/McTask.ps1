$startScript = Join-Path $PSScriptRoot "start-minecraft.ps1"

$action = New-ScheduledTaskAction `
    -Execute "powershell.exe" `
    -Argument "-NoProfile -ExecutionPolicy Bypass -File `"$startScript`""

$trigger = New-ScheduledTaskTrigger -AtLogOn

Register-ScheduledTask `
    -TaskName "MC Server Start" `
    -Action $action `
    -Trigger $trigger `
    -RunLevel Highest `
    -Force