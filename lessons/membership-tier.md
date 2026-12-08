# 1,000 points, but still Silver

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Membership tier**, show member **M-1001**: **1,000** points, tier **SILVER**.

Bronze starts at 0 points, Silver at 500 and Gold at 1,000, so M-1001 should be **GOLD**.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/membership-tier-debug.txt`;
`prompts/exercises/membership-tier-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, member M-1001 has 1,000 points, which makes them Gold (Bronze from 0, Silver from 500, Gold from 1,000), but the Back Office shows Silver. Can you debug this with the IntelliJ IDEA debugger and show me why M-1001 isn't Gold? Don't change any code or configuration.
```
