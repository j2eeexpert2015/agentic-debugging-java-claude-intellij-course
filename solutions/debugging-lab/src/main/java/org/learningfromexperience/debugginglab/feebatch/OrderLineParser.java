package org.learningfromexperience.debugginglab.feebatch;

import java.math.BigDecimal;

/**
 * Turns a line of the daily order export (orderId,customer,amount) into an order.
 */
public class OrderLineParser {

    /**
     * Fix for the handling fee batch scenario: every order gets its own Amount. Before, the parser kept one Amount
     * and gave the same object to every order, so each order showed the last amount plus every order's fee.
     */
    public Order parse(String line) {
        String[] fields = line.split(",", -1);
        Amount amount = new Amount();
        amount.set(new BigDecimal(fields[2].trim()));
        return new Order(fields[0].trim(), fields[1].trim(), amount);
    }
}
