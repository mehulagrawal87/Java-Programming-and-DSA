package com.portfolio.core;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Service encapsulating Java NIO.2 and buffered I/O file operations
 * with proper try-with-resources resource management.
 */
public class FileHandlingService {

    /**
     * Immutable summary of basic text file metrics.
     */
    public record FileStats(long lineCount, long wordCount, long characterCount, long byteSize) {
    }

    /**
     * Writes text to the target file, creating parent directories if absent
     * and overwriting any existing file content.
     *
     * @param filePath path to write
     * @param content  text content
     * @throws IOException if writing fails
     */
    public void writeText(Path filePath, String content) throws IOException {
        validatePath(filePath);
        Path parent = filePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {
            writer.write(content == null ? "" : content);
        }
    }

    /**
     * Appends a single line to the target file, creating the file and parent
     * directories if they do not exist yet.
     *
     * @param filePath path to append to
     * @param line     line text (without trailing newline)
     * @throws IOException if appending fails
     */
    public void appendLine(Path filePath, String line) throws IOException {
        validatePath(filePath);
        Path parent = filePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND,
                StandardOpenOption.WRITE)) {
            writer.write(line == null ? "" : line);
            writer.newLine();
        }
    }

    /**
     * Reads all lines from an existing UTF-8 text file.
     *
     * @param filePath path to read
     * @return list of lines in order
     * @throws IOException if the file does not exist or cannot be read
     */
    public List<String> readAllLines(Path filePath) throws IOException {
        validatePath(filePath);
        if (!Files.exists(filePath)) {
            throw new IOException("File does not exist: " + filePath);
        }
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String current;
            while ((current = reader.readLine()) != null) {
                lines.add(current);
            }
        }
        return lines;
    }

    /**
     * Computes line, word, character, and byte statistics for a text file.
     *
     * @param filePath path to analyze
     * @return computed {@link FileStats}
     * @throws IOException if the file cannot be read
     */
    public FileStats getFileStats(Path filePath) throws IOException {
        List<String> lines = readAllLines(filePath);
        long words = 0;
        long chars = 0;
        for (String line : lines) {
            chars += line.length();
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                words += trimmed.split("\\s+").length;
            }
        }
        long bytes = Files.size(filePath);
        return new FileStats(lines.size(), words, chars, bytes);
    }

    /**
     * Deletes a file if it exists.
     *
     * @param filePath file to remove
     * @return {@code true} if the file existed and was deleted
     * @throws IOException if deletion fails
     */
    public boolean deleteIfExists(Path filePath) throws IOException {
        validatePath(filePath);
        return Files.deleteIfExists(filePath);
    }

    private void validatePath(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("File path must not be null.");
        }
    }
}
