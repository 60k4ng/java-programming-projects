# Shopping cart calculator

Prompts for a single item, unit price and quantity and calculates the order total.

**Concepts:** Console input; arithmetic; data types.

**Original folder:** `JAVA/NetBeansProjects/shoppingCartProgram/`  
**Status:** Educational exercise; Java 21 compatibility compilation passed.

## Run

From this project's folder, with Java 25 and Maven installed (original configuration):

```bash
mvn clean compile
java -cp target/classes com.mycompany.shoppingcartprogram.ShoppingCartProgram
```

For direct Java 21 compilation on Windows PowerShell instead:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build $sources
java -cp build com.mycompany.shoppingcartprogram.ShoppingCartProgram
```

## Validation

Three items at 25 produced R75.0.

## Limitations

Accepts only integer unit-price input; negative quantity/price not rejected; no persistent cart or real checkout.

The original Java source is preserved byte for byte. The original Maven POM is also preserved.
