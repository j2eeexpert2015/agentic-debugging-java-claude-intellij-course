# A delivery note that doesn't stay

## What you see in the Back Office

1. Start the **Back Office**, open http://localhost:8082 and click **Reset demo data**.
2. In **Order: delivery note**, save "Ring the bell on arrival" for **ORD-1001**: the answer shows the new note.
3. Click **Show order**: the order still has its old note, "Leave with the security desk".

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/delivery-note-not-saved-debug.txt`;
`prompts/exercises/delivery-note-not-saved-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, when I change the delivery note of order ORD-1001 to Ring the bell on arrival, the answer shows the new note, but when I open the order again it still has the old note, Leave with the security desk. Can you debug this with the IntelliJ IDEA debugger and show me why the new note isn't kept? Don't change any code.
```
