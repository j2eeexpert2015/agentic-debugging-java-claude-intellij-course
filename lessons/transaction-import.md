# One transaction disappears without an error

## What you see

1. Run the **Transaction import** run configuration (module `debugging-lab`).
2. It prints:
   - Read: **200**
   - Imported: **199**
   - Rejected: **0**

One transaction was read but neither imported nor rejected, and no error appears anywhere.

## Prompt for Claude Code

```
The daily transaction import in the debugging-lab module (TransactionImportApplication, run configuration
"Transaction import") reports: read 200, imported 199, rejected 0. One transaction is missing from the ledger,
but it was not rejected and no error is shown.

Debug it with the IntelliJ IDEA debugger, using an exception breakpoint, and find out which transaction goes
missing and why. Don't modify the code or the data.
```

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project; the prompt only
names the debugger feature this lesson is about (a exception breakpoint), not where to look or what is wrong. The prompt is also in
`prompts/lessons/transaction-import-debug.txt`; `prompts/lessons/transaction-import-fix.txt` is the same prompt with one sentence changed, so the agent
also fixes the problem and shows that it works.

```
Our daily transaction import in the Debugging Lab reports: read 200, imported 199, rejected 0. One transaction is missing from the ledger, but it wasn't rejected and there is no error anywhere. Can you debug it with the IntelliJ IDEA debugger and find out which transaction goes missing and why? Use an exception breakpoint to find it. Don't change any code or data.
```

Without naming the exception breakpoint, the same prompt is an exercise: `prompts/exercises/transaction-import-open-debug.txt` and
`prompts/exercises/transaction-import-open-fix.txt`. Compare the two runs: does the agent find the exception breakpoint on its own?
