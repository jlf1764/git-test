package com.atguigu;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GitTestTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream capturedOut;

    @BeforeEach
    void setUp() {
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void canInstantiate() {
        assertDoesNotThrow(GitTest::new);
    }

    @Test
    void mainRunsWithoutException() {
        assertDoesNotThrow(() -> GitTest.main(new String[]{}));
    }

    @Test
    void mainRunsWithNullArgs() {
        assertDoesNotThrow(() -> GitTest.main(null));
    }

    @Test
    void mainPrintsExpectedLineCount() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString();
        String[] lines = output.trim().split(System.lineSeparator());
        assertEquals(8, lines.length, "main should print exactly 8 lines");
    }

    @Test
    void mainPrintsHelloGitMessages() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString();
        assertTrue(output.contains("hello git"), "output should contain 'hello git'");
        assertTrue(output.contains("hello git2"), "output should contain 'hello git2'");
        assertTrue(output.contains("hello git3"), "output should contain 'hello git3'");
        assertTrue(output.contains("hello git4"), "output should contain 'hello git4'");
    }

    @Test
    void mainPrintsBranchTestMessages() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString();
        assertTrue(output.contains("master test!"), "output should contain 'master test!'");
        assertTrue(output.contains("hot-fix test!"), "output should contain 'hot-fix test!'");
    }

    @Test
    void mainPrintsSyncTestMessages() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString();
        assertTrue(output.contains("push test!"), "output should contain 'push test!'");
        assertTrue(output.contains("pull test!"), "output should contain 'pull test!'");
    }

    @Test
    void mainOutputOrder() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString();
        int helloIdx = output.indexOf("hello git\n");
        int hello2Idx = output.indexOf("hello git2");
        int masterIdx = output.indexOf("master test!");
        int pullIdx = output.indexOf("pull test!");
        assertTrue(helloIdx < hello2Idx, "'hello git' should appear before 'hello git2'");
        assertTrue(hello2Idx < masterIdx, "'hello git2' should appear before 'master test!'");
        assertTrue(masterIdx < pullIdx, "'master test!' should appear before 'pull test!'");
    }

    @Test
    void mainProducesNonEmptyOutput() {
        GitTest.main(new String[]{});
        String output = capturedOut.toString().trim();
        assertTrue(output.length() > 0, "main should produce non-empty output");
    }

    @Test
    void mainWithEmptyArgs() {
        assertDoesNotThrow(() -> GitTest.main(new String[]{}));
        String output = capturedOut.toString();
        assertTrue(output.contains("hello git"), "should work with empty args array");
    }

    @Test
    void mainWithExtraArgs() {
        assertDoesNotThrow(() -> GitTest.main(new String[]{"arg1", "arg2"}));
        String output = capturedOut.toString();
        assertTrue(output.contains("hello git"), "extra args should not affect output");
    }
}
