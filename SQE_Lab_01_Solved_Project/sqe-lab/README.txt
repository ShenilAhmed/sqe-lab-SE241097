SQE Lab 01 - Maven/JUnit project

Requirements:
- JDK 17
- Apache Maven
- Git

Run tests:
1. Open PowerShell in this folder.
2. Run: mvn test

The project contains Calculator.java and eight JUnit 5 tests.
For Task 7, temporarily change the expected result in testAdd from 5 to 6,
run mvn test, capture BUILD FAILURE, then restore 5 and run mvn test again.

For Task 8, temporarily change multiply() from:
    return a * b;
to:
    return a + b;
Run mvn test and observe the multiplication test fail. Then restore
    return a * b;
and run mvn test again.
