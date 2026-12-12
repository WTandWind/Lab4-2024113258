@echo off
REM ============================================================
REM Lab4 实验 3：Jenkins Freestyle Project 构建步骤脚本
REM 用法：Jenkins 任务 -> 构建步骤 -> 执行 Windows 批处理命令
REM       命令填：build.bat（或脚本的绝对路径）
REM 注意：GH_TOKEN 只能用你自己的 classic token 替换，不要提交到仓库
REM ============================================================
setlocal

REM 如 Jenkins 环境找不到 mvn / gh，请改成绝对路径并加双引号，例如：
REM set MVN="C:\Users\HUAWEI\apache-maven-3.9.9\bin\mvn"
REM set GH="C:\Program Files\GitHub CLI\gh.exe"
set MVN=mvn
set GH=gh

REM GitHub Personal Access Token (classic)，需勾选 repo 与 admin:org
set GH_TOKEN=ghp_XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX

REM ---------- 1. 运行单元测试 ----------
%MVN% test
if errorlevel 1 (
    echo [Lab4] Maven tests failed, stop before creating PR.
    exit /b 1
)

REM ---------- 2. 自动创建从 dev 到 main 的 Pull Request ----------
%GH% pr create --title "Auto PR from dev-Jenkins to main" --body "This is an auto PR from Jenkins." --base main --head dev --repo WTandWind/Lab4-2024113258

endlocal
