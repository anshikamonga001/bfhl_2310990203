$url = 'http://localhost:8080/bfhl'
$body = @{
    data = @("a", "1", "334", "4", "R", "$")
} | ConvertTo-Json -Depth 5

$maxRetries = 20
$retryCount = 0
$success = $false

while ($retryCount -lt $maxRetries) {
    try {
        $response = Invoke-RestMethod -Uri $url -Method Post -Body $body -ContentType 'application/json'
        Write-Host "============================="
        Write-Host "Success! Response received:"
        Write-Host "============================="
        $response | ConvertTo-Json -Depth 5
        $success = $true
        break
    } catch {
        Write-Host "Waiting for server to start... ($retryCount/$maxRetries)"
        Start-Sleep -Seconds 2
        $retryCount++
    }
}

if (-not $success) {
    Write-Host "Failed to connect to the server."
}
