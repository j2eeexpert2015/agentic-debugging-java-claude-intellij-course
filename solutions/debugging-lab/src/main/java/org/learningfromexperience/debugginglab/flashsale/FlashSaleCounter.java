package org.learningfromexperience.debugginglab.flashsale;

import java.math.BigDecimal;

/**
 * Sells the units of one flash-sale product. Several buyers can check out at the same moment.
 */
public class FlashSaleCounter {

    private final String product;
    private final BigDecimal price;
    private final PaymentGateway payments;
    private int unitsLeft;

    public FlashSaleCounter(String product, BigDecimal price, int units, PaymentGateway payments) {
        this.product = product;
        this.price = price;
        this.unitsLeft = units;
        this.payments = payments;
    }

    /**
     * Fix for the flash sale scenario: the unit is reserved, atomically, before the slow payment. Before, both buyers
     * passed the stock check while the first payment was still running, and both took the last unit.
     */
    public SaleResult buy(String buyer) {
        if (!reserveUnit()) {
            return new SaleResult(buyer, false, "Sold out");
        }
        try {
            String authorisation = payments.authorise(buyer, price);
            return new SaleResult(buyer, true, product + " confirmed, payment " + authorisation);
        } catch (RuntimeException paymentFailed) {
            releaseUnit();
            return new SaleResult(buyer, false, "Payment failed: " + paymentFailed.getMessage());
        }
    }

    private synchronized boolean reserveUnit() {
        if (unitsLeft < 1) {
            return false;
        }
        unitsLeft = unitsLeft - 1;
        return true;
    }

    private synchronized void releaseUnit() {
        unitsLeft = unitsLeft + 1;
    }

    public synchronized int unitsLeft() {
        return unitsLeft;
    }
}
