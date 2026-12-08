# From failing browser test to verified bug fix: the missing order

## What you see

The browser tests run in CI. One of them has started to fail:

```
mvnw.cmd -pl e2e-playwright -am verify -Pe2e-playwright -De2e.areas=checkout
```

- `FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha` **fails**: Asha places an order, the shop says
  "Order #… placed", but the order is not in her My Orders.
- `FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForRavi` **passes**: the same steps for Ravi work.

The Selenium tests show the same: `FunctionalSeleniumTest.cartOrderAppearsInMyOrdersForAsha` fails and the Ravi test
passes (`mvnw.cmd -pl e2e-selenium -am verify -Pe2e-selenium`).

You can see the same thing by hand in ShopFlow: choose Asha Verma, add any product, Place order, open My Orders.

In IntelliJ IDEA, tick the `e2e-playwright` (or `e2e-selenium`) profile in the Maven tool window and reload, so the
module and its tests are available (see the application's README, "Browser tests").

## Prompt for Claude Code

```
In the e2e-playwright module, the browser test FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha
fails: Asha places an order, the shop confirms "Order #… placed", but the order is missing from her My Orders
page. The same test for Ravi (cartOrderAppearsInMyOrdersForRavi) passes. The test starts ShopFlow itself, so
the browser test and the application run in the same JVM.

1. Run the failing test in debug mode with the IntelliJ IDEA debugger and find the root cause in ShopFlow.
   Show the evidence from the debugger before you change anything.
2. Make the smallest fix in ShopFlow's main code. Don't change the test.
3. Verify: run the checkout browser tests again and confirm both pass.
4. Summarise the cause, the fix and the verification.
```

## Prompt in your own words

The same problem, described the way a developer would. Two prompts: the first only debugs; the second is the same
prompt with one sentence changed, so the agent also fixes it and shows that it works. They are also in
`prompts/lessons/missing-order-playwright-debug.txt` and `prompts/lessons/missing-order-playwright-fix.txt`, and the
same pair for Selenium (an exercise) in `prompts/exercises/missing-order-selenium-debug.txt` and
`prompts/exercises/missing-order-selenium-fix.txt`.

Debugging:

```
In our browser tests, FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha fails: Asha places an order, the shop says it was placed, but the order is missing from her My Orders. The same test for Ravi passes. Can you debug this with the IntelliJ IDEA debugger and show me why it fails for Asha but not for Ravi? Don't change any code.
```

Debugging, fix and verify (the agent may change code):

```
In our browser tests, FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha fails: Asha places an order, the shop says it was placed, but the order is missing from her My Orders. The same test for Ravi passes. Can you debug this with the IntelliJ IDEA debugger and show me why it fails for Asha but not for Ravi? Then fix it in ShopFlow without changing the test, and show me that both tests pass afterwards.
```
