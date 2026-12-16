# Email parser

Splits a string into username and domain at the first @ character and reports missing @.

**Concepts:** String manipulation; conditionals; console input.

**Original folder:** `JAVA/NetBeansProjects/emailProgram/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.emailprogram.EmailProgram
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.emailprogram.EmailProgram
```

## Validation

Example address parsed; missing @ rejected.

## Limitations

Not full email-address validation; empty parts and multiple @ characters are not rejected. Does not send email.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
