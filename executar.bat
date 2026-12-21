@echo off

if not exist out mkdir out

echo Compilando RPG...Compilando

javac -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/RPG/Main.java

if errorlevel 1 (
    echo Erro na compilação!
    pause
    exit /b
)

echo Iniciando Cronicas de Ettoria...

java -cp out RPG.Main

::Arquivo feito para executar o código direto no terminal
::através do comando .\executar.bat para o método limparTela()
::funcionar, porque o console interno da IDE utilizada(IntelliJ)
::não interpreta corretamente os códigos ANSI.