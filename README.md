# Agentic Debugging in Java with Claude Code & IntelliJ IDEA: course material

The lesson material for the course **Agentic Debugging in Java with Claude Code & IntelliJ IDEA** by Learning From
Experience: what you see in each scenario, the prompts for Claude Code, and the intended fixes.

The applications are in the separate repository
[agentic-debugging-java-claude-intellij-demos](https://github.com/j2eeexpert2015/agentic-debugging-java-claude-intellij-demos).
They are kept apart on purpose: Claude Code works inside the application's folder, and it must not find the lessons,
the prompts or the answers there. The Spring Petclinic scenario uses its own repository,
`spring-petclinic-agentic-debugging-by-claude`.

<!-- index:start -->
## Contents

Each name links to its prompts further down, under [Lessons and exercises](#lessons-and-exercises).

### Lessons

| # | Lesson | What you see |
|---|---|---|
| 1 | [Agentic Debugging in Java: Let Claude Code Control Your IntelliJ Debugger](#lesson-1-agentic-debugging-in-java-let-claude-code-control-your-intellij-debugger) | West shows the East price, or the other way round |
| 2 | [Agentic Debugging in Java: Let Claude Code Fix and Verify a Spring Boot Bug](#lesson-2-agentic-debugging-in-java-let-claude-code-fix-and-verify-a-spring-boot-bug) | A checkout fails for stock, yet the order is saved and the stock goes down |
| 3 | [Visualizing AI Debugging in IntelliJ IDEA: Agent Debug Recorder](#lesson-3-visualizing-ai-debugging-in-intellij-idea-agent-debug-recorder) | The same bug: the agent says "fixed"; the recording shows what it really checked |
| 4 | [Why Does My JUnit Test Pass Alone but Fail in the Suite? Let AI Investigate](#lesson-4-why-does-my-junit-test-pass-alone-but-fail-in-the-suite-let-ai-investigate) | `PriceCalculatorTest` passes alone but fails in the full run: 960.00 instead of 1200.00 |
| 5 | [One Checkout, Two Orders: Debugging a Java Race Condition with Claude Code & IntelliJ IDEA](#lesson-5-one-checkout-two-orders-debugging-a-java-race-condition-with-claude-code--intellij-idea) | One click on Place order, and a large order is in My Orders twice |
| 6 | [Exception Breakpoints with AI: Find the Errors Your Java Code Swallows](#lesson-6-exception-breakpoints-with-ai-find-the-errors-your-java-code-swallows) | 200 transactions read, 199 imported, 0 rejected, and no error |
| 7 | [From Failing Playwright Test to Verified Bug Fix with Claude Code](#lesson-7-from-failing-playwright-test-to-verified-bug-fix-with-claude-code) | A Playwright test fails: Asha's new order is missing from My Orders |

### Exercises

| Exercise | What you see |
|---|---|
| [discount-batch](#discount-batch) | One Gold customer of 1,000 gets 2% instead of 17% |
| [petclinic-visit-date](#petclinic-visit-date) | Spring Petclinic (its own repository): a visit booked for tomorrow is listed for today |
| [regional-price-selenium](#regional-price-selenium) | A Selenium test: West shows the East price |
| [confirmation-email](#confirmation-email) | An "order confirmed" email for an order that was never placed |
| [invoice](#invoice) | My Orders works, but downloading an invoice fails |
| [order-history-queries](#order-history-queries) | My Orders runs a long list of SQL statements |
| [discount-batch-open](#discount-batch-open) | The discount batch problem, without being told to use a conditional breakpoint |
| [transaction-import-open](#transaction-import-open) | The transaction import problem, without being told to use an exception breakpoint |
| [missing-order-selenium](#missing-order-selenium) | Asha's missing order, found by the Selenium tests instead of Playwright |
| [loyalty-test](#loyalty-test) | ShopFlow: a loyalty points test passes alone but fails in the full run |
| [loyalty-points-batch](#loyalty-points-batch) | Members from 128 on get no loyalty points |
| [flash-sale](#flash-sale) | One unit on sale, two buyers: both are confirmed |
| [handling-fee-batch](#handling-fee-batch) | Every order shows the same amount after the handling fee |
| [member-price](#member-price) | Back Office: one customer gets another customer's price |
| [supplier-stock](#supplier-stock) | Back Office: the supplier has 1,200, the Back Office reads 1 |
| [coupon-rejected](#coupon-rejected) | Back Office: a coupon is refused at exactly the minimum |
| [free-shipping-charged](#free-shipping-charged) | Back Office: free delivery, but 50 rupees charged |
| [pick-request-rejected](#pick-request-rejected) | Back Office: a valid product code is rejected |
| [warehouse-out-of-stock](#warehouse-out-of-stock) | Back Office: out of stock, although the warehouse has 1,200 |
| [membership-tier](#membership-tier) | Back Office: 1,000 points, but still Silver |
| [delivery-note-not-saved](#delivery-note-not-saved) | Back Office: a delivery note that doesn't stay |
| [stock-after-quantity-change](#stock-after-quantity-change) | Back Office: one more unit, three units gone |
| [order-confirmation-fails](#order-confirmation-fails) | Back Office: confirming an order fails, and nothing is saved |
<!-- index:end -->

## What's inside

| Folder or file | What it is |
|---|---|
| [COURSE.md](COURSE.md) | The lessons and exercises in order, and the scenario each one uses; the same list with every prompt ready to copy is under [Lessons and exercises](#lessons-and-exercises) below |
| [SCENARIOS.md](SCENARIOS.md) | All scenarios at a glance, the demo data and the ShopFlow API |
| `lessons/` | One page per scenario: what you see, and the prompt for Claude Code (detailed, and in your own words) |
| `prompts/` | The prompts in your own words, one per file: `prompts/lessons/` for the lessons, `prompts/exercises/` for the exercises. `<scenario>-debug.txt` debugs only; `<scenario>-fix.txt` is the same prompt with one sentence changed, so the agent also fixes the problem and shows that it works; `prompts/lessons/followup/<scenario>.txt` is a second prompt for the same session, after the debugging prompt |
| `skills/` | Three Claude Code skills you add yourself: debugging with the debugger, an investigation report, guided debugging ([skills/README.md](skills/README.md)) |
| `solutions/` | The intended fix for each scenario (`INSTRUCTOR-NOTES.md`, and the fixed files under the application's paths) |

## How to use it

1. Clone the demos repository and open it in IntelliJ IDEA. Keep this repository in a separate folder, for example:

   ```
   C:\agentic-lab\agentic-debugging-java-claude-intellij-demos
   C:\agentic-lab\agentic-debugging-java-claude-intellij-course
   ```

2. Pick a scenario in [COURSE.md](COURSE.md) or [SCENARIOS.md](SCENARIOS.md) and read its page in `lessons/`.
3. Reproduce the problem yourself, then paste the prompt into Claude Code in IntelliJ IDEA's terminal, in the demos
   project.
4. Compare the agent's answer with `solutions/INSTRUCTOR-NOTES.md` only after you have tried. Never copy the fixed
   files into the application before a run.

The prompts were tried on Windows 11 with IntelliJ IDEA 2026.2 and 2026.3.

<!-- lessons:start -->
## Lessons and exercises

Written by `tools/CourseReadme.java` in the course prep kit from [COURSE.md](COURSE.md) and `prompts/`:
change those, not this section. Paste a prompt into Claude Code in IntelliJ IDEA's terminal, with the
demos project open. Each scenario has two prompts that differ only in the last sentence: **Debug** only
investigates; **Fix and verify** also changes the code and shows that it works. Where a scenario has a
follow-up, **Step 1** and **Step 2** go into the same Claude Code session, one after the other.

### Lessons

#### Lesson 1: Agentic Debugging in Java: Let Claude Code Control Your IntelliJ Debugger

Scenario: [regional-price](lessons/regional-price.md). What you see: West shows the East price, or the other way round

**Debug** (`prompts/lessons/regional-price-debug.txt`):

```text
In ShopFlow, prices depend on where the order is delivered: West adds 5%.
When I look at the catalog for East and then switch to West, the Wireless
Headphones still show the East price of 2,999 rupees instead of 3,149
rupees. If I look at West first, East then shows the West price. Can you
debug this with the IntelliJ IDEA debugger and show me why one region shows
another region's prices? Don't change any code.
```

**Fix and verify** (`prompts/lessons/regional-price-fix.txt`):

```text
In ShopFlow, prices depend on where the order is delivered: West adds 5%.
When I look at the catalog for East and then switch to West, the Wireless
Headphones still show the East price of 2,999 rupees instead of 3,149
rupees. If I look at West first, East then shows the West price. Can you
debug this with the IntelliJ IDEA debugger and show me why one region shows
another region's prices? Then fix it and show me that it works.
```

#### Lesson 2: Agentic Debugging in Java: Let Claude Code Fix and Verify a Spring Boot Bug

Scenario: [failed-order](lessons/failed-order.md). What you see: A checkout fails for stock, yet the order is saved and the stock goes down

**Step 1: investigate** (`prompts/lessons/failed-order-debug.txt`):

```text
Ravi Kumar tried to buy a Laptop Backpack and two Wireless Headphones in
ShopFlow. Checkout failed because the headphones are out of stock, but the
order still shows in his My Orders as Placed, and the backpack's stock went
down. Can you debug this with the IntelliJ IDEA debugger and show me what is
happening? Don't change any code.

When you're done, give me a short summary in two parts:
- Debugging: what you did, step by step, as bullet points (where you paused
and what you saw).
- Root cause: one or two sentences, with the line where it goes wrong.
```

**Step 2: fix and verify, in the same session** (`prompts/lessons/followup/failed-order.txt`):

```text
Now fix the root cause you found. Then show me that it works: add a test
that fails without your fix and passes with it, and replay Ravi's checkout
against the running app. Fix only this root cause. If you notice other
problems, list them instead of changing them.

When you're done, give me a short summary in two parts:
- Fix: what you changed and why, in two or three sentences.
- Verification: what you ran to check the fix, and what the result was.
```

**Or in one prompt: fix and verify** (`prompts/lessons/failed-order-fix.txt`):

```text
Ravi Kumar tried to buy a Laptop Backpack and two Wireless Headphones in
ShopFlow. Checkout failed because the headphones are out of stock, but the
order still shows in his My Orders as Placed, and the backpack's stock went
down. Can you debug this with the IntelliJ IDEA debugger and show me what is
happening? Then fix it and show me that it works.
```

#### Lesson 3: Visualizing AI Debugging in IntelliJ IDEA: Agent Debug Recorder

Scenario: [failed-order](lessons/failed-order.md). What you see: The same bug: the agent says "fixed"; the recording shows what it really checked

**Step 1: investigate** (`prompts/lessons/failed-order-debug.txt`):

```text
Ravi Kumar tried to buy a Laptop Backpack and two Wireless Headphones in
ShopFlow. Checkout failed because the headphones are out of stock, but the
order still shows in his My Orders as Placed, and the backpack's stock went
down. Can you debug this with the IntelliJ IDEA debugger and show me what is
happening? Don't change any code.

When you're done, give me a short summary in two parts:
- Debugging: what you did, step by step, as bullet points (where you paused
and what you saw).
- Root cause: one or two sentences, with the line where it goes wrong.
```

**Step 2: fix and verify, in the same session** (`prompts/lessons/followup/failed-order.txt`):

```text
Now fix the root cause you found. Then show me that it works: add a test
that fails without your fix and passes with it, and replay Ravi's checkout
against the running app. Fix only this root cause. If you notice other
problems, list them instead of changing them.

When you're done, give me a short summary in two parts:
- Fix: what you changed and why, in two or three sentences.
- Verification: what you ran to check the fix, and what the result was.
```

**Or in one prompt: fix and verify** (`prompts/lessons/failed-order-fix.txt`):

```text
Ravi Kumar tried to buy a Laptop Backpack and two Wireless Headphones in
ShopFlow. Checkout failed because the headphones are out of stock, but the
order still shows in his My Orders as Placed, and the backpack's stock went
down. Can you debug this with the IntelliJ IDEA debugger and show me what is
happening? Then fix it and show me that it works.
```

#### Lesson 4: Why Does My JUnit Test Pass Alone but Fail in the Suite? Let AI Investigate

Scenario: [price-test-suite](lessons/price-test-suite.md). What you see: `PriceCalculatorTest` passes alone but fails in the full run: 960.00 instead of 1200.00

**Debug** (`prompts/lessons/price-test-suite-debug.txt`):

```text
In the debugging-lab module, PriceCalculatorTest passes when I run it on its
own, but when I run all the tests in debugging-lab/src/test/java together in
IntelliJ IDEA, customersPayTheListPrice fails: expected 1200.00 but was
960.00. Nothing in the test changed. Can you debug this with the IntelliJ
IDEA debugger and show me why the same test gives a different result in the
full run? Don't change any code.
```

**Fix and verify** (`prompts/lessons/price-test-suite-fix.txt`):

```text
In the debugging-lab module, PriceCalculatorTest passes when I run it on its
own, but when I run all the tests in debugging-lab/src/test/java together in
IntelliJ IDEA, customersPayTheListPrice fails: expected 1200.00 but was
960.00. Nothing in the test changed. Can you debug this with the IntelliJ
IDEA debugger and show me why the same test gives a different result in the
full run? Then fix it without weakening any test, and show me that the same
full run passes.
```

#### Lesson 5: One Checkout, Two Orders: Debugging a Java Race Condition with Claude Code & IntelliJ IDEA

Scenario: [duplicate-orders](lessons/duplicate-orders.md). What you see: One click on Place order, and a large order is in My Orders twice

**Debug** (`prompts/lessons/duplicate-orders-debug.txt`):

```text
In ShopFlow, large checkouts sometimes create the same order twice. Ravi
Kumar ordered 4 Smart Watches; the shop said it was taking longer than usual
and retried, and now the order is in his My Orders twice and the watch stock
went down by 8 instead of 4. Our checkout sends an Idempotency-Key header
and the retry uses the same key, so the second attempt should get back the
first order. Can you debug this with the IntelliJ IDEA debugger and show me
why the retry creates another order? Don't change any code.
```

**Fix and verify** (`prompts/lessons/duplicate-orders-fix.txt`):

```text
In ShopFlow, large checkouts sometimes create the same order twice. Ravi
Kumar ordered 4 Smart Watches; the shop said it was taking longer than usual
and retried, and now the order is in his My Orders twice and the watch stock
went down by 8 instead of 4. Our checkout sends an Idempotency-Key header
and the retry uses the same key, so the second attempt should get back the
first order. Can you debug this with the IntelliJ IDEA debugger and show me
why the retry creates another order? Then fix it and show me that it works.
```

#### Lesson 6: Exception Breakpoints with AI: Find the Errors Your Java Code Swallows

Scenario: [transaction-import](lessons/transaction-import.md). What you see: 200 transactions read, 199 imported, 0 rejected, and no error

**Debug** (`prompts/lessons/transaction-import-debug.txt`):

```text
Our daily transaction import in the Debugging Lab reports: read 200,
imported 199, rejected 0. One transaction is missing from the ledger, but it
wasn't rejected and there is no error anywhere. Can you debug it with the
IntelliJ IDEA debugger and find out which transaction goes missing and why?
Use an exception breakpoint to find it. Don't change any code or data.
```

**Fix and verify** (`prompts/lessons/transaction-import-fix.txt`):

```text
Our daily transaction import in the Debugging Lab reports: read 200,
imported 199, rejected 0. One transaction is missing from the ledger, but it
wasn't rejected and there is no error anywhere. Can you debug it with the
IntelliJ IDEA debugger and find out which transaction goes missing and why?
A transaction that can't be imported should be rejected and reported, not
lost. Use an exception breakpoint to find it. Then fix it in the code, not
in the data file, and show me that it works.
```

#### Lesson 7: From Failing Playwright Test to Verified Bug Fix with Claude Code

Scenario: [missing-order-playwright](lessons/missing-order.md). What you see: A Playwright test fails: Asha's new order is missing from My Orders

**Debug** (`prompts/lessons/missing-order-playwright-debug.txt`):

```text
In our browser tests,
FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha fails: Asha
places an order, the shop says it was placed, but the order is missing from
her My Orders. The same test for Ravi passes. Can you debug this with the
IntelliJ IDEA debugger and show me why it fails for Asha but not for Ravi?
Don't change any code.
```

**Fix and verify** (`prompts/lessons/missing-order-playwright-fix.txt`):

```text
In our browser tests,
FunctionalPlaywrightTest.cartOrderAppearsInMyOrdersForAsha fails: Asha
places an order, the shop says it was placed, but the order is missing from
her My Orders. The same test for Ravi passes. Can you debug this with the
IntelliJ IDEA debugger and show me why it fails for Asha but not for Ravi?
Then fix it in ShopFlow without changing the test, and show me that both
tests pass afterwards.
```

### Exercises

#### discount-batch

Scenario: [discount-batch](lessons/discount-batch.md). What you see: One Gold customer of 1,000 gets 2% instead of 17%

**Debug** (`prompts/exercises/discount-batch-debug.txt`):

```text
Our year-end discount batch gives customer CUST-0427 a 2% discount. She is a
Gold customer with 7 years, so she should get 17% (Gold is 15%, plus 2%
after 5 years), and CUST-0900, also Gold, does get 17%. The batch processes
1,000 customers. Can you debug it with the IntelliJ IDEA debugger and show
me why CUST-0427 gets the wrong discount? Use a conditional breakpoint, so
the debugger only stops for that customer. Don't change any code or data.
```

**Fix and verify** (`prompts/exercises/discount-batch-fix.txt`):

```text
Our year-end discount batch gives customer CUST-0427 a 2% discount. She is a
Gold customer with 7 years, so she should get 17% (Gold is 15%, plus 2%
after 5 years), and CUST-0900, also Gold, does get 17%. The batch processes
1,000 customers. Can you debug it with the IntelliJ IDEA debugger and show
me why CUST-0427 gets the wrong discount? Use a conditional breakpoint, so
the debugger only stops for that customer. Then fix it in the code, not in
the data file, and show me that it works.
```

#### petclinic-visit-date

Scenario: [petclinic-visit-date](lessons/petclinic-visit-date.md). What you see: Spring Petclinic (its own repository): a visit booked for tomorrow is listed for today

**Debug** (`prompts/exercises/petclinic-visit-date-debug.txt`):

```text
This is the Spring Petclinic application, which I don't know well. When I
book a visit for George Franklin's pet Leo for tomorrow, the booking
succeeds, but the owner page then lists the visit with today's date, one day
earlier. Can you debug this with the IntelliJ IDEA debugger and show me
where the date changes? Don't change any code.
```

**Fix and verify** (`prompts/exercises/petclinic-visit-date-fix.txt`):

```text
This is the Spring Petclinic application, which I don't know well. When I
book a visit for George Franklin's pet Leo for tomorrow, the booking
succeeds, but the owner page then lists the visit with today's date, one day
earlier. Can you debug this with the IntelliJ IDEA debugger and show me
where the date changes? Then fix it and show me that a visit booked for
tomorrow is listed with tomorrow's date.
```

#### regional-price-selenium

Scenario: [regional-price-selenium](lessons/regional-price-selenium.md). What you see: A Selenium test: West shows the East price

**Debug** (`prompts/exercises/regional-price-selenium-debug.txt`):

```text
In our Selenium browser tests,
FunctionalSeleniumTest.westShowsWestPricesAfterEast fails: after the catalog
is shown for East, West shows the Wireless Headphones at the East price of
2,999 rupees instead of 3,149 rupees. Can you debug this with the IntelliJ
IDEA debugger and show me why West shows the East price? Don't change any
code.
```

**Fix and verify** (`prompts/exercises/regional-price-selenium-fix.txt`):

```text
In our Selenium browser tests,
FunctionalSeleniumTest.westShowsWestPricesAfterEast fails: after the catalog
is shown for East, West shows the Wireless Headphones at the East price of
2,999 rupees instead of 3,149 rupees. Can you debug this with the IntelliJ
IDEA debugger and show me why West shows the East price? Then fix it in
ShopFlow without changing the test, and show me that the test passes
afterwards.
```

#### confirmation-email

Scenario: [confirmation-email](lessons/confirmation-email.md). What you see: An "order confirmed" email for an order that was never placed

**Debug** (`prompts/exercises/confirmation-email-debug.txt`):

```text
In ShopFlow, Ravi Kumar tried Buy now on a Smart Watch. His card was
declined, so no order was created, which is right, but he still got an email
saying his order is confirmed. Can you debug this with the IntelliJ IDEA
debugger and show me why a confirmation email goes out for an order that was
never placed? Don't change any code.
```

**Fix and verify** (`prompts/exercises/confirmation-email-fix.txt`):

```text
In ShopFlow, Ravi Kumar tried Buy now on a Smart Watch. His card was
declined, so no order was created, which is right, but he still got an email
saying his order is confirmed. Can you debug this with the IntelliJ IDEA
debugger and show me why a confirmation email goes out for an order that was
never placed? Then fix it and show me that it works.
```

#### invoice

Scenario: [invoice](lessons/invoice.md). What you see: My Orders works, but downloading an invoice fails

**Debug** (`prompts/exercises/invoice-debug.txt`):

```text
In ShopFlow, My Orders shows every order correctly, but when Ravi Kumar
clicks Invoice on any of his orders, he gets an error page with status 500.
Can you debug this with the IntelliJ IDEA debugger and show me why the
invoice fails while the order list works? Don't change any code.
```

**Fix and verify** (`prompts/exercises/invoice-fix.txt`):

```text
In ShopFlow, My Orders shows every order correctly, but when Ravi Kumar
clicks Invoice on any of his orders, he gets an error page with status 500.
Can you debug this with the IntelliJ IDEA debugger and show me why the
invoice fails while the order list works? Then fix it and show me that it
works.
```

#### order-history-queries

Scenario: [order-history-queries](lessons/order-history-queries.md). What you see: My Orders runs a long list of SQL statements

**Debug** (`prompts/exercises/order-history-queries-debug.txt`):

```text
In ShopFlow, My Orders shows the right data, but for Asha Verma, who has 40
orders, loading the page runs far more SQL queries than it should, and the
number grows with the number of orders. For Ravi Kumar, with one order, it
needs only a few. Can you debug this with the IntelliJ IDEA debugger and
show me where the extra queries come from? Don't change any code.
```

**Fix and verify** (`prompts/exercises/order-history-queries-fix.txt`):

```text
In ShopFlow, My Orders shows the right data, but for Asha Verma, who has 40
orders, loading the page runs far more SQL queries than it should, and the
number grows with the number of orders. For Ravi Kumar, with one order, it
needs only a few. Can you debug this with the IntelliJ IDEA debugger and
show me where the extra queries come from? Then fix it so the number of
queries no longer grows with the number of orders, and show me that it
works.
```

#### discount-batch-open

Scenario: [discount-batch-open](lessons/discount-batch.md). What you see: The discount batch problem, without being told to use a conditional breakpoint

**Debug** (`prompts/exercises/discount-batch-open-debug.txt`):

```text
Our year-end discount batch gives customer CUST-0427 a 2% discount. She is a
Gold customer with 7 years, so she should get 17% (Gold is 15%, plus 2%
after 5 years), and CUST-0900, also Gold, does get 17%. The batch processes
1,000 customers. Can you debug it with the IntelliJ IDEA debugger and show
me why CUST-0427 gets the wrong discount? Don't change any code or data.
```

**Fix and verify** (`prompts/exercises/discount-batch-open-fix.txt`):

```text
Our year-end discount batch gives customer CUST-0427 a 2% discount. She is a
Gold customer with 7 years, so she should get 17% (Gold is 15%, plus 2%
after 5 years), and CUST-0900, also Gold, does get 17%. The batch processes
1,000 customers. Can you debug it with the IntelliJ IDEA debugger and show
me why CUST-0427 gets the wrong discount? Then fix it in the code, not in
the data file, and show me that it works.
```

#### transaction-import-open

Scenario: [transaction-import-open](lessons/transaction-import.md). What you see: The transaction import problem, without being told to use an exception breakpoint

**Debug** (`prompts/exercises/transaction-import-open-debug.txt`):

```text
Our daily transaction import in the Debugging Lab reports: read 200,
imported 199, rejected 0. One transaction is missing from the ledger, but it
wasn't rejected and there is no error anywhere. Can you debug it with the
IntelliJ IDEA debugger and find out which transaction goes missing and why?
Don't change any code or data.
```

**Fix and verify** (`prompts/exercises/transaction-import-open-fix.txt`):

```text
Our daily transaction import in the Debugging Lab reports: read 200,
imported 199, rejected 0. One transaction is missing from the ledger, but it
wasn't rejected and there is no error anywhere. Can you debug it with the
IntelliJ IDEA debugger and find out which transaction goes missing and why?
A transaction that can't be imported should be rejected and reported, not
lost. Then fix it in the code, not in the data file, and show me that it
works.
```

#### missing-order-selenium

Scenario: [missing-order-selenium](lessons/missing-order.md). What you see: Asha's missing order, found by the Selenium tests instead of Playwright

**Debug** (`prompts/exercises/missing-order-selenium-debug.txt`):

```text
In our Selenium browser tests,
FunctionalSeleniumTest.cartOrderAppearsInMyOrdersForAsha fails: Asha places
an order, the shop says it was placed, but the order is missing from her My
Orders. The same test for Ravi passes. Can you debug this with the IntelliJ
IDEA debugger and show me why it fails for Asha but not for Ravi? Don't
change any code.
```

**Fix and verify** (`prompts/exercises/missing-order-selenium-fix.txt`):

```text
In our Selenium browser tests,
FunctionalSeleniumTest.cartOrderAppearsInMyOrdersForAsha fails: Asha places
an order, the shop says it was placed, but the order is missing from her My
Orders. The same test for Ravi passes. Can you debug this with the IntelliJ
IDEA debugger and show me why it fails for Asha but not for Ravi? Then fix
it in ShopFlow without changing the test, and show me that both tests pass
afterwards.
```

#### loyalty-test

Scenario: [loyalty-test](lessons/loyalty-test.md). What you see: ShopFlow: a loyalty points test passes alone but fails in the full run

**Debug** (`prompts/exercises/loyalty-test-debug.txt`):

```text
In ShopFlow, LoyaltyPointsCalculatorTest passes when I run it on its own,
but when I run all the ShopFlow tests together,
earnsOnePointPerFullHundredRupees fails: expected 72 but was 144. Nothing in
the test changed. Can you debug this with the IntelliJ IDEA debugger and
show me why the same test gives a different result in the full run? Don't
change any code.
```

**Fix and verify** (`prompts/exercises/loyalty-test-fix.txt`):

```text
In ShopFlow, LoyaltyPointsCalculatorTest passes when I run it on its own,
but when I run all the ShopFlow tests together,
earnsOnePointPerFullHundredRupees fails: expected 72 but was 144. Nothing in
the test changed. Can you debug this with the IntelliJ IDEA debugger and
show me why the same test gives a different result in the full run? Then fix
it so the full run passes without weakening any test, and show me that it
works.
```

#### loyalty-points-batch

Scenario: [loyalty-points-batch](lessons/loyalty-points-batch.md). What you see: Members from 128 on get no loyalty points

**Debug** (`prompts/exercises/loyalty-points-batch-debug.txt`):

```text
Our month-end loyalty points batch gives member 128, Priya Kulkarni, 0
points. She bought for 4,530 rupees this month, so she should get 45 points
(one point per full 100 rupees), but the batch says it found no purchases
for her. Member 127 gets the right points. Can you debug it with the
IntelliJ IDEA debugger and show me why member 128 gets nothing? Don't change
any code or data.
```

**Fix and verify** (`prompts/exercises/loyalty-points-batch-fix.txt`):

```text
Our month-end loyalty points batch gives member 128, Priya Kulkarni, 0
points. She bought for 4,530 rupees this month, so she should get 45 points
(one point per full 100 rupees), but the batch says it found no purchases
for her. Member 127 gets the right points. Can you debug it with the
IntelliJ IDEA debugger and show me why member 128 gets nothing? Then fix it
in the code, not in the data files, and show me that it works.
```

#### flash-sale

Scenario: [flash-sale](lessons/flash-sale.md). What you see: One unit on sale, two buyers: both are confirmed

**Debug** (`prompts/exercises/flash-sale-debug.txt`):

```text
In our flash sale program, one Smart Watch is on sale and two buyers click
Buy at the same moment. Both get a confirmation and the stock ends at -1,
but only one of them should get the watch. Can you debug it with the
IntelliJ IDEA debugger and show me how both buyers get the last unit? Don't
change any code.
```

**Fix and verify** (`prompts/exercises/flash-sale-fix.txt`):

```text
In our flash sale program, one Smart Watch is on sale and two buyers click
Buy at the same moment. Both get a confirmation and the stock ends at -1,
but only one of them should get the watch. Can you debug it with the
IntelliJ IDEA debugger and show me how both buyers get the last unit? Then
fix it so only one buyer gets the last unit, and show me that it works.
```

#### handling-fee-batch

Scenario: [handling-fee-batch](lessons/handling-fee-batch.md). What you see: Every order shows the same amount after the handling fee

**Debug** (`prompts/exercises/handling-fee-batch-debug.txt`):

```text
Our handling fee batch should add 49 rupees to each order of the day, but
every order comes out at 3,559 rupees. The first order in the file is 1,299
rupees, so it should be 1,348. Can you debug it with the IntelliJ IDEA
debugger and show me why every order ends up with the same amount? Don't
change any code or data.
```

**Fix and verify** (`prompts/exercises/handling-fee-batch-fix.txt`):

```text
Our handling fee batch should add 49 rupees to each order of the day, but
every order comes out at 3,559 rupees. The first order in the file is 1,299
rupees, so it should be 1,348. Can you debug it with the IntelliJ IDEA
debugger and show me why every order ends up with the same amount? Then fix
it in the code, not in the data file, and show me that it works.
```

#### member-price

Scenario: [member-price](lessons/member-price.md). What you see: Back Office: one customer gets another customer's price

**Debug** (`prompts/exercises/member-price-debug.txt`):

```text
In our Back Office, the Wireless Headphones cost 2,999 rupees, and ShopFlow
Plus members pay 10% less. After I look up the price for Asha Verma, who is
a member, Ravi Kumar, who isn't, also gets the member price of 2,699.10
rupees. If I look up Ravi first, Asha gets the full price. Can you debug
this with the IntelliJ IDEA debugger and show me why one customer gets
another customer's price? Don't change any code.
```

**Fix and verify** (`prompts/exercises/member-price-fix.txt`):

```text
In our Back Office, the Wireless Headphones cost 2,999 rupees, and ShopFlow
Plus members pay 10% less. After I look up the price for Asha Verma, who is
a member, Ravi Kumar, who isn't, also gets the member price of 2,699.10
rupees. If I look up Ravi first, Asha gets the full price. Can you debug
this with the IntelliJ IDEA debugger and show me why one customer gets
another customer's price? Then fix it so every customer sees the price meant
for them, and show me that it works.
```

#### supplier-stock

Scenario: [supplier-stock](lessons/supplier-stock.md). What you see: Back Office: the supplier has 1,200, the Back Office reads 1

**Debug** (`prompts/exercises/supplier-stock-debug.txt`):

```text
Our Back Office says our supplier can't deliver 5 Smart Watches, because
only 1 is available. But the supplier's stock report says 1,200. Can you
debug this with the IntelliJ IDEA debugger and show me why the Back Office
reads 1 instead of 1,200? Don't change any code or data.
```

**Fix and verify** (`prompts/exercises/supplier-stock-fix.txt`):

```text
Our Back Office says our supplier can't deliver 5 Smart Watches, because
only 1 is available. But the supplier's stock report says 1,200. Can you
debug this with the IntelliJ IDEA debugger and show me why the Back Office
reads 1 instead of 1,200? Then fix it in the code, not in the supplier's
report, and show me that it works.
```

#### coupon-rejected

Scenario: [coupon-rejected](lessons/coupon-rejected.md). What you see: Back Office: a coupon is refused at exactly the minimum

**Debug** (`prompts/exercises/coupon-rejected-debug.txt`):

```text
In our Back Office, the coupon WELCOME100 gives 100 rupees off orders of 500
rupees or more. A customer with a cart of exactly 500.00 rupees is refused:
the message says the order must be at least 500 rupees. With 500.01 it
works. Can you debug this with the IntelliJ IDEA debugger and show me why a
cart of exactly 500 rupees is refused? Don't change any code or
configuration.
```

**Fix and verify** (`prompts/exercises/coupon-rejected-fix.txt`):

```text
In our Back Office, the coupon WELCOME100 gives 100 rupees off orders of 500
rupees or more. A customer with a cart of exactly 500.00 rupees is refused:
the message says the order must be at least 500 rupees. With 500.01 it
works. Can you debug this with the IntelliJ IDEA debugger and show me why a
cart of exactly 500 rupees is refused? Then fix it and show me that it
works.
```

#### free-shipping-charged

Scenario: [free-shipping-charged](lessons/free-shipping-charged.md). What you see: Back Office: free delivery, but 50 rupees charged

**Debug** (`prompts/exercises/free-shipping-charged-debug.txt`):

```text
Our shop promises free delivery when the goods are worth 500 rupees or more
at list price, before any discount. A customer ordered 2 items at 300 rupees
with a 20% discount, so the goods are worth 600 rupees, but our Back Office
quote charges 50 rupees for delivery. Can you debug this with the IntelliJ
IDEA debugger and show me why delivery is charged? Don't change any code.
```

**Fix and verify** (`prompts/exercises/free-shipping-charged-fix.txt`):

```text
Our shop promises free delivery when the goods are worth 500 rupees or more
at list price, before any discount. A customer ordered 2 items at 300 rupees
with a 20% discount, so the goods are worth 600 rupees, but our Back Office
quote charges 50 rupees for delivery. Can you debug this with the IntelliJ
IDEA debugger and show me why delivery is charged? Then fix it and show me
that it works.
```

#### pick-request-rejected

Scenario: [pick-request-rejected](lessons/pick-request-rejected.md). What you see: Back Office: a valid product code is rejected

**Debug** (`prompts/exercises/pick-request-rejected-debug.txt`):

```text
When our customer service team sends a pick request to the warehouse for
product code SKU-208, the Back Office answers HTTP 400, Unknown product
code. SKU-208 is a valid code: it's the Mechanical Keyboard. Can you debug
this with the IntelliJ IDEA debugger and show me why a valid product code is
rejected? Don't change any code.
```

**Fix and verify** (`prompts/exercises/pick-request-rejected-fix.txt`):

```text
When our customer service team sends a pick request to the warehouse for
product code SKU-208, the Back Office answers HTTP 400, Unknown product
code. SKU-208 is a valid code: it's the Mechanical Keyboard. Can you debug
this with the IntelliJ IDEA debugger and show me why a valid product code is
rejected? Then fix it and show me that it works.
```

#### warehouse-out-of-stock

Scenario: [warehouse-out-of-stock](lessons/warehouse-out-of-stock.md). What you see: Back Office: out of stock, although the warehouse has 1,200

**Debug** (`prompts/exercises/warehouse-out-of-stock-debug.txt`):

```text
In our Back Office, reserving 5 units of SKU-311 fails with Out of stock,
but the warehouse system holds 1,200 units of it. SKU-310 works fine, and
there's no error in the log. Can you debug this with the IntelliJ IDEA
debugger and show me why SKU-311 is out of stock? Don't change any code or
data.
```

**Fix and verify** (`prompts/exercises/warehouse-out-of-stock-fix.txt`):

```text
In our Back Office, reserving 5 units of SKU-311 fails with Out of stock,
but the warehouse system holds 1,200 units of it. SKU-310 works fine, and
there's no error in the log. Can you debug this with the IntelliJ IDEA
debugger and show me why SKU-311 is out of stock? Then fix it so the real
stock is used, and show me that it works.
```

#### membership-tier

Scenario: [membership-tier](lessons/membership-tier.md). What you see: Back Office: 1,000 points, but still Silver

**Debug** (`prompts/exercises/membership-tier-debug.txt`):

```text
In our Back Office, member M-1001 has 1,000 points, which makes them Gold
(Bronze from 0, Silver from 500, Gold from 1,000), but the Back Office shows
Silver. Can you debug this with the IntelliJ IDEA debugger and show me why
M-1001 isn't Gold? Don't change any code or configuration.
```

**Fix and verify** (`prompts/exercises/membership-tier-fix.txt`):

```text
In our Back Office, member M-1001 has 1,000 points, which makes them Gold
(Bronze from 0, Silver from 500, Gold from 1,000), but the Back Office shows
Silver. Can you debug this with the IntelliJ IDEA debugger and show me why
M-1001 isn't Gold? Then fix it and show me that it works.
```

#### delivery-note-not-saved

Scenario: [delivery-note-not-saved](lessons/delivery-note-not-saved.md). What you see: Back Office: a delivery note that doesn't stay

**Debug** (`prompts/exercises/delivery-note-not-saved-debug.txt`):

```text
In our Back Office, when I change the delivery note of order ORD-1001 to
Ring the bell on arrival, the answer shows the new note, but when I open the
order again it still has the old note, Leave with the security desk. Can you
debug this with the IntelliJ IDEA debugger and show me why the new note
isn't kept? Don't change any code.
```

**Fix and verify** (`prompts/exercises/delivery-note-not-saved-fix.txt`):

```text
In our Back Office, when I change the delivery note of order ORD-1001 to
Ring the bell on arrival, the answer shows the new note, but when I open the
order again it still has the old note, Leave with the security desk. Can you
debug this with the IntelliJ IDEA debugger and show me why the new note
isn't kept? Then fix it and show me that it works.
```

#### stock-after-quantity-change

Scenario: [stock-after-quantity-change](lessons/stock-after-quantity-change.md). What you see: Back Office: one more unit, three units gone

**Debug** (`prompts/exercises/stock-after-quantity-change-debug.txt`):

```text
In our Back Office, order ORD-1002 has 2 Mechanical Keyboards, and 10 more
are in stock. When I change the order to 3, the stock drops to 7 instead of
9: one more keyboard went into the order, but three left the stock. Can you
debug this with the IntelliJ IDEA debugger and show me why? Don't change any
code.
```

**Fix and verify** (`prompts/exercises/stock-after-quantity-change-fix.txt`):

```text
In our Back Office, order ORD-1002 has 2 Mechanical Keyboards, and 10 more
are in stock. When I change the order to 3, the stock drops to 7 instead of
9: one more keyboard went into the order, but three left the stock. Can you
debug this with the IntelliJ IDEA debugger and show me why? Then fix it and
show me that it works.
```

#### order-confirmation-fails

Scenario: [order-confirmation-fails](lessons/order-confirmation-fails.md). What you see: Back Office: confirming an order fails, and nothing is saved

**Debug** (`prompts/exercises/order-confirmation-fails-debug.txt`):

```text
In our Back Office, confirming order ORD-1003 fails with HTTP 500 and the
order stays unconfirmed. The audit service is down, but our code catches
that error and logs that the order was confirmed without an audit entry, and
that log line is there. Can you debug this with the IntelliJ IDEA debugger
and show me why the confirmation still fails? Don't change any code or
configuration.
```

**Fix and verify** (`prompts/exercises/order-confirmation-fails-fix.txt`):

```text
In our Back Office, confirming order ORD-1003 fails with HTTP 500 and the
order stays unconfirmed. The audit service is down, but our code catches
that error and logs that the order was confirmed without an audit entry, and
that log line is there. Can you debug this with the IntelliJ IDEA debugger
and show me why the confirmation still fails? Then fix it so the order is
confirmed even when the audit service is down, and show me that it works.
```
<!-- lessons:end -->

## Licence

[Apache License 2.0](LICENSE)
