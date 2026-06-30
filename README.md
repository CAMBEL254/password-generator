# Java Secure Password Generator

A lightweight, robust command-line application that generates secure, randomized passwords based on user-defined criteria. This project highlights string manipulation, secure randomization, and robust exception handling.

## Features
- **Customizable Length**: Choose exactly how long your password should be.
- **Selectable Character Sets**: Toggle the inclusion of uppercase letters, lowercase letters, numbers, and symbols.
- **Cryptographically Secure**: Utilizes `java.security.SecureRandom` instead of the standard `Random` class to ensure the generated passwords cannot be easily predicted.
- **Error Handling**: Gracefully handles invalid inputs and logical errors (like selecting 0 character sets).

## Prerequisites
- Java Development Kit (JDK) 8 or higher.

## How to Run
1. Open a terminal or command prompt.
2. Navigate to the directory containing the Java files.
3. Compile the code:
   ```bash
   javac *.java
   ```
4. Run the application:
   ```bash
   java Main
   ```

## Learning Outcomes
This project is an excellent demonstration of:
- Understanding String Immutability and utilizing `StringBuilder` for performance.
- Using `SecureRandom` for cryptographic security.
- Managing control flow through `try-catch-finally` blocks.
