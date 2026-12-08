# A valid product code is rejected

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Pick request**, send product code **SKU-208**, quantity 1: HTTP **400**, "Unknown product code".

SKU-208 is a real product code: the Mechanical Keyboard in the warehouse.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/pick-request-rejected-debug.txt`;
`prompts/exercises/pick-request-rejected-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
When our customer service team sends a pick request to the warehouse for product code SKU-208, the Back Office answers HTTP 400, Unknown product code. SKU-208 is a valid code: it's the Mechanical Keyboard. Can you debug this with the IntelliJ IDEA debugger and show me why a valid product code is rejected? Don't change any code.
```
