# Dice roller

Uses Java Random to simulate a requested number of six-sided dice, prints ASCII dice faces and adds the rolls.

**Concepts:** Random numbers; loops; methods; switch; text blocks.

**Original folder:** `JAVA/NetBeansProjects/diceRollingProgram/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.dicerollingprogram.DiceRollingProgram
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.dicerollingprogram.DiceRollingProgram
```

## Validation

Three rolls within 1–6, sum matched total; zero rolls rejected.

## Limitations

Does not handle noninteger input or cap the number of rolls.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
