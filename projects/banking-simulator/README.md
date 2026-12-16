# Banking simulator

Console menu for showing a simulated balance, depositing, withdrawing, rejecting negative amounts and insufficient funds, and exiting.

**Concepts:** Methods; switch; loops; input handling.

**Original folder:** `JAVA/NetBeansProjects/bankingProgram/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.bankingprogram.BankingProgram
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.bankingprogram.BankingProgram
```

## Validation

Balance, deposit, withdrawal, insufficient funds and exit passed.

## Limitations

Uses double and in-memory demo values; no financial accounts, persistence or authentication. Nonnumeric/non-finite input is not robustly handled.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
