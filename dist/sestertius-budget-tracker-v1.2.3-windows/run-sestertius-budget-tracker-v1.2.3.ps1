$jar = Join-Path $PSScriptRoot "sestertius-budget-tracker-v1.2.3.jar"
& java -jar $jar
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
