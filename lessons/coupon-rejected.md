# A coupon is refused at exactly the minimum

## What you see in the Back Office

1. Start the **Back Office** and open http://localhost:8082.
2. In **Coupon**, check `WELCOME100` (100 rupees off orders of 500 rupees or more) for a cart of **500.00**:
   `"accepted": false`, "This coupon needs an order of at least 500.0 rupees".
3. For **500.01** it is accepted.

A cart of exactly 500 rupees should get the coupon.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/coupon-rejected-debug.txt`;
`prompts/exercises/coupon-rejected-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, the coupon WELCOME100 gives 100 rupees off orders of 500 rupees or more. A customer with a cart of exactly 500.00 rupees is refused: the message says the order must be at least 500 rupees. With 500.01 it works. Can you debug this with the IntelliJ IDEA debugger and show me why a cart of exactly 500 rupees is refused? Don't change any code or configuration.
```
