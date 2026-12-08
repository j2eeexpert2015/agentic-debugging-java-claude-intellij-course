# Free delivery, but 50 rupees charged

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Shipping quote**, quote 2 units at 300.00 with a 20% discount: the goods are worth **600.00**, the
   discount is 120.00, and delivery costs **50.00**.

The shop promises free delivery when the goods are worth 500 rupees or more at list price, before discounts.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/free-shipping-charged-debug.txt`;
`prompts/exercises/free-shipping-charged-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
Our shop promises free delivery when the goods are worth 500 rupees or more at list price, before any discount. A customer ordered 2 items at 300 rupees with a 20% discount, so the goods are worth 600 rupees, but our Back Office quote charges 50 rupees for delivery. Can you debug this with the IntelliJ IDEA debugger and show me why delivery is charged? Don't change any code.
```
