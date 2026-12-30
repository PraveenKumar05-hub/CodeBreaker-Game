# 🔐 Code Breaker – Java Console Game

## 📌 Project Overview

Code Breaker is a simple number-guessing game developed using Java. The computer generates a random 4-digit secret code, and the player must crack the code within 10 attempts.

After each valid guess, the program identifies which digits are in their exact correct positions. The player wins by guessing all four digits in the correct order.

## 🎯 Game Rules

1. The computer generates a random 4-digit secret code.
2. All four digits must be unique.
3. The player gets a maximum of 10 attempts.
4. The player must enter a 4-digit number.
5. After each guess, the program displays the digits in their correct positions.
6. Only digits in the exact same positions are considered correct.
7. Invalid inputs do not consume attempts.
8. The player wins by guessing all four digits correctly.
9. If all 10 attempts are used, the player loses.
10. The secret code is revealed when the game ends.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Exception Handling

## 🏗️ Project Structure

```text
CodeBreaker/
│
├── CodeBreaker.java
├── Game.java
└── README.md
```

### Class Details

**1. CodeBreaker**
- Contains the `main()` method.
- Creates the Game object.
- Starts the game.

**2. Game**
- Generates the secret code.
- Validates player input.
- Identifies correctly positioned digits.
- Checks winning and losing conditions.
- Manages the game flow.

## 💡 Concepts Implemented

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and methods |
| Abstraction | Separating game logic from the main class |
| Collections | ArrayList, HashSet |
| Generics | List<Integer>, Set<Character> |
| Exception Handling | NumberFormatException |
| Loops | For loop and while loop |
| Conditional Statements | If-else conditions |
| String Handling | StringBuilder and charAt() |

## 🎮 Sample Output

```text
===== CODE BREAKER =====

Guess the secret 4-digit number.
You have 10 attempts.

Attempt 1/10
Enter your 4-digit guess: 1567

Number 1 is in the correct position.

Attempt 2/10
Enter your 4-digit guess: 5234

Number 2 is in the correct position.
Number 3 is in the correct position.
Number 4 is in the correct position.

Attempt 3/10
Enter your 4-digit guess: 1234

Number 1 is in the correct position.
Number 2 is in the correct position.
Number 3 is in the correct position.
Number 4 is in the correct position.

Congratulations! You cracked the code!

Secret code: 1234
Attempts used: 3
```

## ▶️ How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone <repository-url>
```

**Step 2:** Navigate to the project directory.

```bash
cd CodeBreaker
```

**Step 3:** Compile the Java files.

```bash
javac CodeBreaker.java Game.java
```

**Step 4:** Run the program.

```bash
java CodeBreaker
```

## 🚀 Future Enhancements

- Add difficulty levels.
- Provide hints for guessing.
- Allow users to replay the game.
- Add a graphical user interface (GUI).
- Track player scores and statistics.

## 👨‍💻 Author

**Praveen Kumar K**

Java | Object-Oriented Programming | Problem Solving
