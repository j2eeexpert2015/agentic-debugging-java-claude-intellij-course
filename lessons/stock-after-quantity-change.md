# One more unit, three units gone

## What you see in the Back Office

1. Start the **Back Office**, open http://localhost:8082 and click **Reset demo data**.
2. **Show stock of SKU-208**: **10** available. Order **ORD-1002** has 2 of them.
3. Change the quantity of ORD-1002 from 2 to **3**, then show the stock again: **7**.

The order took one more unit, so the stock should be **9**.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/stock-after-quantity-change-debug.txt`;
`prompts/exercises/stock-after-quantity-change-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, order ORD-1002 has 2 Mechanical Keyboards, and 10 more are in stock. When I change the order to 3, the stock drops to 7 instead of 9: one more keyboard went into the order, but three left the stock. Can you debug this with the IntelliJ IDEA debugger and show me why? Don't change any code.
```
