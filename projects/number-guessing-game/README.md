# Number guessing game

Random number from 1 to 100, high/low hints and an attempt counter.

**Concepts:** Random numbers; loops; conditionals.

**Original folder:** `JAVA/NetBeansProjects/guessingGame/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.guessinggame.GuessingGame
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.guessinggame.GuessingGame
```

## Validation

Sequential guesses from 1 to 100 reached the correct answer and clean exit.

## Limitations

Prompt incorrectly says 1 to 101; attempt count may be off by one; input outside range is not explicitly rejected.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
