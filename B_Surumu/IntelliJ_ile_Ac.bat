@echo off
setlocal
title Kitap Takip B - IntelliJ IDEA
pushd "%~dp0" || exit /b 1
if not exist "src\Main.java" goto source_missing
set "IDEA_EXE="
for /d %%D in ("%ProgramFiles%\JetBrains\IntelliJ IDEA*") do if exist "%%~fD\bin\idea64.exe" set "IDEA_EXE=%%~fD\bin\idea64.exe"
if not defined IDEA_EXE for /d %%D in ("%LOCALAPPDATA%\Programs\IntelliJ IDEA*") do if exist "%%~fD\bin\idea64.exe" set "IDEA_EXE=%%~fD\bin\idea64.exe"
if not defined IDEA_EXE for /f "delims=" %%I in ('where idea64.exe 2^>nul') do set "IDEA_EXE=%%I"
if not defined IDEA_EXE goto not_found
if not exist ".idea" mkdir ".idea"
if not exist ".idea\runConfigurations" mkdir ".idea\runConfigurations"
rem Proje ayarlari sadece ilk acilista olusturulur. Var olan ayarlar korunur.
if not exist ".idea\B_Surumu.iml" (
    >".idea\B_Surumu.iml" echo(^<?xml version="1.0" encoding="UTF-8"?^>
    >>".idea\B_Surumu.iml" echo(^<module type="JAVA_MODULE" version="4"^>
    >>".idea\B_Surumu.iml" echo(  ^<component name="NewModuleRootManager" inherit-compiler-output="true"^>
    >>".idea\B_Surumu.iml" echo(    ^<exclude-output /^>
    >>".idea\B_Surumu.iml" echo(    ^<content url="file://$MODULE_DIR$/../src"^>
    >>".idea\B_Surumu.iml" echo(      ^<sourceFolder url="file://$MODULE_DIR$/../src" isTestSource="false" /^>
    >>".idea\B_Surumu.iml" echo(    ^</content^>
    >>".idea\B_Surumu.iml" echo(    ^<orderEntry type="inheritedJdk" /^>
    >>".idea\B_Surumu.iml" echo(    ^<orderEntry type="sourceFolder" forTests="false" /^>
    >>".idea\B_Surumu.iml" echo(  ^</component^>
    >>".idea\B_Surumu.iml" echo(^</module^>
)
if not exist ".idea\misc.xml" (
    >".idea\misc.xml" echo(^<?xml version="1.0" encoding="UTF-8"?^>
    >>".idea\misc.xml" echo(^<project version="4"^>
    >>".idea\misc.xml" echo(  ^<component name="ProjectRootManager" version="2" languageLevel="JDK_17" project-jdk-name="temurin-25" project-jdk-type="JavaSDK"^>
    >>".idea\misc.xml" echo(    ^<output url="file://$PROJECT_DIR$/out" /^>
    >>".idea\misc.xml" echo(  ^</component^>
    >>".idea\misc.xml" echo(^</project^>
)
if not exist ".idea\modules.xml" (
    >".idea\modules.xml" echo(^<?xml version="1.0" encoding="UTF-8"?^>
    >>".idea\modules.xml" echo(^<project version="4"^>^<component name="ProjectModuleManager"^>^<modules^>^<module fileurl="file://$PROJECT_DIR$/.idea/B_Surumu.iml" filepath="$PROJECT_DIR$/.idea/B_Surumu.iml" /^>^</modules^>^</component^>^</project^>
)
if not exist ".idea\runConfigurations\B_Kitap_Takip.xml" (
    >".idea\runConfigurations\B_Kitap_Takip.xml" echo(^<component name="ProjectRunConfigurationManager"^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(  ^<configuration default="false" name="B_Kitap_Takip" type="Application" factoryName="Application"^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(    ^<option name="MAIN_CLASS_NAME" value="Main" /^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(    ^<module name="B_Surumu" /^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(    ^<option name="WORKING_DIRECTORY" value="$PROJECT_DIR$" /^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(    ^<method v="2"^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(      ^<option name="Make" enabled="true" /^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(    ^</method^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(  ^</configuration^>
    >>".idea\runConfigurations\B_Kitap_Takip.xml" echo(^</component^>
)
if not exist ".gitignore" (
    >".gitignore" echo .idea/
    >>".gitignore" echo *.iml
    >>".gitignore" echo *.class
    >>".gitignore" echo out/
    >>".gitignore" echo bin/
    >>".gitignore" echo IntelliJ_ile_Ac.bat
)
attrib +h ".idea" >nul 2>nul
attrib +h ".idea\B_Surumu.iml" >nul 2>nul
attrib +h ".gitignore" >nul 2>nul
if /i "%~1"=="--kontrol" (
    echo IntelliJ bulundu: "%IDEA_EXE%"
    echo Proje ayarlari olusturuldu.
    popd
    exit /b 0
)
echo IntelliJ IDEA aciliyor...
start "" "%IDEA_EXE%" "%CD%"
popd
exit /b 0
:not_found
echo IntelliJ IDEA bulunamadi.
echo IntelliJ IDEA icinde File - Open ile bu klasoru secin.
popd
pause
exit /b 1

:source_missing
echo ZIP dosyasini once tamamen cikarin. src\Main.java bulunamadi.
popd
pause
exit /b 1
