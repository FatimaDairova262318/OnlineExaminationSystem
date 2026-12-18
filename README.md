# Online Examination System

**Assignment 1 — Object-Oriented Programming (Java)**
Subject area **#21: Online Examination System**

## Description
A simple console program that models an online exam.
An **Exam** contains several **Questions**. **Candidates** answer them, the exam checks
the answers, counts the points and decides who passed.

## Classes

| Class | Attributes | Main methods |
|-------|-----------|--------------|
| `Question` | `text`, `correctAnswer`, `points` | `isCorrect(answer)`, `isWorthMoreThan(other)`, `toString()` |
| `Candidate` | `fullName`, `email`, `score` | `addPoints(points)`, `resetScore()`, `hasHigherScoreThan(other)`, `toString()` |
| `Exam` | `title`, `durationMinutes`, `passingPercent`, `questions[]`, `questionCount` | `addQuestion(q)`, `checkAnswers(candidate, answers)`, `getMaxScore()`, `getPercent(candidate)`, `isPassed(candidate)`, `printQuestions()`, `toString()` |
| `Main` | — | `main()` creates objects, prints them and compares them |

Every class has:
- private attributes
- two constructors (the short one calls the full one with `this(...)`)
- getters and setters (setters check the value and reject wrong ones)
- a `toString()` method for printing

## What the program shows
1. Creating questions, exams and candidates
2. Candidates taking the exam and getting a result (PASSED / FAILED)
3. Comparing candidates (who has more points, the best candidate)
4. Comparing questions (which one is worth more points)
5. Comparing exams (duration and max score)
6. Setters with validation (wrong values are rejected)
7. Comparing references with `==`

## How to run
Open the project in IntelliJ IDEA and run `src/Main.java`, or from the terminal:
```bash
cd src
javac *.java
java Main
```

## Sample output
```
========== 1. CREATING QUESTIONS ==========
Question{text='Which keyword creates a new object?', points=2}
Question{text='What is the default value of an int field?', points=1}
Question{text='Which method is the entry point of a Java program?', points=2}
Question{text='Which access modifier makes a field visible only inside its class?', points=3}
Question{text='What does JVM stand for?', points=2}

========== 2. CREATING EXAMS ==========
Trying to add a 3rd question to the mini test (it has only 2 places):
Error: cannot add more questions, the exam is full.
Exam{title='Java Basics Exam', duration=90 min, passing=60%, questions=5, maxScore=10}
Exam{title='OOP Mini Test', duration=60 min, passing=50%, questions=2, maxScore=5}
Questions of 'Java Basics Exam':
  1. Which keyword creates a new object? (2 pts)
  2. What is the default value of an int field? (1 pts)
  3. Which method is the entry point of a Java program? (2 pts)
  4. Which access modifier makes a field visible only inside its class? (3 pts)
  5. What does JVM stand for? (2 pts)

========== 3. CREATING CANDIDATES ==========
Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=0}
Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=0}
Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=0}

========== 4. TAKING THE EXAM ==========
Aigerim Sadykova: 10/10 points (100.0%) -> PASSED
Timur Bekov: 6/10 points (60.0%) -> PASSED
Dana Nurlanova: 4/10 points (40.0%) -> FAILED

========== 5. COMPARING CANDIDATES ==========
Aigerim Sadykova has a higher score than Timur Bekov
Best candidate: Aigerim Sadykova with 10 points
Passed: 2 of 3 candidates

========== 6. COMPARING QUESTIONS ==========
Question 4 (3 pts) is worth more than question 1 (2 pts)
The most valuable question: Question{text='Which access modifier makes a field visible only inside its class?', points=3}

========== 7. COMPARING EXAMS ==========
Java Basics Exam is longer than OOP Mini Test
Java Basics Exam max score: 10, OOP Mini Test max score: 5

========== 8. USING SETTERS ==========
Error: duration must be greater than 0. Value -10 was rejected.
Error: points must be greater than 0. Value 0 was rejected.
Error: e-mail 'dana.gmail.com' is not valid (it must contain @).
Exam{title='Java Basics Exam', duration=100 min, passing=60%, questions=5, maxScore=10}
Question{text='What is the default value of an int field?', points=1}
Candidate{name='Dana Nurlanova', email='dana.n@gmail.com', score=4}

========== 9. COMPARING REFERENCES (==) ==========
c1 == sameAsC1: true  (same object in memory)
c1 == copyOfC1: false (different objects, even with the same data)
Same name? true
```
