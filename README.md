# Bank Account

A small Java bank account app built with Maven. The `BankAccount` class can deposit money, withdraw money, and check the balance. A JUnit test checks the withdraw method.

## Project structure

| File | Purpose |
| --- | --- |
| `src/main/java/com/mcnz/maven/BankAccount.java` | The `BankAccount` class with `depositAmount`, `withdrawAmount`, `checkBalance`, and a `main` method. |
| `src/test/java/com/mcnz/maven/BankAccountTest.java` | JUnit test for `withdrawAmount` and `checkBalance`. |
| `pom.xml` | Maven project file with the JUnit dependency. |

## Requirements

- Java 17 or newer
- Maven 3.9 or newer, or Eclipse with the Maven (m2e) plugin

## Run the tests

```sh
mvn test
```

Maven compiles the code and runs the test in `BankAccountTest`. A successful run ends with `BUILD SUCCESS`.

## Run the demo

```sh
mvn compile
java -cp target/classes com.mcnz.maven.BankAccount
```

The `main` method starts with a balance of 40000, deposits 2000, and prints the new balance.

## Open in Eclipse

Select **File > Import > Maven > Existing Maven Projects**, then select this project folder.
