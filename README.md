# Java Expense Splitter

A simple console-based Java project for splitting shared expenses among a group.

## Features
- Add participants
- Record an expense and who paid
- Split each expense equally among all participants
- Calculate net balances
- Display who should pay whom to settle the group

## Requirements
- Java 17 or later

## Run
From the project directory:

```bash
javac src/Main.java
java -cp src Main
```

## How it works
Each expense is divided equally among the participants. The amount paid by each person is compared with their fair share across all expenses. Positive balances mean a person should receive money; negative balances mean they owe money.

## Project status
Starter project. Extend it with input validation, unequal splits, file/database storage, or a graphical interface.
\nUse distinct participant names for this starter version.\n