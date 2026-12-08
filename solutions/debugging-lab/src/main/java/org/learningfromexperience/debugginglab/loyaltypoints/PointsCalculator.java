package org.learningfromexperience.debugginglab.loyaltypoints;

import java.math.BigDecimal;
import java.util.List;

/**
 * Monthly loyalty points: one point per full 100 rupees spent in the month.
 */
public class PointsCalculator {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    public PointsStatement statementFor(Account account, List<Purchase> purchases) {
        int count = 0;
        BigDecimal spent = BigDecimal.ZERO;
        for (Purchase purchase : purchases) {
            // Fix for the loyalty points batch scenario: customer ids are Long objects, so compare them with
            // equals(). == compares references and only works while Long.valueOf returns cached objects (-128 to 127).
            if (purchase.customerId().equals(account.customerId())) {
                count++;
                spent = spent.add(purchase.amount());
            }
        }
        int points = spent.divideToIntegralValue(HUNDRED).intValue();
        return new PointsStatement(account, count, spent, points);
    }
}
