package dev.dafc.basic_app.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class CsvGenerator {

    private static final String CSV_FILE = "users.csv";
    private static final int RECORD_COUNT = 1000;

    @PostConstruct
    public void generateCsvIfMissing() throws IOException {
        if (Files.exists(Path.of(CSV_FILE))) {
            return;
        }
        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.write("id,name,email\n");
            for (int i = 1; i <= RECORD_COUNT; i++) {
                writer.write(String.format("%d,User%d,user%d@example.com%n", i, i, i));
            }
        }
        System.out.println("Generated " + CSV_FILE + " with " + RECORD_COUNT + " records.");
    }
}
