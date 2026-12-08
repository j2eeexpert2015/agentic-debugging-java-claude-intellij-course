# Another customer's price

## What you see in the Back Office

1. Start the **Back Office** run configuration and open http://localhost:8082. Click **Reset demo data**.
2. In **Customer price**, show the price of `P-HEADPHONES` for `C-1001` (Asha Verma, a ShopFlow Plus member):
   **2,699.10**, her member price (10% off 2,999.00). Correct.
3. Now show it for `C-1002` (Ravi Kumar, not a member): **2,699.10** again. He should pay **2,999.00**.
4. Reset the demo data and start with Ravi: now he gets 2,999.00, and Asha gets **2,999.00** too.

## Prompt in your own words

The agent works out the rest from the project. The prompt is also in `prompts/exercises/member-price-debug.txt`;
`prompts/exercises/member-price-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows
that it works.

```
In our Back Office, the Wireless Headphones cost 2,999 rupees, and ShopFlow Plus members pay 10% less. After I look up the price for Asha Verma, who is a member, Ravi Kumar, who isn't, also gets the member price of 2,699.10 rupees. If I look up Ravi first, Asha gets the full price. Can you debug this with the IntelliJ IDEA debugger and show me why one customer gets another customer's price? Don't change any code.
```
