# The order failed, but it's in My Orders

## What you see in ShopFlow

1. Click **Reset demo data**.
2. Choose **Ravi Kumar** in the customer list.
3. Add **1 × Laptop Backpack** and **2 × Wireless Headphones** to the cart (only 1 headphone set is in stock).
4. Click **Place order**: a red message says the checkout failed because there is not enough stock.
5. Open **My Orders**: the order is there anyway, with status **Placed**.
6. Back in the catalog, the Laptop Backpack stock has gone down from 25 to 24.

## Prompt for Claude Code

Paste this into Claude Code in IntelliJ IDEA's terminal, with the project open and ShopFlow not running:

```
In ShopFlow, when checkout fails because an item is out of stock, the order still appears in My Orders
with status Placed, and the stock of the other items in the cart goes down. A failed checkout should
leave no order and no stock change behind.

Reproduce it yourself: start the ShopFlow application (module shopflow) in debug mode, wait until it is
ready (see below), then reset the demo data with POST http://localhost:8080/api/demo/reset, then place this
order with POST http://localhost:8080/api/orders:
{"customerId":"C-1002","items":[{"productId":"P-BACKPACK","quantity":1},{"productId":"P-HEADPHONES","quantity":2}]}

Ready means that GET http://localhost:8080/api/demo/ready returns HTTP 200 with status READY. Check it about
once a second, for at most 60 seconds once the debug session is running, and send no other request before then.
Don't wait with a fixed sleep instead. If it is still not ready, stop and report the last response and the
application console.

Debug it with the IntelliJ IDEA debugger and find out why the failed checkout leaves the order and the
stock change behind. Don't modify the code. Stop the application when you are done.
```

## Prompt in your own words

The same problem, described the way a developer would. The prompt names no class and no method: the agent works out
the rest from the project.

### In two steps, in one session

This is how the lesson does it: first the agent investigates without changing anything, then, in the same Claude Code
session (no `/clear` in between), it fixes what it found and proves the fix.

**Step 1: investigate** (`prompts/lessons/failed-order-debug.txt`):

```
Ravi Kumar tried to buy a Laptop Backpack and two Wireless Headphones in ShopFlow. Checkout failed
because the headphones are out of stock, but the order still shows in his My Orders as Placed, and
the backpack's stock went down. Can you debug this with the IntelliJ IDEA debugger and show me what
is happening? Don't change any code.

When you're done, give me a short summary in two parts:
- Debugging: what you did, step by step, as bullet points (where you paused and what you saw).
- Root cause: one or two sentences, with the line where it goes wrong.
```

**Step 2: fix and verify, in the same session** (`prompts/lessons/followup/failed-order.txt`):

```
Now fix the root cause you found. Then show me that it works: add a test that fails without your
fix and passes with it, and replay Ravi's checkout against the running app. Fix only this root
cause. If you notice other problems, list them instead of changing them.

When you're done, give me a short summary in two parts:
- Fix: what you changed and why, in two or three sentences.
- Verification: what you ran to check the fix, and what the result was.
```

### In one prompt

`prompts/lessons/failed-order-fix.txt` asks for everything at once: the same bug report, ending with "Then fix it and
show me that it works."

## Check the fix yourself

Use a breakpoint that **logs instead of pausing**. While the application is paused, the shop's page gives up after a
few seconds and sends the order again, so a normal breakpoint and a browser checkout don't mix. A breakpoint with
Suspend turned off never pauses: it only writes a line to the Debug console each time it is hit.

1. Start ShopFlow in debug mode.
2. In `InventoryService.reserve`, click the gutter at the stock check to set a breakpoint.
3. Right-click the breakpoint, untick **Suspend**, click **More** (Ctrl+Shift+F8), tick **Evaluate and log** and enter,
   with the full class name:

   ```
   org.springframework.transaction.support.TransactionSynchronizationManager.getCurrentTransactionName()
   ```

4. In the browser: Reset demo data, Ravi Kumar, one backpack and two headphones, Place order.
5. Read the result in the browser (the checkout fails, no new order in My Orders, backpack still 25) and the reason in
   IntelliJ's Debug console.

Before the fix the console line names `InventoryService.reserve`: each reservation runs in its own transaction. After a
correct fix it names the checkout method that starts the transaction.

## Exercise: is every way in covered?

`OrderService` has more than one public `placeOrder` method. Open the agent's diff and list them. For each one,
predict whether the failed order would still leave something behind, then test one: the same failed order, through
that method, and the same debugger question as above. The answer is in `solutions/INSTRUCTOR-NOTES.md`.
