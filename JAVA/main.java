import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class TextAnalyzer {

    private static class FileStats {
        final String fileName;
        long lines = 0;
        long words = 0;
        long characters = 0;
        boolean processedSuccessfully = false;

        FileStats(String fileName) {
            this.fileName = fileName;
        }
    }

    private static long countWordsInLine(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }

    private static FileStats processFile(String rawPath) {
        FileStats stats = new FileStats(rawPath);

        Path path;
        try {
            path = Paths.get(rawPath);
        } catch (InvalidPathException e) {
            System.err.println("[ERROR] Invalid file path: " + rawPath + " (" + e.getMessage() + ")");
            return stats;
        }

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("#ERRO#")) {
                    System.err.println("[ERROR] Marker '#ERRO#' found in file: " + rawPath
                            + " (line " + (stats.lines + 1) + "). Aborting file processing.");
                    return stats;
                }

                stats.lines++;
                stats.words += countWordsInLine(line);
                stats.characters += line.length();
            }

            stats.processedSuccessfully = true;
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to open or read file: " + rawPath
                    + " (" + e.getMessage() + ")");
        }

        return stats;
    }

    public static void main(String[] args) {
        List<String> filePaths = new ArrayList<>();

        System.out.println("Enter file paths one per line (empty line or EOF to finish):");

        try (BufferedReader stdinReader = new BufferedReader(
                new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String inputLine;
            while ((inputLine = stdinReader.readLine()) != null) {
                if (inputLine.isEmpty()) {
                    break;
                }
                filePaths.add(inputLine);
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to read file paths from standard input: " + e.getMessage());
            return;
        }

        if (filePaths.isEmpty()) {
            System.err.println("[ERROR] No input files provided.");
            return;
        }

        List<FileStats> results = new ArrayList<>(filePaths.size());
        for (String path : filePaths) {
            results.add(processFile(path));
        }

        long successfulCount = 0;
        long totalLines = 0;
        long totalWords = 0;
        long totalChars = 0;

        System.out.println("\n=== INDIVIDUAL FILE REPORT ===");
        for (FileStats item : results) {
            if (item.processedSuccessfully) {
                successfulCount++;
                totalLines += item.lines;
                totalWords += item.words;
                totalChars += item.characters;

                System.out.println("File: " + item.fileName
                        + " | Lines: " + item.lines
                        + " | Words: " + item.words
                        + " | Characters: " + item.characters);
            } else {
                System.out.println("File: " + item.fileName
                        + " | Status: SKIPPED / FAILED");
            }
        }

        System.out.println("\n=== ACCUMULATED TOTALS ===");
        System.out.println("Successfully processed files: " + successfulCount);
        System.out.println("Total lines: " + totalLines);
        System.out.println("Total words: " + totalWords);
        System.out.println("Total characters: " + totalChars);
    }
}