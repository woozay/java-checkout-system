# Java Checkout System

A simple checkout system for a shop that sells only Apples Oranges

---

## Requirements

- Java 21

---
## Build & Run

From the project root:

### Option 1
```bash
./gradlew build
```
Run
```bash
./gradlew run --args="Apple,Apple,Orange,Apple"
```

### Option 2
```bash
javac src/main/java/org/example/Main.java 
```
Run
```bash
java -cp src/main/java org.example.Main Apple,Apple,Orange,Apple
```
---
## Tests
```bash
./gradlew test
```
Test results will appear in: build/reports/tests/test/index.html