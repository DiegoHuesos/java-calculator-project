# Java Expression Calculator

Originally built as a college project in 2019.

A desktop calculator that checks arithmetic syntax, converts infix expressions to postfix notation, and evaluates them using a stack. The calculation logic is shared by Swing and JavaFX interfaces.

`src/calculadora/` contains the parser and evaluator. `src/pila/` contains the stack implementation.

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
