# One wrong discount among 1,000 customers (conditional breakpoints)

## What you see

1. Run the **Discount batch** run configuration (module `debugging-lab`).
2. It processes 1,000 customers and prints the finance team's spot checks:
   - CUST-0001, Silver, 3 years: **10%** (correct)
   - CUST-0427, Gold, 7 years: **2%**
   - CUST-0900, Gold, 9 years: **17%** (correct)

Gold customers get 15%, plus 2% after 5 years with the shop, so CUST-0427 should get **17%** like CUST-0900.
The customer file looks the same for both customers.

## Prompt for Claude Code

```
The year-end discount batch in the debugging-lab module (DiscountBatchApplication, run configuration
"Discount batch") calculates the loyalty discount for 1,000 customers. Gold customers get 15%, plus 2% after
5 or more years. Customer CUST-0427 is a Gold customer with 7 years, but gets 2% instead of 17%. Customer
CUST-0900, also Gold, gets the correct 17%.

Debug it with the IntelliJ IDEA debugger and find out why CUST-0427 gets the wrong discount. The batch
processes 1,000 customers, so only stop where it matters. Don't modify the code or the data.
```

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project; the prompt only
names the debugger feature this lesson is about (a conditional breakpoint), not where to look or what is wrong. The prompt is also in
`prompts/lessons/discount-batch-debug.txt`; `prompts/lessons/discount-batch-fix.txt` is the same prompt with one sentence changed, so the agent
also fixes the problem and shows that it works.

```
Our year-end discount batch gives customer CUST-0427 a 2% discount. She is a Gold customer with 7 years, so she should get 17% (Gold is 15%, plus 2% after 5 years), and CUST-0900, also Gold, does get 17%. The batch processes 1,000 customers. Can you debug it with the IntelliJ IDEA debugger and show me why CUST-0427 gets the wrong discount? Use a conditional breakpoint, so the debugger only stops for that customer. Don't change any code or data.
```

Without naming the conditional breakpoint, the same prompt is an exercise: `prompts/exercises/discount-batch-open-debug.txt` and
`prompts/exercises/discount-batch-open-fix.txt`. Compare the two runs: does the agent find the conditional breakpoint on its own?
