package com.atguigu;

import com.atguigu.util.MessagePrinter;

public class GitTest {

    public static void main(String[] args) {
        MessagePrinter.printWithPrefix("hello", "git", "git2", "git3", "git4");
        MessagePrinter.printWithSuffix("test!", "master", "hot-fix", "push", "pull");
    }

}
