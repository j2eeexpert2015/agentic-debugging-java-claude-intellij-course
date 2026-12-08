# Every order shows the same amount

## What you see

1. Run the **Handling fee batch** run configuration (module `debugging-lab`).
2. It reads the 40 orders of the day, adds the handling fee of 49 rupees to each, and prints the first orders:
   every one shows **INR 3,559.00**.

The order file (`debugging-lab/src/main/resources/feebatch/orders.csv`) has different amounts: the first order is
1,299 rupees, so it should be invoiced at **1,348.00**.

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/exercises/handling-fee-batch-debug.txt`; `prompts/exercises/handling-fee-batch-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
Our handling fee batch should add 49 rupees to each order of the day, but every order comes out at 3,559 rupees. The first order in the file is 1,299 rupees, so it should be 1,348. Can you debug it with the IntelliJ IDEA debugger and show me why every order ends up with the same amount? Don't change any code or data.
```
