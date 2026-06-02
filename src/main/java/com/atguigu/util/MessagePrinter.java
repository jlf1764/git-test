package com.atguigu.util;

import java.util.Arrays;
import java.util.List;

/**
 * Shared utility for printing messages to standard output.
 */
public final class MessagePrinter {

    private MessagePrinter() {
        // utility class
    }

    /**
     * Prints each message on its own line.
     */
    public static void printAll(String... messages) {
        printAll(Arrays.asList(messages));
    }

    /**
     * Prints each message on its own line.
     */
    public static void printAll(List<String> messages) {
        for (String message : messages) {
            System.out.println(message);
        }
    }

    /**
     * Prints each item prefixed with the given prefix.
     * E.g. printWithPrefix("hello", "git", "git2") prints "hello git" and "hello git2".
     */
    public static void printWithPrefix(String prefix, String... items) {
        for (String item : items) {
            System.out.println(prefix + " " + item);
        }
    }

    /**
     * Prints each item suffixed with a common tag.
     * E.g. printWithSuffix("test!", "master", "hot-fix") prints "master test!" and "hot-fix test!".
     */
    public static void printWithSuffix(String suffix, String... items) {
        for (String item : items) {
            System.out.println(item + " " + suffix);
        }
    }
}
