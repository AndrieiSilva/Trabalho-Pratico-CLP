# RAII in C++ vs. Deterministic Resource Management in Java

Practical assignment for Programming Language Concepts (Conceitos de Linguagens de Programacao), comparing RAII (std::ifstream) in C++ and try-with-resources (AutoCloseable / BufferedReader) in Java on sequential text file processing.

## Repository Structure

.
├── cpp/
│   └── main.cpp
├── java/
│   └── TextAnalyzer.java
├── tests/
│   ├── valid1.txt
│   ├── valid2.txt
│   ├── with_error.txt
│   └── empty.txt
├── relatorio/
│   └── relatorio.pdf
└── README.md

## Counting Criteria

To ensure identical results between C++ and Java:

- Lines: number of lines read, excluding line terminators (\n and \r\n).
- Words: whitespace-separated tokens per line (including the line containing #ERRO# before aborting that file).
- Characters: sum of characters across processed lines, excluding \r and \n.

## Prerequisites

- C++: g++ supporting C++17 (g++ --version)
- Java: JDK 11 or later (javac -version and java -version)

## Compilation

### C++
g++ -std=c++17 -Wall -Wextra -pedantic cpp/main.cpp -o cpp/text_analyzer

### Java
javac -encoding UTF-8 java/TextAnalyzer.java

## Execution

Both programs read file paths from standard input (stdin), one path per line, stopping on an empty line or EOF (Ctrl+D on Linux/macOS, Ctrl+Z on Windows).

### Run C++
./cpp/text_analyzer

### Run Java
java -Dfile.encoding=UTF-8 -cp java TextAnalyzer

## Test Cases (T1-T6)

You can feed paths interactively or redirect a list file (e.g., ./cpp/text_analyzer < test_input.txt):

- T1 (Single valid file): pass tests/valid1.txt followed by a blank line.
- T2 (Multiple valid files): pass tests/valid1.txt and tests/valid2.txt on separate lines.
- T3 (Non-existent file): pass tests/does_not_exist.txt and verify the error message and SKIPPED / FAILED status.
- T4 (File containing #ERRO#): pass tests/with_error.txt and verify processing stops at #ERRO#.
- T5 (Error in an intermediate file): pass tests/valid1.txt, tests/does_not_exist.txt (or tests/with_error.txt), and tests/valid2.txt, checking that valid files are processed and accumulated totals reflect only successful files.
- T6 (Empty file): pass tests/empty.txt and verify Lines: 0 | Words: 0 | Characters: 0.
