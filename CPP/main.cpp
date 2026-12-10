#include <cstdlib>
#include <fstream>
#include <iostream>
#include <sstream>
#include <string>
#include <vector>

struct FileStats {
    std::string fileName;
    std::size_t lines = 0;
    std::size_t words = 0;
    std::size_t characters = 0;
    bool processedSuccessfully = false;
};

std::size_t countWordsInLine(const std::string& line) {
    std::istringstream iss(line);
    std::string token;
    std::size_t count = 0;
    while (iss >> token) {
        ++count;
    }
    return count;
}

FileStats processFile(const std::string& path) {
    FileStats stats;
    stats.fileName = path;

    std::ifstream file(path);
    if (!file.is_open()) {
        std::cerr << "[ERROR] Failed to open file: " << path << '\n';
        return stats;
    }

    std::string line;
    while (std::getline(file, line)) {
        if (!line.empty() && line.back() == '\r') {
            line.pop_back();
        }

        if (line.find("#ERRO#") != std::string::npos) {
            std::cerr << "[ERROR] Marker '#ERRO#' found in file: " << path
                << " (line " << (stats.lines + 1) << "). Aborting file processing.\n";
            return stats;
        }

        ++stats.lines;
        stats.words += countWordsInLine(line);
        stats.characters += line.size();
    }

    if (file.bad()) {
        std::cerr << "[ERROR] Read error while processing file: " << path << '\n';
        return stats;
    }

    stats.processedSuccessfully = true;
    return stats;
}

int main() {
    std::vector<std::string> filePaths;
    std::string inputLine;

    std::cout << "Enter file paths one per line (empty line or EOF to finish):\n";
    while (std::getline(std::cin, inputLine)) {
        if (!inputLine.empty() && inputLine.back() == '\r') {
            inputLine.pop_back();
        }
        if (inputLine.empty()) {
            break;
        }
        filePaths.push_back(inputLine);
    }

    if (filePaths.empty()) {
        std::cerr << "[ERROR] No input files provided.\n";
        return EXIT_FAILURE;
    }

    std::vector<FileStats> results;
    results.reserve(filePaths.size());

    for (const auto& path : filePaths) {
        results.push_back(processFile(path));
    }

    std::size_t successfulCount = 0;
    std::size_t totalLines = 0;
    std::size_t totalWords = 0;
    std::size_t totalChars = 0;

    std::cout << "\n=== INDIVIDUAL FILE REPORT ===\n";
    for (const auto& item : results) {
        if (item.processedSuccessfully) {
            ++successfulCount;
            totalLines += item.lines;
            totalWords += item.words;
            totalChars += item.characters;

            std::cout << "File: " << item.fileName
                << " | Lines: " << item.lines
                << " | Words: " << item.words
                << " | Characters: " << item.characters << '\n';
        }
        else {
            std::cout << "File: " << item.fileName
                << " | Status: SKIPPED / FAILED\n";
        }
    }

    std::cout << "\n=== ACCUMULATED TOTALS ===\n";
    std::cout << "Successfully processed files: " << successfulCount << '\n';
    std::cout << "Total lines: " << totalLines << '\n';
    std::cout << "Total words: " << totalWords << '\n';
    std::cout << "Total characters: " << totalChars << '\n';

    return EXIT_SUCCESS;
}