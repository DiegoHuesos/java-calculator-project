# Java Expression Calculator

A Java desktop calculator for arithmetic expressions with decimals and parentheses. Built as a college project in 2019, it offers Swing and JavaFX interfaces.

| Operation | Swing | JavaFX |
| --- | --- | --- |
| Successful | <img src="docs/screenshots/swing-result-cropped.png" alt="Swing calculator showing a result of 10.0" width="230"> | <img src="docs/screenshots/javafx-result-cropped.png" alt="JavaFX calculator showing a result of 10.0" width="230"> |
| Invalid | <img src="docs/screenshots/swing-error-cropped.png" alt="Swing calculator reporting unmatched parentheses" width="230"> | <img src="docs/screenshots/javafx-parentheses-error.png" alt="JavaFX calculator reporting unmatched parentheses" width="230"> |

## Build and run on Windows

Open PowerShell in the repository root. Use a **JDK 8 distribution that includes JavaFX 8**. Set the path to its `bin` directory once per PowerShell window. The example below uses JDK 8 Update 162. If you have a different JDK 8 update that includes JavaFX 8, replace the quoted path with the path to its `bin` folder (the folder containing `java.exe` and `javac.exe`).

~~~powershell
$jdk = 'C:\Program Files\Java\jdk1.8.0_162\bin'
& "$jdk\javac.exe" -version
& "$jdk\java.exe" -version
~~~

Both version checks should report a version starting with `1.8.0`. If either reports Java 11, 17, 21, or another major version, point `$jdk` to a separate JDK 8 installation that includes JavaFX 8. You can keep your other Java installations. The version checks confirm the Java version, so also confirm that your JDK distribution bundles JavaFX 8.

### Compile both interfaces

~~~powershell
New-Item -ItemType Directory -Force 'build/classes' | Out-Null
$sources = (Get-ChildItem 'src' -Recurse -Filter '*.java').FullName
& "$jdk\javac.exe" -encoding UTF-8 -d 'build/classes' $sources
~~~

### Run Swing

~~~powershell
& "$jdk\java.exe" -cp 'build/classes;src' GUI_SWING_AWT.VistaJFrameCalculadora
~~~

### Run JavaFX

~~~powershell
& "$jdk\java.exe" -cp 'build/classes;src' GUI_XFML.Main
~~~

The `src` classpath entry lets JavaFX load its FXML and other resources. JavaFX 8 may print a warning because the FXML declares JavaFX 10.0.1. You can also open the included Ant project in NetBeans and select either main class.

## Architecture

| Component | Responsibility |
| --- | --- |
| [Swing/AWT](src/GUI_SWING_AWT) | Builds the interface in Java with a `JFrame` and AWT's `GridBagLayout`. Swing action listeners handle button clicks, and NetBeans can edit the layout through the accompanying `.form` file. |
| [JavaFX](src/GUI_XFML) | Declares the layout in FXML. `FXMLLoader` loads it into a scene displayed by a `Stage` and wires button events to a Java controller. |
| [Calculation engine](src/calculadora) | Provides the shared expression logic for both interfaces. |
| [Stack](src/pila/Pila.java) | Implements a generic last-in, first-out stack backed by a resizable array. |

## How the calculator evaluates an expression

1. **Validate.** `AnalizaErrores` checks the input for syntax issues such as unbalanced parentheses and malformed decimal numbers.
2. **Convert to postfix.** `ConvierteAPostFija` tokenizes the input and uses an operator stack to handle precedence and parentheses. For example, `2 + 3 × 4` becomes `2 3 4 × +`.
3. **Evaluate.** `ResuelveExpresion` iterates over the postfix tokens and pushes numbers onto an operand stack. Each operator pops the right operand and then the left, computes the result, and pushes it back. In the example, multiplication pushes `12` and addition pushes `14`.

## Tests

The [JUnit 4 tests](test/calculadora) cover syntax validation, infix-to-postfix conversion, and postfix evaluation. The suite of 12 tests was verified on JDK 8 with JUnit 4.13.2 and Hamcrest Core 1.3.

## License

[MIT](LICENSE)
