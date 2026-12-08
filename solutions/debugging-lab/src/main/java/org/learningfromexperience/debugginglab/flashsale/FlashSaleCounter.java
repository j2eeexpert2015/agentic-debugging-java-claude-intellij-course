package org.learningfromexperience.debugginglab.flashsale;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Sells the units of one flash-sale product. Several buyers can check out at the same moment.
 */
public class FlashSaleCounter {

    private final String product;
    private final BigDecimal price;
    private final PaymentGateway payments;
    private final AtomicInteger unitsLeft;

    public FlashSaleCounter(String product, BigDecimal price, int units, PaymentGateway payments) {
        this.product = product;
        this.price = price;
        this.unitsLeft = new AtomicInteger(units);
        this.payments = payments;
    }

    /**
     * Fix for the flash sale scenario: the unit is reserved in one atomic step before the slow payment, and given back
     * if the payment fails. Before, both buyers passed the stock check while the first payment was still running;
     * the AtomicInteger made each step safe on its own, but not the check and the decrement together.
     */
    public SaleResult buy(String buyer) {
        int before = unitsLeft.getAndUpdate(units -> units > 0 ? units - 1 : units);
        if (before < 1) {
            return new SaleResult(buyer, false, "Sold out");
        }
        try {
            String authorisation = payments.authorise(buyer, price);
            return new SaleResult(buyer, true, product + " confirmed, payment " + authorisation);
        } catch (RuntimeException paymentFailed) {
            unitsLeft.incrementAndGet();
            return new SaleResult(buyer, false, "Payment failed: " + paymentFailed.getMessage());
        }
    }

    public int unitsLeft() {
        return unitsLeft.get();
    }
}
