package org.example;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public abstract class DayTemplate {
    private static final String BASE_PATH = "";

    protected final int day;
    protected final String inputPath;

    protected DayTemplate(int day) {
        this.day = day;
        this.inputPath = BASE_PATH + "Day" + day + "-input.txt";
    }

    public abstract void part1();

    public abstract void part2();

    protected BufferedReader getInputReader() {
        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream(inputPath);

        if (inputStream == null) {
            throw new RuntimeException("Input file not found: " + inputPath);
        }

        return new BufferedReader(new InputStreamReader(inputStream));
    }
}
