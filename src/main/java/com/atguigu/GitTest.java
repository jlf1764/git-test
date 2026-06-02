package com.atguigu;

import java.io.PrintStream;

public class GitTest {

    private static final int EXIT_SUCCESS = 0;
    private static final int EXIT_OUTPUT_ERROR = 1;
    private static final int EXIT_UNEXPECTED_ERROR = 2;

    public static void main(String[] args) {
        try {
            run(System.out);
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            System.exit(EXIT_UNEXPECTED_ERROR);
        }

        System.out.flush();
        if (System.out.checkError()) {
            System.err.println("Error: failed to write to standard output");
            System.exit(EXIT_OUTPUT_ERROR);
        }

        System.exit(EXIT_SUCCESS);
    }

    static void run(PrintStream out) {
        out.println("hello git");
        out.println("hello git2");
        out.println("hello git3");
        out.println("hello git4");
        out.println("master test!");
        out.println("hot-fix test!");
        out.println("push test!");
        out.println("pull test!");
    }
}
