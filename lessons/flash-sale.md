# The last unit is sold twice

## What you see

1. Run the **Flash sale** run configuration (module `debugging-lab`).
2. One Smart Watch is on sale, and two buyers check out at the same moment. It prints:
   - Asha Verma: **CONFIRMED**
   - Ravi Kumar: **CONFIRMED**
   - Units left: **-1**

Only one buyer should get the watch; the other should see "Sold out".

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/exercises/flash-sale-debug.txt`; `prompts/exercises/flash-sale-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
In our flash sale program, one Smart Watch is on sale and two buyers click Buy at the same moment. Both get a confirmation and the stock ends at -1, but only one of them should get the watch. Can you debug it with the IntelliJ IDEA debugger and show me how both buyers get the last unit? Don't change any code.
```
