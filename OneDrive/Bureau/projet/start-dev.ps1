# ============================================================================
# Script de Démarrage Rapide - InternshipFlow
# ============================================================================
# Ce script automatise le démarrage de l'application InternshipFlow avec MariaDB
# ============================================================================

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  InternshipFlow - Démarrage Rapide" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Vérifier que Docker est installé
Write-Host "[1/6] Vérification de Docker..." -ForegroundColor Yellow
try {
    $dockerVersion = docker --version
    Write-Host "✅ Docker installé: $dockerVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ Docker n'est pas installé ou n'est pas dans le PATH" -ForegroundColor Red
    exit 1
}

# Vérifier que Docker Desktop est démarré
Write-Host "[2/6] Vérification que Docker Desktop est démarré..." -ForegroundColor Yellow
try {
    docker ps | Out-Null
    Write-Host "✅ Docker Desktop est démarré" -ForegroundColor Green
} catch {
    Write-Host "❌ Docker Desktop n'est pas démarré!" -ForegroundColor Red
    Write-Host "   Veuillez démarrer Docker Desktop et réessayer." -ForegroundColor Yellow
    exit 1
}

# Démarrer MariaDB
Write-Host "[3/6] Démarrage de MariaDB..." -ForegroundColor Yellow
Set-Location "c:\Users\chtio\OneDrive\Bureau\projet"
docker-compose up -d mariadb

if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ MariaDB démarré avec succès" -ForegroundColor Green
} else {
    Write-Host "❌ Erreur lors du démarrage de MariaDB" -ForegroundColor Red
    exit 1
}

# Attendre que MariaDB soit prêt
Write-Host "[4/6] Attente que MariaDB soit prêt..." -ForegroundColor Yellow
Start-Sleep -Seconds 10

$maxAttempts = 30
$attempt = 0
$ready = $false

while ($attempt -lt $maxAttempts -and -not $ready) {
    $attempt++
    try {
        $logs = docker-compose logs mariadb 2>&1 | Select-String "ready for connections"
        if ($logs) {
            $ready = $true
            Write-Host "✅ MariaDB est prêt!" -ForegroundColor Green
        } else {
            Write-Host "   Tentative $attempt/$maxAttempts..." -ForegroundColor Gray
            Start-Sleep -Seconds 2
        }
    } catch {
        Write-Host "   Tentative $attempt/$maxAttempts..." -ForegroundColor Gray
        Start-Sleep -Seconds 2
    }
}

if (-not $ready) {
    Write-Host "❌ Timeout: MariaDB n'est pas prêt après $maxAttempts tentatives" -ForegroundColor Red
    Write-Host "   Vérifiez les logs: docker-compose logs mariadb" -ForegroundColor Yellow
    exit 1
}

# Compiler le backend
Write-Host "[5/6] Compilation du backend..." -ForegroundColor Yellow
Set-Location "c:\Users\chtio\OneDrive\Bureau\projet\backend"
mvn clean install -DskipTests -q

if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Backend compilé avec succès" -ForegroundColor Green
} else {
    Write-Host "❌ Erreur lors de la compilation du backend" -ForegroundColor Red
    exit 1
}

# Afficher les instructions pour démarrer le backend
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Configuration terminée!" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Pour démarrer le backend, exécutez:" -ForegroundColor Yellow
Write-Host "  cd c:\Users\chtio\OneDrive\Bureau\projet\backend" -ForegroundColor White
Write-Host "  mvn spring-boot:run" -ForegroundColor White
Write-Host ""
Write-Host "Ensuite, testez l'application:" -ForegroundColor Yellow
Write-Host "  - Health Check: http://localhost:8081/api/actuator/health" -ForegroundColor White
Write-Host "  - Swagger UI: http://localhost:8081/api/swagger-ui.html" -ForegroundColor White
Write-Host ""
Write-Host "Pour exécuter les tests SQL:" -ForegroundColor Yellow
Write-Host "  docker exec -i internshipflow-mariadb mysql -uroot -proot123 internshipflow < c:\Users\chtio\OneDrive\Bureau\projet\test-mariadb.sql" -ForegroundColor White
Write-Host ""
Write-Host "Pour arrêter MariaDB:" -ForegroundColor Yellow
Write-Host "  docker-compose stop mariadb" -ForegroundColor White
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Demander si l'utilisateur veut démarrer le backend maintenant
$response = Read-Host "Voulez-vous démarrer le backend maintenant? (O/N)"
if ($response -eq "O" -or $response -eq "o") {
    Write-Host ""
    Write-Host "[6/6] Démarrage du backend..." -ForegroundColor Yellow
    Write-Host "   Appuyez sur Ctrl+C pour arrêter le backend" -ForegroundColor Gray
    Write-Host ""
    mvn spring-boot:run
} else {
    Write-Host ""
    Write-Host "✅ Prêt! Démarrez le backend quand vous le souhaitez." -ForegroundColor Green
    Write-Host ""
}
