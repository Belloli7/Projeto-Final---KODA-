@echo off
setlocal EnableExtensions

rem KODA - preparação unica para abrir o React pelo Eclipse/Spring Boot.
rem Duplo clique neste arquivo na raiz do repositorio apos git pull.

set "BASE=%~dp0"
set "FRONT=%BASE%frontend koda"
set "STATIC=%BASE%backend\src\main\resources\static"

echo.
echo ===== KODA - Preparar interface para o Eclipse =====
echo.

if not exist "%FRONT%\package.json" (
    echo ERRO: Pasta frontend koda nao encontrada.
    goto :failure
)

where npm.cmd >nul 2>nul
if errorlevel 1 (
    echo ERRO: Node.js e npm nao encontrados no PATH.
    echo Instale o Node.js ou abra um novo terminal apos a instalacao.
    goto :failure
)

pushd "%FRONT%"
if errorlevel 1 goto :failure

if not exist "node_modules\vite\bin\vite.js" (
    echo Instalando dependencias do React...
    call npm.cmd ci
    if errorlevel 1 goto :failure_popd
)

echo Gerando arquivos de producao do React...
call npm.cmd run build
if errorlevel 1 goto :failure_popd

if not exist "dist\index.html" (
    echo ERRO: O build nao gerou dist\index.html.
    goto :failure_popd
)

if not exist "%STATIC%" mkdir "%STATIC%"
if errorlevel 1 goto :failure_popd

echo Copiando interface para os recursos estaticos do Spring Boot...
robocopy "dist" "%STATIC%" /E /NFL /NDL /NJH /NJS /NP /R:1 /W:1 >nul
if errorlevel 8 (
    echo ERRO: Falha na copia dos arquivos.
    goto :failure_popd
)

popd

echo.
echo SUCESSO. Interface preparada sem precisar iniciar o Vite/PowerShell.
echo 1. Abra o Eclipse e atualize o projeto backend com F5.
echo 2. Execute KodaApplication.java com Run As - Java Application.
echo 3. Abra http://localhost:8080/ no navegador.
echo.
echo Se alterar o React ou suas capas, execute este arquivo novamente.
echo.
pause
exit /b 0

:failure_popd
popd
:failure
echo.
echo Preparacao nao concluida. Veja a mensagem de erro acima.
echo.
pause
exit /b 1
