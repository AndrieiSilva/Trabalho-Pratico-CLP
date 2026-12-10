RAII in C++ vs. Deterministic Resource Management in Java



Practical assignment for Programming Language Concepts (Conceitos de Linguagens de Programacao), comparing RAII (std::ifstream) in C++ and try-with-resources (AutoCloseable / BufferedReader) in Java on sequential text file processing.



================================================================================

1. REPOSITORY STRUCTURE

================================================================================



The repository is organized into four main directories and a root README file:



- cpp/main.cpp: C++17 source code implementing sequential file reading using RAII.

- java/TextAnalyzer.java: Java source code implementing sequential file reading using try-with-resources.

- tests/: Directory containing sample text files for test cases T1 through T6:

  * tests/valid1.txt (valid text file 1)

  * tests/valid2.txt (valid text file 2)

  * tests/with_error.txt (text file containing the #ERRO# marker)

  * tests/empty.txt (empty text file)

- relatorio/relatorio.pdf: Complete technical report in PDF format.

- README.md (or README.txt): Compilation, execution, and testing instructions.



================================================================================

2. COUNTING CRITERIA

================================================================================



To ensure identical results between the C++ and Java implementations:



- Lines: Number of lines read, excluding line terminators (\n and \r\n).

- Words: Whitespace-separated tokens per line (counting tokens on lines processed before any #ERRO# marker).

- Characters: Sum of characters across all successfully read lines, excluding \r and \n.



================================================================================

3. PREREQUISITES

================================================================================



- C++: g++ compiler supporting C++17 (check with: g++ --version)

- Java: JDK 11 or later (check with: javac -version and java -version)



================================================================================

4. COMPILATION

================================================================================



To compile the C++ implementation:

g++ -std=c++17 -Wall -Wextra -pedantic cpp/main.cpp -o cpp/text_analyzer



To compile the Java implementation:

javac -encoding UTF-8 java/TextAnalyzer.java



================================================================================

5. EXECUTION

================================================================================



Both programs read file paths from standard input (stdin), one path per line, stopping when an empty line or EOF is entered (Ctrl+D on Linux/macOS, Ctrl+Z on Windows).



To run the C++ implementation:

./cpp/text_analyzer



To run the Java implementation:

java -Dfile.encoding=UTF-8 -cp java TextAnalyzer



================================================================================

6. TEST CASES (T1 - T6)

================================================================================



You can enter paths interactively or redirect an input list file (for example: ./cpp/text_analyzer < test_input.txt):



- T1 (Single valid file): Enter tests/valid1.txt followed by an empty line. Expected: accurate line, word, and character counts.

- T2 (Multiple valid files): Enter tests/valid1.txt and tests/valid2.txt on separate lines. Expected: individual counts and accurate accumulated totals.

- T3 (Non-existent file): Enter tests/does_not_exist.txt. Expected: error message reported and status marked as SKIPPED / FAILED.

- T4 (File containing #ERRO#): Enter tests/with_error.txt. Expected: processing of that file aborts immediately when #ERRO# is encountered.

- T5 (Error in an intermediate file): Enter tests/valid1.txt, tests/does_not_exist.txt (or tests/with_error.txt), and tests/valid2.txt. Expected: valid files are processed normally, failed file is skipped, and totals include only successful files.

- T6 (Empty file): Enter tests/empty.txt. Expected: Lines: 0, Words: 0, Characters: 0.
