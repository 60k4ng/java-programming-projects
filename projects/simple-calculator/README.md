# Simple calculator

Four-option calculator for addition, subtraction, division and multiplication.

**Concepts:** Switch; arithmetic; numeric input.

**Original folder:** `JAVA/NetBeansProjects/simpleCalculatorProgram/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.simplecalculatorprogram.SimpleCalculatorProgram
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.simplecalculatorprogram.SimpleCalculatorProgram
```

## Validation

All four operations passed for 8 and 4.

## Limitations

No explicit division-by-zero or malformed numeric input handling.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
