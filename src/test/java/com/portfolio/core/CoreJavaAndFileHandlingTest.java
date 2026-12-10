package com.portfolio.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoreJavaAndFileHandlingTest {

    @Test
    void coreJavaDemosWorkAndValidateErrors() throws InvalidToolkitInputException {
        CoreJavaDemos demos = new CoreJavaDemos();

        CoreJavaDemos.GradeEvaluation eval = demos.evaluateGrade(92);
        assertEquals("A", eval.letterGrade());
        assertEquals(4.0, eval.gpaPoints());
        assertThrows(InvalidToolkitInputException.class, () -> demos.evaluateGrade(105));

        assertArrayEquals(new int[]{1, 2, 4, 5}, demos.filterMultiplesOut(6, 3));
        assertEquals(20.0, demos.calculateArea(4.0, 5.0));
        assertEquals(10.0, demos.calculateArea(4.0, 5.0, true));
        assertEquals(20.0, demos.calculateVarargsAverage(10.0, 20.0, 30.0));

        int[][] transposed = demos.transposeMatrix(new int[][]{{1, 2, 3}, {4, 5, 6}});
        assertArrayEquals(new int[]{1, 4}, transposed[0]);
        assertArrayEquals(new int[]{3, 6}, transposed[2]);

        assertEquals(5, demos.safeDivide(20, 4));
        assertThrows(InvalidToolkitInputException.class, () -> demos.safeDivide(10, 0));
    }

    @Test
    void fileHandlingServiceWritesAppendsReadsAndDeletes(@TempDir Path tempDir) throws IOException {
        FileHandlingService service = new FileHandlingService();
        Path file = tempDir.resolve("nested/notes.txt");

        service.writeText(file, "Hello Java\n");
        service.appendLine(file, "Second line");

        List<String> lines = service.readAllLines(file);
        assertEquals(List.of("Hello Java", "Second line"), lines);

        FileHandlingService.FileStats stats = service.getFileStats(file);
        assertEquals(2, stats.lineCount());
        assertEquals(4, stats.wordCount());

        assertTrue(service.deleteIfExists(file));
        assertThrows(IOException.class, () -> service.readAllLines(file));
    }
}
