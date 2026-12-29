# Course order

**Agentic Debugging in Java with Claude Code & IntelliJ IDEA**: the lessons and the exercises, and the scenario each
one uses. This is the only place with lesson numbers; everything else in this repository is named by scenario, so the
order can change without renaming files.

Each scenario has a page in `lessons/` (what you see, and the prompts) and two prompts: `<scenario>-debug.txt` to
debug only, and `<scenario>-fix.txt`, the same prompt with one sentence changed so the agent also fixes the problem
and shows that it works. The prompts of the lessons are in `prompts/lessons/`, those of the exercises in
`prompts/exercises/`. A lesson that works in two steps has a follow-up, `prompts/lessons/followup/<scenario>.txt`:
first the debugging prompt, then the follow-up in the same Claude Code session.

## Lessons

| Lesson | Title | Scenario | What you see |
|---|---|---|---|
| 1 | Agentic Debugging in Java: Let Claude Code Control Your IntelliJ Debugger | [regional-price](lessons/regional-price.md) | West shows the East price, or the other way round |
| 2 | Agentic Debugging in Java: Let Claude Code Fix and Verify a Spring Boot Bug | [failed-order](lessons/failed-order.md) | A checkout fails for stock, yet the order is saved and the stock goes down |
| 3 | Visualizing AI Debugging in IntelliJ IDEA: Agent Debug Recorder | [failed-order](lessons/failed-order.md) | The same bug: the agent says "fixed"; the recording shows what it really checked |
| 4 | Why Does My JUnit Test Pass Alone but Fail in the Suite? Let AI Investigate | [price-test-suite](lessons/price-test-suite.md) | `PriceCalculatorTest` passes alone but fails in the full run: 960.00 instead of 1200.00 |
| 5 | One Checkout, Two Orders: Debugging a Java Race Condition with Claude Code & IntelliJ IDEA | [duplicate-orders](lessons/duplicate-orders.md) | One click on Place order, and a large order is in My Orders twice |
| 6 | Exception Breakpoints with AI: Find the Errors Your Java Code Swallows | [transaction-import](lessons/transaction-import.md) | 200 transactions read, 199 imported, 0 rejected, and no error |
| 7 | From Failing Playwright Test to Verified Bug Fix with Claude Code | [missing-order-playwright](lessons/missing-order.md) | A Playwright test fails: Asha's new order is missing from My Orders |

Lesson 8, Agentic Debugging Best Practices: Accuracy, Token Usage and Human Control, has no prompt of its own: it
compares model choice, tokens, cost and accuracy across the runs of lessons 1–7.

## Exercises

Scenarios that no lesson shows yet, to investigate on your own. The first six are planned as future lessons.

| Scenario | What you see |
|---|---|
| [discount-batch](lessons/discount-batch.md) | One Gold customer of 1,000 gets 2% instead of 17% |
| [petclinic-visit-date](lessons/petclinic-visit-date.md) | Spring Petclinic (its own repository): a visit booked for tomorrow is listed for today |
| [regional-price-selenium](lessons/regional-price-selenium.md) | A Selenium test: West shows the East price |
| [confirmation-email](lessons/confirmation-email.md) | An "order confirmed" email for an order that was never placed |
| [invoice](lessons/invoice.md) | My Orders works, but downloading an invoice fails |
| [order-history-queries](lessons/order-history-queries.md) | My Orders runs a long list of SQL statements |
| [discount-batch-open](lessons/discount-batch.md) | The discount batch problem, without being told to use a conditional breakpoint |
| [transaction-import-open](lessons/transaction-import.md) | The transaction import problem, without being told to use an exception breakpoint |
| [missing-order-selenium](lessons/missing-order.md) | Asha's missing order, found by the Selenium tests instead of Playwright |
| [loyalty-test](lessons/loyalty-test.md) | ShopFlow: a loyalty points test passes alone but fails in the full run |
| [loyalty-points-batch](lessons/loyalty-points-batch.md) | Members from 128 on get no loyalty points |
| [flash-sale](lessons/flash-sale.md) | One unit on sale, two buyers: both are confirmed |
| [handling-fee-batch](lessons/handling-fee-batch.md) | Every order shows the same amount after the handling fee |
| [member-price](lessons/member-price.md) | Back Office: one customer gets another customer's price |
| [supplier-stock](lessons/supplier-stock.md) | Back Office: the supplier has 1,200, the Back Office reads 1 |
| [coupon-rejected](lessons/coupon-rejected.md) | Back Office: a coupon is refused at exactly the minimum |
| [free-shipping-charged](lessons/free-shipping-charged.md) | Back Office: free delivery, but 50 rupees charged |
| [pick-request-rejected](lessons/pick-request-rejected.md) | Back Office: a valid product code is rejected |
| [warehouse-out-of-stock](lessons/warehouse-out-of-stock.md) | Back Office: out of stock, although the warehouse has 1,200 |
| [membership-tier](lessons/membership-tier.md) | Back Office: 1,000 points, but still Silver |
| [delivery-note-not-saved](lessons/delivery-note-not-saved.md) | Back Office: a delivery note that doesn't stay |
| [stock-after-quantity-change](lessons/stock-after-quantity-change.md) | Back Office: one more unit, three units gone |
| [order-confirmation-fails](lessons/order-confirmation-fails.md) | Back Office: confirming an order fails, and nothing is saved |

The Back Office runs on port 8082 (module `backoffice` of the demos repository); see [SCENARIOS.md](SCENARIOS.md).
