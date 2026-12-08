# Course order

**Agentic Debugging in Java with Claude Code & IntelliJ IDEA**: which scenario each lesson uses. This is the only
place with lesson numbers; everything else in this repository is named by scenario, so the order can change without
renaming files.

Each scenario has a page in `lessons/` (what you see, and the prompts), a debugging prompt
`prompts/<scenario>-debug.txt` and a fix-and-verify prompt `prompts/<scenario>-fix.txt`.

## Part 1: Core agentic debugging (debug, fix, verify)

| Lesson | Title | Scenario |
|---|---|---|
| 1 | Agentic Debugging in IntelliJ IDEA: Set Up Claude Code and Let It Use Your Debugger | [regional-price](lessons/regional-price.md) |
| 2 | Claude Code Debugs and Fixes a Spring Boot Bug in IntelliJ IDEA | [failed-order](lessons/failed-order.md) |
| 3 | The AI Says "Fixed". Did It Really Check? See Every Step with Agent Debug Recorder | [failed-order](lessons/failed-order.md) |
| 4 | Why Does My JUnit Test Pass Alone but Fail in the Suite? Let AI Investigate | [loyalty-test](lessons/loyalty-test.md) |
| 5 | Conditional Breakpoints with AI: One Wrong Discount Among 1,000 Customers | [discount-batch](lessons/discount-batch.md) |
| 6 | Debugging a Java Race Condition: Duplicate Orders After a Retry | [duplicate-orders](lessons/duplicate-orders.md) |
| 7 | Debugging an Application You've Never Seen: Spring Petclinic with AI | [petclinic-visit-date](lessons/petclinic-visit-date.md), in the repository spring-petclinic-agentic-debugging-by-claude |
| 8 | From Failing Playwright Test to Verified Bug Fix with Claude Code | [missing-order-playwright](lessons/missing-order.md) |
| 9 | From Failing Selenium Test to Verified Bug Fix with Claude Code | [regional-price-selenium](lessons/regional-price-selenium.md) |

## Part 2: Advanced debugging scenarios

| Lesson | Title | Scenario |
|---|---|---|
| 10 | Exception Breakpoints with AI: Find the Errors Your Java Code Swallows | [transaction-import](lessons/transaction-import.md) |
| 11 | Order Confirmed, Then Rolled Back: Debugging Spring Transaction Events | [confirmation-email](lessons/confirmation-email.md) |
| 12 | Debugging Hibernate Lazy Loading and N+1 Query Problems with AI | [invoice](lessons/invoice.md), [order-history-queries](lessons/order-history-queries.md) |
| 13 | Reduce Claude Code Context Usage: IntelliJ MCP Direct Mode vs Router Mode | Measured on earlier scenarios |

## Part 3: Skills, optimization and human control

| Lesson | Title | Scenario |
|---|---|---|
| 14 | Debug Only or Debug and Fix? How to Prompt Claude Code for Debugging | [failed-order](lessons/failed-order.md) (debug and fix prompts side by side) |
| 15 | Improve AI Debugging with Custom Claude Code Skills | Earlier scenarios, with [debug-with-intellij](skills/debug-with-intellij/SKILL.md) |
| 16 | Automatically Generate Debugging Investigation Reports with Claude Code | Earlier scenarios, with [investigation-report](skills/investigation-report/SKILL.md) |
| 17 | Autonomous vs Guided AI Debugging: Take Control of Your AI Agent | [regional-price](lessons/regional-price.md) (guided and autonomous prompts), with [guided-debugging](skills/guided-debugging/SKILL.md) |
| 18 | Agentic Debugging Best Practices: Accuracy, Token Usage and Human Control | — |

## Spare scenarios

Not shown in a lesson; for practice, or as exercises. The Back Office ones run in the `backoffice` module (port 8082).

| Scenario | Technique it practises | After lesson |
|---|---|---|
| [missing-order-selenium](lessons/missing-order.md) | The missing-order problem found by the Selenium tests | 8 |
| [price-test-suite](lessons/price-test-suite.md) | A test that passes alone but fails in the full run | 4 |
| [loyalty-points-batch](lessons/loyalty-points-batch.md) | Conditional breakpoints in a batch | 5 |
| [flash-sale](lessons/flash-sale.md) | Two threads at the same breakpoint | 6 |
| [handling-fee-batch](lessons/handling-fee-batch.md) | Watching values change through a loop | 5 |
| [member-price](lessons/member-price.md) | Same family as lesson 1 | 1 |
| [supplier-stock](lessons/supplier-stock.md) | Watching a value from an outside system | 5 |
| [coupon-rejected](lessons/coupon-rejected.md) | Evaluating expressions at a breakpoint | 5 |
| [free-shipping-charged](lessons/free-shipping-charged.md) | Following a value through several services | 2 |
| [pick-request-rejected](lessons/pick-request-rejected.md) | Stepping through a request | 2 |
| [warehouse-out-of-stock](lessons/warehouse-out-of-stock.md) | Exception breakpoints | 10 |
| [membership-tier](lessons/membership-tier.md) | Configuration values at run time | 5 |
| [delivery-note-not-saved](lessons/delivery-note-not-saved.md) | Spring Data and JPA | 12 |
| [stock-after-quantity-change](lessons/stock-after-quantity-change.md) | Watching a value change | 2 |
| [order-confirmation-fails](lessons/order-confirmation-fails.md) | Spring transactions | 11 |
