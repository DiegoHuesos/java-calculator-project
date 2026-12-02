# Java Expression Calculator

A Java desktop calculator for evaluating arithmetic expressions with decimals and parentheses, originally built as a college project in 2019. Its Swing and JavaFX interfaces share an engine that validates input, converts infix notation to postfix, and evaluates the result. A custom array-backed stack handles operator precedence during conversion and tracks operands and intermediate results during evaluation.

## Screenshots

Both interfaces show the result of `(15 ÷ 3) × 2` and report an error when a closing parenthesis is missing.

| Swing | JavaFX |
| --- | --- |
| <img src="docs/screenshots/swing-result.png" alt="Swing calculator showing a result of 10.0" width="230"> | <img src="docs/screenshots/javafx-result.png" alt="JavaFX calculator showing a result of 10.0" width="230"> |
| <img src="docs/screenshots/swing-error.png" alt="Swing calculator reporting unmatched parentheses" width="230"> | <img src="docs/screenshots/javafx-error.png" alt="JavaFX calculator reporting unmatched parentheses" width="230"> |

## Architecture

Both interfaces build an expression from button presses and call the same Java calculation code.

| Component | Responsibility |
| --- | --- |
| [Swing/AWT interface](src/GUI_SWING_AWT) | Provides the desktop keypad and display in a Swing frame. |
| [JavaFX interface](src/GUI_XFML) | Defines the layout in FXML and handles input in a JavaFX controller. |
| [Calculation engine](src/calculadora) | Validates input, converts infix expressions to postfix, and evaluates the result. |
| [Stack](src/pila/Pila.java) | Implements a generic last-in, first-out stack backed by a resizable array. |

The project uses JDK 8, NetBeans/Ant project files, and JUnit 4.

## How the calculator evaluates an expression

1. **Validate.** `AnalizaErrores` checks the input for syntax issues such as unbalanced parentheses and malformed decimal numbers.
2. **Convert to postfix.** `ConvierteAPostFija` tokenizes the input, iterates over the tokens, and uses an operator stack to defer operators according to precedence and parentheses. For example, `2 + 3 × 4` becomes `2 3 4 × +`.
3. **Evaluate.** `ResuelveExpresion` iterates over the postfix tokens and pushes numbers onto an operand stack. Each operator pops the right operand and then the left, computes the result, and pushes it back. In the example, multiplication pushes `12` and addition pushes `14`.

## Run on Windows

Use JDK 8. Use a distribution that includes JavaFX 8 to compile all sources, as in the verified build below. From the repository root in PowerShell:

~~~powershell
New-Item -ItemType Directory -Force build/classes | Out-Null
$sources = (Get-ChildItem src -Recurse -Filter '*.java').FullName
javac -encoding UTF-8 -d build/classes $sources
java -cp "build/classes;src" GUI_SWING_AWT.VistaJFrameCalculadora
~~~

For the JavaFX interface, run `java -cp "build/classes;src" GUI_XFML.Main`. The source directory on the runtime classpath makes UI assets available. You can also open the existing project in NetBeans and run the Swing entry point.

## Tests

The existing suite is under `test/`. All 11 tests passed on JDK 8 with JUnit 4.13.2 and Hamcrest Core 1.3.

[MIT license](LICENSE)
