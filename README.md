# Java Expression Calculator

A Java desktop calculator for evaluating arithmetic expressions with decimals and parentheses, originally built as a college project in 2019. Its Swing and JavaFX interfaces share an engine that validates input, converts infix notation to postfix, and evaluates the result. A custom array-backed stack handles operator precedence during conversion and tracks operands and intermediate results during evaluation.

## Screenshots

Both interfaces show the result of `(15 ÷ 3) × 2` and report an error when a closing parenthesis is missing.

| Swing | JavaFX |
| --- | --- |
| <img src="docs/screenshots/swing-result-cropped.png" alt="Swing calculator showing a result of 10.0" width="230"> | <img src="docs/screenshots/javafx-result-cropped.png" alt="JavaFX calculator showing a result of 10.0" width="230"> |
| <img src="docs/screenshots/swing-error-cropped.png" alt="Swing calculator reporting unmatched parentheses" width="230"> | <img src="docs/screenshots/javafx-parentheses-error.png" alt="JavaFX calculator reporting unmatched parentheses" width="230"> |

## Architecture

Both interfaces build an expression from button presses and call the same Java calculation code.

| Component | Responsibility |
| --- | --- |
| [Swing/AWT interface](src/GUI_SWING_AWT) | Provides the desktop keypad and display in a Swing frame. |
| [JavaFX interface](src/GUI_XFML) | Defines the layout in FXML and handles input in a JavaFX controller. |
| [Calculation engine](src/calculadora) | Validates input, converts infix expressions to postfix, and evaluates the result. |
| [Stack](src/pila/Pila.java) | Implements a generic last-in, first-out stack backed by a resizable array. |

The project uses JDK 8, NetBeans/Ant project files, and JUnit 4.

### Swing and JavaFX

- **Swing** builds the window and its widgets in Java. `VistaJFrameCalculadora` extends `JFrame`, uses AWT's `GridBagLayout` to arrange the keypad, and handles button clicks with action listeners. The NetBeans `.form` file also lets you edit the layout in the GUI designer.
- **JavaFX** loads a declarative FXML layout into a scene hosted by a `Stage`. `FXMLLoader` creates the controls and connects their events to a Java controller. This separates the layout from the code that handles input.

## How the calculator evaluates an expression

1. **Validate.** `AnalizaErrores` checks the input for syntax issues such as unbalanced parentheses and malformed decimal numbers.
2. **Convert to postfix.** `ConvierteAPostFija` tokenizes the input, iterates over the tokens, and uses an operator stack to defer operators according to precedence and parentheses. For example, `2 + 3 × 4` becomes `2 3 4 × +`.
3. **Evaluate.** `ResuelveExpresion` iterates over the postfix tokens and pushes numbers onto an operand stack. Each operator pops the right operand and then the left, computes the result, and pushes it back. In the example, multiplication pushes `12` and addition pushes `14`.

## Build and run on Windows

Use **PowerShell** from the repository root. Install a **JDK 8 distribution that includes JavaFX 8** to compile both interfaces. The commands below assume `java` and `javac` on your PATH come from that JDK. Check them with `java -version` and `javac -version`.

### 1. Compile both versions

~~~powershell
New-Item -ItemType Directory -Force 'build/classes' | Out-Null
$sources = (Get-ChildItem 'src' -Recurse -Filter '*.java').FullName
javac -encoding UTF-8 -d 'build/classes' $sources
~~~

Wait for compilation to succeed before launching either interface. Both versions use the same compiled output.

### 2. Launch Swing

~~~powershell
java -cp 'build/classes;src' GUI_SWING_AWT.VistaJFrameCalculadora
~~~

### 3. Launch JavaFX

Close the Swing window or run this from a second PowerShell window in the repository root.

~~~powershell
java -cp 'build/classes;src' GUI_XFML.Main
~~~

Keep `src` on the classpath so JavaFX can find its FXML and other UI resources. JavaFX 8 may print a version warning because the FXML declares JavaFX 10.0.1.

If PowerShell cannot find Java or picks a different version, replace `javac` and `java` above with calls to the executables in your JDK's `bin` directory. For example, with `$jdk` set to that directory, use `& "$jdk\javac.exe"` and `& "$jdk\java.exe"`. You can also open the included Ant project in NetBeans and select the corresponding main class.

## Tests

The existing suite is under `test/`. All 11 tests passed on JDK 8 with JUnit 4.13.2 and Hamcrest Core 1.3.

[MIT license](LICENSE)
