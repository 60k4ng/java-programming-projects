# ID format validator

Checks whether a string contains 13 characters and can be parsed as a long; handles NumberFormatException.

**Concepts:** Validation; exceptions; try-with-resources.

**Original folder:** `JAVA/NetBeansProjects/IDValidatorApp/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with a Java JDK installed:

```bash
mkdir build
javac -d build src/idvalidatorapp/IDValidatorApp.java
java -cp build idvalidatorapp.IDValidatorApp
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build idvalidatorapp.IDValidatorApp
```

## Validation

Thirteen zero digits accepted; short and alphabetic input rejected.

## Limitations

Not a real identity verification tool: no checksum/date/citizenship checks; Java accepts a leading sign during numeric parsing. Use fictional input only.

The original Java source is preserved byte for byte. Original Ant/NetBeans-generated configuration was deliberately omitted; direct compilation requires no Ant project.
