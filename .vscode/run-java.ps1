
param(
    [Parameter(Mandatory = $true)]
    [string]$Source
)

$ErrorActionPreference = "Stop"

# Project directories
$root = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$src = Join-Path $root "israfil/src"
$build = Join-Path $root "israfil/build"
$lib = Join-Path $root "israfil/lib"

# Check source file
if (!(Test-Path $Source)) {
    Write-Error "Java source file not found: $Source"
    exit 1
}

# Create build directory
New-Item -ItemType Directory -Force -Path $build | Out-Null

# Collect every Java source file
$files = @(
    Get-ChildItem -Path $src -Recurse -Filter "*.java" |
    ForEach-Object { $_.FullName }
)

if ($files.Count -eq 0) {
    Write-Error "No Java source files found."
    exit 1
}

# Compile all Java files into build
Write-Host "`n========== COMPILING JAVA PROJECT ==========" -ForegroundColor Cyan

$classpath = $build

if (Test-Path $lib) {
    $classpath += ";" + (Join-Path $lib "*")
}

& javac -encoding UTF-8 -cp $classpath -d $build $files

if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed."
    exit $LASTEXITCODE
}

# Detect package declaration
$content = Get-Content -LiteralPath $Source -Raw

$package = ""

if ($content -match '(?m)^\s*package\s+([\w.]+)\s*;') {
    $package = $Matches[1]
}

# Get class name from file name
$className = [IO.Path]::GetFileNameWithoutExtension($Source)

# Construct fully qualified class name
if ($package) {
    $mainClass = "$package.$className"
} else {
    $mainClass = $className
}

Write-Host "`n========== RUNNING JAVA PROGRAM ==========" -ForegroundColor Green
Write-Host "Class: $mainClass"
Write-Host "Output: israfil/build"
Write-Host ""

# Execute selected Java class
& java -cp $classpath $mainClass

exit $LASTEXITCODE
