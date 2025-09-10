Utility Library - JUnit 5 Tests
=============================

This Maven Java project contains:
- src/main/java/com/example/utils:
    - Calculator.java
    - StringUtils.java
    - BankAccount.java

- src/test/java/com/example/utils:
    - CalculatorTest.java
    - StringUtilsTest.java
    - BankAccountTest.java

How to run tests:
1. Ensure you have Java (17+) and Maven installed.
2. From the project root run:
   mvn test

The tests include:
- Positive and negative scenarios.
- Parameterized tests (Calculator.add and StringUtils.isPalindrome).
- Lifecycle hooks (@BeforeEach, @BeforeAll, @AfterAll).

