package com.example.checker;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.index.qual.NonNegative;
import org.checkerframework.checker.mustcall.qual.InheritableMustCall;

class CombinedDemo {
    @InheritableMustCall("close")
    static class FileProcessor implements AutoCloseable {
        private @Nullable String currentLine;
        private final @NonNull String filename;
        private @NonNegative int linesProcessed;

        public FileProcessor(@NonNull String filename) {
            this.filename = filename;
            this.linesProcessed = 0;
            System.out.println("Opening file: " + filename);
        }

        public void processLine(@NonNull String line) {
            this.currentLine = line;
            this.linesProcessed++;
            System.out.println("Processing line " + linesProcessed + ": " + line);

        }

        public @Nullable String getCurrrentLine() {
            return currentLine;
        }

        public @NonNegative int getLinesProcessed() {
            return linesProcessed;
        }

        @Override
        public void close() {
            System.out.println("Closing file:" + filename);
            System.out.println("Total lines processed: " + linesProcessed);
        }
    }
    
    public static void brokenExample() {
        FileProcessor fp = new FileProcessor("data.txt");
        fp.processLine("Hello");
        String current = fp.getCurrrentLine();
        System.out.println(current.toUpperCase());
    }

    public static void fixedExample() {
        try (FileProcessor fp = new FileProcessor("data.txt")) {
            fp.processLine(("Hello world"));
            fp.processLine("Checker Framework Demo");

            String current = fp.getCurrrentLine();
            if (current != null) {
                System.out.println("Last line:" + current.toUpperCase());
            }

            System.out.println("Lines processed: " + fp.getLinesProcessed());
        }
    }
    
    public static void processLines(@NonNull String[] lines) {
        if (lines.length == 0) {
            System.out.println("no lines to process");
            return;
        }

        try (FileProcessor fp = new FileProcessor("Output.txt")) {
            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];
                if (line != null) {
                    fp.processLine(line);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Combined Demo ===\n");

        System.out.println("Fixxed example:");
        fixedExample();
    }
}