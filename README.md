# Mess Bill Splitter

A Java console program that logs shared hostel or mess expenses, splits each one equally among all members and shows who owes whom.

## Collections used

- `ArrayList` for members and expenses
- `HashMap` for each member's balance

## How to run

```
javac MessBillSplitter.java
java MessBillSplitter
```

## Sample run

```
===== MESS BILL SPLITTER =====
Enter member names, then press Enter on an empty line.
Name: Ronak
Name: Amit
Name: Neha
Name: 

1. Add expense  2. Show expenses  3. Who owes whom  4. Exit
Choice: 1
Who paid? Ronak
Amount: 900
For what? Groceries
Expense added.

1. Add expense  2. Show expenses  3. Who owes whom  4. Exit
Choice: 1
Who paid? Amit
Amount: 300
For what? Gas
Expense added.

1. Add expense  2. Show expenses  3. Who owes whom  4. Exit
Choice: 3
Amit owes Ronak Rs. 100.00
Neha owes Ronak Rs. 400.00

1. Add expense  2. Show expenses  3. Who owes whom  4. Exit
Choice: 4
Goodbye!
```
