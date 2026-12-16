# Payroll and shift modelling

Class-based employee and shift models, hourly pay calculation, Java date/time and Duration APIs. The main program separately demonstrates duration until 17:00 and a hardcoded example rate.

**Concepts:** Object modelling; static utility methods; dates and durations.

**Original folder:** `JAVA/NetBeansProjects/Packages/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.packages.Packages
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.packages.Packages
```

## Validation

Main time calculation started; model test with 7.5 hours at 50 returned 375.

## Limitations

The payroll model is not wired into a full application; no overtime/tax rules; an uninitialized shift can fail. Main duration can be negative after 17:00.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
