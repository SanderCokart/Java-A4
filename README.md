# Java A4 — calculator coursework (Domein A Level 4)

School project: a Swing calculator. Intermediate iterations
(`assignment4`, `version1_manager`, `version3_subscriptionOnChange`) were
removed during modernization; `final_assignment` is the maintained version.
`assignment5` (VAT helper) and `assignment6` (invoice console demo) remain.

## What the assignment was

Domein A Level 4 Java coursework: `assignment4` (invoice MVC),
`assignment5` (VAT/Btw helper), `assignment6` (invoice rows), counter
experiments published as `version1_manager` and
`version3_subscriptionOnChange` (property-change subscription), and
`final_assignment` — the calculator that superseded the earlier
versions, with model tests. Functional/technical design documents for
the final assignment are the `.docx` files in `src\`.

## Stack after modernization

- Temurin JDK 25 (see `..\SDK\temurin-jdk-25.0.5.1+2`)
- Swing + FlatLaf 3.8 dark theme (`lib\flatlaf-3.8.jar`)
- JUnit 5.5.0-RC1 jars in `lib\` for `ModelTest` (test compile only)

## Run

```powershell
$cp = "out\classes;" + ((Get-ChildItem lib\*.jar | ForEach-Object FullName) -join ';')
..\SDK\temurin-jdk-25.0.5.1+2\bin\javac.exe -cp $cp -d out\classes (Get-ChildItem src,test -Recurse -Filter *.java).FullName
..\SDK\temurin-jdk-25.0.5.1+2\bin\java.exe --enable-native-access=ALL-UNNAMED -cp $cp final_assignment.Runner
```

## Verify

Type `7 + 8 =` → display shows `15.0`. Hover highlights buttons (operators
flash red); the *Dark Mode* checkbox toggles the whole calculator between
dark and light schemes. The `--enable-native-access` flag silences FlatLaf's
JDK 25 native-library warning.
