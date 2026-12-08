# A member gets no loyalty points

## What you see

1. Run the **Loyalty points batch** run configuration (module `debugging-lab`).
2. It processes 300 members and prints the support team's spot checks:
   - Member 12: 2 purchases, **36** points (correct)
   - Member 127: 2 purchases, **47** points (correct)
   - Member 128: **0 purchases, 0 points**
   - Member 245: **0 purchases, 0 points**

`debugging-lab/src/main/resources/loyaltypoints/purchases.csv` has two purchases for member 128, together 4,530
rupees, so member 128 should get 45 points (one point per full 100 rupees).

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/exercises/loyalty-points-batch-debug.txt`; `prompts/exercises/loyalty-points-batch-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
Our month-end loyalty points batch gives member 128, Priya Kulkarni, 0 points. She bought for 4,530 rupees this month, so she should get 45 points (one point per full 100 rupees), but the batch says it found no purchases for her. Member 127 gets the right points. Can you debug it with the IntelliJ IDEA debugger and show me why member 128 gets nothing? Don't change any code or data.
```
