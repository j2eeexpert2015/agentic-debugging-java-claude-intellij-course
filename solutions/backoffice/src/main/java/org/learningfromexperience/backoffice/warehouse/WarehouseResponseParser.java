package org.learningfromexperience.backoffice.warehouse;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Properties;

/** Reads the warehouse system's stock answer: productCode, available and updatedAt. */
@Component
public class WarehouseResponseParser {

    public WarehouseStock parse(String body) {
        Properties fields = new Properties();
        try {
            fields.load(new StringReader(body));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return new WarehouseStock(
                fields.getProperty("productCode"),
                Integer.parseInt(fields.getProperty("available").trim()),
                updatedAt(fields.getProperty("updatedAt").trim()));
    }

    /**
     * Fix for the warehouse-out-of-stock scenario: the warehouse writes some times without the "T" and the "Z"
     * ("2026-12-07 04:10:00", in UTC). Instant.parse refused them, and WarehouseClient turned that error into 0 units.
     */
    private static Instant updatedAt(String text) {
        try {
            return Instant.parse(text);
        } catch (DateTimeParseException e) {
            return LocalDateTime.parse(text, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).toInstant(ZoneOffset.UTC);
        }
    }
}
