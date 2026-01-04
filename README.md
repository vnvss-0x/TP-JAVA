# Java Programming Lab Report: Arrays and Strings

This repository contains solutions for a Java programming lab focused on manipulating arrays, handling character strings, and implementing basic algorithms.

---

## 1. Student Grade Management (`Ex1.java`)

### Problem Description
The goal is to create a program that manages a collection of student grades. The program must allow the user to input a specific number of grades and then provide statistical analysis including sorting, averages, and searching.

### Solution
The program is structured into modular methods within the `Ex1` class:
* **Input**: The `getGrades()` method uses a `Scanner` to read the number of students and their respective grades into a `float` array.
* **Sorting**: The `displaySortedGrades()` method clones the original array and uses `Arrays.sort()` to display grades in ascending order.
* **Statistics**: `displayAverageGrade()` calculates the sum of all elements to find the mean, while `displayMaxMinGrade()` identifies the highest and lowest values through a linear search.
* **Frequency**: The `countGrade()` method allows the user to search for a specific grade and counts how many students achieved it.

### Execution & Screenshots
![Grades Management Demo](screenshots/ex1-grades-output.png)

---

## 2. French Verb Conjugator (`Ex2.java`)

### Problem Description
This program automates the conjugation of regular first-group French verbs (verbs ending in "-er") in the present indicative tense.

### Solution
* **Validation**: The program checks if the input string ends with "er" using the `.endsWith()` method.
* **Radical Extraction**: It isolates the verb's radical by removing the last two characters using `.substring(0, verb.length() - 2)`.
* **Conjugation**: It prints the six subject pronouns (je, tu, il/elle, nous, vous, ils/elles) concatenated with the appropriate suffixes: -e, -es, -e, -ons, -ez, -ent.

### Execution & Screenshots
![Verb Conjugation Demo](screenshots/ex2-verb-conjugation.png)

---

## 3. Interactive String Menu (`Ex3.java`)

### Problem Description
The objective is to build an interactive menu-driven application that performs various operations on a user-provided string.

### Solution
The program utilizes a `do-while` loop combined with a `switch` statement to handle the user's menu choices:
* **Option 1**: Allows the user to input a new string via `scanner.nextLine()`.
* **Option 2**: Displays the current string or a warning if no string has been entered.
* **Option 3**: Reverses the string using the `StringBuilder().reverse()` method.
* **Option 4**: Counts the number of words by trimming the string and splitting it based on whitespace regex (`\\s+`).

### Execution & Screenshots
![String Menu Demo](screenshots/ex3-menu-demo1.png)
![String Menu Demo](screenshots/ex3-menu-demo2.png)

---

## 4. Letter Occurrence Counter (`Ex4.java`)

### Problem Description
The program identifies and counts the frequency of each letter of the alphabet (A-Z) within a line of text provided by the user, ignoring case sensitivity.

### Solution
* **Storage**: An integer array `nb_occurrences` of size 26 is used to store the count for each letter.
* **Processing**: The input string is converted to uppercase. The program iterates through the string, and for every character between 'A' and 'Z', it increments the value at index `c - 'A'`.
* **Output**: The program loops through the frequency array and prints only the letters that appeared at least once.

### Execution & Screenshots
![Letter Frequency Demo](screenshots/ex4-letter-frequency.png)

---
