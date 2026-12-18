# Java Coding Interview Prep

My solutions to commonly asked Java coding interview questions, collected from multiple online sources and organized by topic. Each question has a solution (often with more than one approach) and JUnit tests.

## Tech Stack

- Java 27
- Maven
- JUnit 6

## Project Structure

```text
java-coding-interview/
├── pom.xml
├── README.md
├── trackers/                  # Checklist of questions for each source
└── src/
    ├── main/java/com/yourname/coding/
    │   ├── strings/
    │   ├── arrays/
    │   ├── numbers/
    │   ├── collections/
    │   ├── streams/
    │   └── concurrency/
    └── test/java/com/yourname/coding/
```

Questions are grouped by **topic**, not by source. The same question often appears in several lists, so each one is solved once and the sources are noted in its Javadoc.

## How Each Solution Is Written

- One class per question, named after the problem (for example `ReverseString`).
- The question, an example and the sources are in the class Javadoc.
- Each approach is a separate `static` method, with its time and space complexity noted.
- Every solution has a matching JUnit test covering normal and edge cases.

```java
/**
 * Question: Reverse a string without using reverse() or an array.
 * Example:  "hello" -> "olleh"
 */
public final class ReverseString {
    public static String iterative(String input) {  }
    public static String recursive(String input) {  }
}
```

## Running the Project

**Prerequisites:** JDK 27 and Maven 3.9+

```bash
git clone https://github.com/<your-username>/java-coding-interview.git
cd java-coding-interview

# Run all tests
mvn test

# Run the tests for one class
mvn test -Dtest=ReverseStringTest
```

## Progress

Each source has its own checklist in [`trackers/`](trackers/).

| Source | Solved | Total |
|--------|--------|-------|
| _Source 1_ | 0 | 0 |
| _Source 2_ | 0 | 0 |

## Topics Covered

- [ ] Strings
- [ ] Arrays
- [ ] Numbers and math
- [ ] Collections
- [ ] Streams and Java 8+ features
- [ ] Concurrency

## Contributing

This is a personal study repo, but suggestions for better approaches or missed edge cases are welcome. Please open an issue.