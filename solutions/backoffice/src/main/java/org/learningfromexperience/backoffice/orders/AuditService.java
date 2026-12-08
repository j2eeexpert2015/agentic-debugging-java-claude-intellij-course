package org.learningfromexperience.backoffice.orders;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Records who did what to an order.
 *
 * <p>Fix for the order-confirmation-fails scenario: the audit runs in its own transaction. It joined the caller's
 * transaction before, so its exception marked the whole confirmation rollback-only, even though the caller caught it;
 * the commit then failed with UnexpectedRollbackException.
 */
@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class AuditService {

    private final AuditClient client;

    public AuditService(AuditClient client) {
        this.client = client;
    }

    public void recordConfirmation(String orderId) {
        client.send("ORDER_CONFIRMED", orderId);
    }
}
