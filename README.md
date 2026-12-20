# Recursive Digit Sum

Reads a number and adds up its digits with a recursive method: the sum of the digits of `n` is its last digit plus the sum of the digits of `n / 10`.

```text
Please enter a number
1234
sum of digit : 10
```

## Run

Needs JDK 8 or later. It is an IntelliJ IDEA project, or from a terminal:

```bash
javac -d out src/RecursiveSumofDigits.java
java -cp out RecursiveSumofDigits
```

## Known issues

- Negative numbers give a negative sum, because Java's `%` keeps the sign.

---

One of my first Java exercises, kept as a record of where I started. My current projects are on my [GitHub profile](https://github.com/SuleymanKilincc).
