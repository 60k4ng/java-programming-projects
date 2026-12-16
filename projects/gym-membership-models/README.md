# Gym membership models

StandardPlan and PremiumPlan demonstrate constructor chaining, encapsulation, getters/setters and inheritance.

**Concepts:** Object-oriented programming; inheritance; constructors.

**Original folder:** `JAVA/NetBeansProjects/gymClassActivityWeek3/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.gymclassactivityweek3.GymClassActivityWeek3
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.gymclassactivityweek3.GymClassActivityWeek3
```

## Validation

Entry point ran; inherited gym getter and sports-court getter/setter passed in a temporary model harness.

## Limitations

The entry point only prints Hello World; VIP is an empty placeholder; group activities have no getter. This is a class-modelling exercise, not membership management software.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
