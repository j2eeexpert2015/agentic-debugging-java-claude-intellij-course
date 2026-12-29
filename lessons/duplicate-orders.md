# One checkout, two orders

## What you see in ShopFlow

1. Click **Reset demo data** and choose **Ravi Kumar**.
2. Add **4 × Smart Watch** to the cart (₹17,996.00) and click **Place order**.
3. After a moment the shop says "This is taking longer than usual, retrying…", then "Order #… placed".
4. Open **My Orders**: two orders appear, 4 watches **each**, and the Smart Watch stock went down by 8 instead of 4.

ShopFlow sends an `Idempotency-Key` header with every checkout and sends the same key again when it retries,
so a retry should never create a second order.

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/lessons/duplicate-orders-debug.txt`; `prompts/lessons/duplicate-orders-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
In ShopFlow, large checkouts sometimes create the same order twice. Ravi Kumar ordered 4 Smart Watches; the shop said it was taking longer than usual and retried, and now the order is in his My Orders twice and the watch stock went down by 8 instead of 4. Our checkout sends an Idempotency-Key header and the retry uses the same key, so the second attempt should get back the first order. Can you debug this with the IntelliJ IDEA debugger and show me why the retry creates another order? Don't change any code.
```
