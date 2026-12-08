package org.learningfromexperience.backoffice.supplierstock;

import org.springframework.stereotype.Service;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import java.util.Properties;

/**
 * Checks whether the supplier can deliver a quantity before the buying team places a purchase order.
 */
@Service
public class SupplierStockService {

    private final SupplierClient client;
    private final SupplierProperties supplier;

    public SupplierStockService(SupplierClient client, SupplierProperties supplier) {
        this.client = client;
        this.supplier = supplier;
    }

    public SupplierAvailability check(String productId, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        Properties report = client.stockReport(productId);
        String reported = report.getProperty("available");
        int available = parseQuantity(reported);
        return new SupplierAvailability(supplier.name(), productId, reported, available, quantity,
                available >= quantity);
    }

    private int parseQuantity(String text) {
        try {
            // Fix for the supplier-stock scenario: the supplier's stock API writes numbers in English format (1,200),
            // whatever country the supplier is in. Parsed with the German format, "1,200" was read as 1.
            return NumberFormat.getIntegerInstance(Locale.US).parse(text.trim()).intValue();
        } catch (ParseException e) {
            throw new IllegalStateException("Unreadable quantity from the supplier: " + text, e);
        }
    }

    public record SupplierAvailability(String supplier, String productId, String reported, int available,
                                       int requested, boolean canDeliver) {
    }
}
