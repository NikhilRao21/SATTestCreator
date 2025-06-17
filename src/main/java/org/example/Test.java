package org.example;

public enum Test {
    MATH, READING_AND_WRITING;

    public static Test parse(String str) {
        return Test.valueOf(str.toUpperCase().replace(" ", "_").replace(",", ""));
    }
}
