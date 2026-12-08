# The supplier has 1,200, the Back Office reads 1

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Supplier stock**, check `P-WATCH` for quantity **5**: `canDeliver` is **false**, with `available` **1**.
3. The supplier's own report says `"reported": "1,200"`.

The buying team can't order 5 watches from a supplier who has 1,200.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/supplier-stock-debug.txt`;
`prompts/exercises/supplier-stock-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
Our Back Office says our supplier can't deliver 5 Smart Watches, because only 1 is available. But the supplier's stock report says 1,200. Can you debug this with the IntelliJ IDEA debugger and show me why the Back Office reads 1 instead of 1,200? Don't change any code or data.
```
