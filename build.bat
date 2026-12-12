@echo off
REM ============================================================
REM Lab4 实验 3：Jenkins Freestyle Project 构建步骤脚本
REM 用法：Jenkins 任务 -> 构建步骤 -> 执行 Windows 批处理命令
REM       第一行：set GH_TOKEN=你的 classic token
REM       第二行：call build.bat
REM 注意：真实 token 只填在 Jenkins 中，不要提交到仓库
REM ============================================================
setlocal

REM Jenkins 服务不继承当前用户 PATH，因此使用 Maven 与 gh 的绝对路径。
set MVN="C:\Users\HUAWEI\.local\share\apache-maven-3.9.16\bin\mvn.cmd"
set GH="C:\Program Files\GitHub CLI\gh.exe"

REM GitHub Personal Access Token (classic)，需勾选 repo 与 admin:org。
REM 在 Jenkins 构建步骤中设置 GH_TOKEN，禁止把真实 token 写入本文件或提交仓库。
if "%GH_TOKEN%"=="" (
    echo [Lab4] GH_TOKEN is missing. Set it in the Jenkins build step.
    exit /b 1
)

REM ---------- 1. 运行单元测试 ----------
call %MVN% test
if errorlevel 1 (
    echo [Lab4] Maven tests failed, stop before creating PR.
    exit /b 1
)

REM ---------- 2. 自动创建从 dev 到 main 的 Pull Request ----------
%GH% pr create --title "Auto PR from dev-Jenkins to main" --body "This is an auto PR from Jenkins." --base main --head dev --repo WTandWind/Lab4-2024113258

endlocal
