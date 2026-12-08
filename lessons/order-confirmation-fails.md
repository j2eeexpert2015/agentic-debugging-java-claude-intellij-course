# Confirming an order fails, and nothing is saved

## What you see in the Back Office

1. Start the **Back Office**, open http://localhost:8082 and click **Reset demo data**.
2. In **Order: confirm**, confirm **ORD-1003**: HTTP **500**.
3. **Show order**: `"confirmed": false`.

The audit service is down on this machine, and the code catches that error on purpose: an order should still be
confirmed without its audit entry. The log even says "Order ORD-1003 confirmed without an audit entry".

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/order-confirmation-fails-debug.txt`;
`prompts/exercises/order-confirmation-fails-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, confirming order ORD-1003 fails with HTTP 500 and the order stays unconfirmed. The audit service is down, but our code catches that error and logs that the order was confirmed without an audit entry, and that log line is there. Can you debug this with the IntelliJ IDEA debugger and show me why the confirmation still fails? Don't change any code or configuration.
```
