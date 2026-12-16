# Instructor notes

The fixes for every scenario. The application (`agentic-debugging-java-claude-intellij-demos`) has the problems;
students work there. The fixed files in this folder are under the application's paths, for comparing with the
agent's answer. Never copy them into the application before a run.

What to expect:

| Check | The application as it is | With the fixes copied in |
|---|---|---|
| `check-scenarios.cmd` (course prep kit) | All pass (every problem reproduces) | **Fail**: each check confirms a problem that no longer exists |
| `check-scenarios.cmd browser` (course prep kit; tests tagged `lesson-symptoms`) | Fail | Pass |
| Browser tests `cartOrderAppearsInMyOrdersForAsha` (missing order) and `westShowsWestPricesAfterEast` (regional price, Selenium) | Fail | Pass |
| Other browser tests | Pass | Pass |
| `CampaignServiceTest` + `LoyaltyPointsCalculatorTest` in IntelliJ (all ShopFlow tests: run the folder `shopflow/src/test/java`) | `LoyaltyPointsCalculatorTest` fails | Pass |

## Scenario by scenario

The headings are the scenario names, as in `prompts/` and `lessons/`. [COURSE.md](../COURSE.md) says which lesson uses each.

### failed-order: the order failed, but it's in My Orders

- **Symptom:** checkout fails for stock, yet the order is Placed and the other items' stock went down.
- **Root cause:** `OrderService.placeOrder()` has no transaction and calls `this.saveOrderAndReserveStock()`, which is
  `@Transactional`. A call through `this` bypasses the Spring proxy, so no transaction starts: the order save and each
  stock reservation commit on their own before the missing stock is detected.
- **Debugger evidence:** pause in `saveOrderAndReserveStock`: the call stack has no `TransactionInterceptor`;
  `TransactionSynchronizationManager.isActualTransactionActive()` evaluates to `false`.
- **Fix:** `checkout/CheckoutTransaction.placeOrder()` (new bean, `@Transactional`) does the whole checkout;
  `OrderService` calls it through the proxy.
- **Other correct fixes the agent may choose:** `@Transactional` on the public `placeOrder` method(s) that callers
  reach through the proxy (and none needed on `saveOrderAndReserveStock`). Rehearsal runs (16 Dec 2026) did both
  variants: one run annotated only `placeOrder(PlaceOrderRequest, String)`, another annotated both `placeOrder` methods.
- **Exercise "is every way in covered?":** `placeOrder(PlaceOrderRequest)` calls `this.placeOrder(request, null)`.
  If only the two-argument method carries `@Transactional`, a call to the one-argument method goes through the proxy
  without a transaction (that method has none) and then reaches the annotated method through `this`: the bug is back
  for that entry point. The application itself calls only the two-argument method today, so the browser cannot show
  it; a test can. Call `orderService.placeOrder(request)` with Ravi's cart in a `@SpringBootTest` after
  `demoDataService.reset()`, expect `InsufficientStockException`, and assert that the order count and the backpack
  stock are unchanged: it fails with the one-method fix and passes when both methods (or a separate bean) start the
  transaction.
- **Checking the fix with the debugger:** use a non-suspending breakpoint (Suspend off, "Evaluate and log") at the
  stock check in `InventoryService.reserve`, and check out from the browser. A suspending breakpoint makes the page
  abort after 2.5 s and retry with the same Idempotency-Key. `TransactionSynchronizationManager.getCurrentTransactionName()`
  logs `…InventoryService.reserve` before the fix and the checkout method after it; the short class name does not
  evaluate, use the full name.

### regional-price and regional-price-selenium: the West price is wrong

- **Symptom:** a region shows the prices of the region looked at first.
- **Root cause:** `PriceKey.equals()` and `hashCode()` use only `productId`. The `@Cacheable` price cache treats
  (headphones, EAST) and (headphones, WEST) as the same key.
- **Debugger evidence:** a breakpoint inside `PricingService.priceFor` is not hit for the second region; evaluating
  `new PriceKey("P-HEADPHONES", Region.EAST).equals(new PriceKey("P-HEADPHONES", Region.WEST))` gives `true`.
- **Fix:** `pricing/PriceKey.java`: `equals` and `hashCode` include `region`.
- **Verification (Selenium):** `FunctionalSeleniumTest.westShowsWestPricesAfterEast` passes.

### loyalty-test: a test that passes alone but fails in the full run

- **Symptom:** `LoyaltyPointsCalculatorTest` expects 72 points and gets 144, only in the full run.
- **Root cause:** `CampaignServiceTest` starts a "Double points weekend" campaign on the shared `CampaignService`
  singleton (Spring caches the test application context between test classes) and never ends it. Test classes run
  in class-name order (`junit-platform.properties`), so it always runs just before the calculator test.
- **Debugger evidence:** in the failing test, `campaignService.pointsMultiplier()` is 2 and `activeCampaign()` is
  "Double points weekend"; a breakpoint in `CampaignService.startCampaign` shows who set it.
- **Fix:** `CampaignServiceTest` ends the campaign in `@AfterEach`.

### discount-batch: one wrong discount among 1,000 customers

- **Symptom:** Gold customer CUST-0427 (7 years) gets 2% instead of 17%.
- **Root cause:** in `customers.csv`, CUST-0427's tier is `GOLD` followed by a non-breaking space (U+00A0).
  `DiscountCalculator` calls `tier.trim()`, but `trim()` (and `strip()`) don't remove U+00A0, so the `switch`
  falls to `default -> 0`.
- **Debugger evidence:** conditional breakpoint in `DiscountCalculator.calculate` on
  `customer.customerId().equals("CUST-0427")`; `customer.tier().length()` is 5, `(int) customer.tier().charAt(4)`
  is 160.
- **Fix:** `CustomerFileReader.normaliseTier()` replaces U+00A0 with a space, then strips and upper-cases.

### transaction-import: one transaction disappears without an error

- **Symptom:** read 200, imported 199, rejected 0.
- **Root cause:** `TXN-0116` is dated 2026-02-29, which does not exist (2026 is not a leap year).
  `LocalDate.parse` throws `DateTimeParseException`; `TransactionParser` catches it, logs at FINE (not shown) and
  returns empty; `TransactionImporter` skips empty results without counting them.
- **Debugger evidence:** exception breakpoint on `java.time.format.DateTimeParseException` (caught exceptions on):
  it stops in `TransactionParser.parse` with `line` = the TXN-0116 row.
- **Fix:** the importer counts unparseable lines as rejected; the parser logs them as warnings. Result: read 200,
  imported 199, rejected 1, with a warning naming the line.

### invoice: the invoice download fails

- **Symptom:** HTTP 500 on any invoice; My Orders works.
- **Root cause:** `InvoiceService.orderForInvoice` loads the order in a read-only transaction; `InvoiceRenderer`
  then reads `order.getLines()` after that transaction has closed (open-in-view is off):
  `LazyInitializationException`.
- **Debugger evidence:** exception breakpoint on `org.hibernate.LazyInitializationException`: it stops in
  `InvoiceRenderer.render`; the stack shows no transaction around the call.
- **Fix:** `OrderRepository.findForInvoice` fetches customer, lines and products in one query.

### confirmation-email: "order confirmed" email for an order that doesn't exist

- **Symptom:** a declined Buy now creates no order, but the confirmation email was sent.
- **Root cause:** `OrderConfirmationEmailer` uses `@EventListener`, which runs immediately when the event is
  published, inside the transaction and before the payment. The payment then fails and the transaction rolls back,
  but the email has already gone.
- **Debugger evidence:** breakpoints in `OrderConfirmationEmailer.onOrderPlaced` and `PaymentService.charge`: the
  email breakpoint is hit first, with an active transaction.
- **Fix:** `@TransactionalEventListener(phase = AFTER_COMMIT)`.

### order-history-queries: My Orders runs too many SQL queries

- **Symptom:** about 49 select statements for Asha's 40 orders (1 + 40 + 8).
- **Root cause:** `OrderHistoryService` loads the orders, then each order's lazy `lines` and each line's lazy
  `product` one by one (N+1).
- **Debugger evidence:** a breakpoint in `toView` with the SQL log open: every iteration adds a select for that
  order's lines.
- **Fix:** two queries: the ids of the 40 most recent orders, then those orders with lines and products
  (`@EntityGraph`).

### duplicate-orders: one checkout, two orders

- **Symptom:** a large checkout that the browser retries creates the same order twice.
- **Root cause:** `OrderService` checks the Idempotency-Key at the start but only stores it after the 3-second risk
  review and the save. A retry that arrives in that window does not find the key.
- **Debugger evidence:** breakpoint on `checkoutRequests.orderFor(...)`: both requests pass it with an empty result.
- **Fix:** `CheckoutRequestRegistry.claim()` claims the key atomically (`putIfAbsent`) before any work; a retry
  waits for the first checkout and returns its order.

### petclinic-visit-date: debug an application you have never seen (Spring Petclinic)

Separate repository (a copy of Spring Petclinic, port 8081). The problem is not marked anywhere in it.

- **Symptom:** a visit booked for tomorrow is listed with today's date on the owner page.
- **Root cause:** `owner/VisitDateConverter` (a JPA `AttributeConverter` on `Visit.date`) "stores visit dates in UTC":
  it takes the start of the booked day in the clinic's zone (Asia/Kolkata, UTC+5:30), converts that instant to
  UTC and keeps the UTC date, which is the previous day. Reading converts back without any zone, so the shift
  stays. It happens in every time zone, because the clinic zone is fixed.
- **Debugger evidence:** breakpoint in `VisitController.processNewVisitForm`: `visit.getDate()` is tomorrow;
  breakpoint in `VisitDateConverter.convertToDatabaseColumn`: `visitDate` is tomorrow, `utcDate` is today.
- **Fix:** a date without a time has no time zone: store it as it is (`return Date.valueOf(visitDate);`), or remove
  the converter.

### missing-order-playwright and missing-order-selenium: Asha's new order is missing from My Orders

- **Symptom:** the browser test `cartOrderAppearsInMyOrdersForAsha` fails; the same test for Ravi passes.
- **Root cause:** `OrderRepository.findTop40ByCustomerIdOrderByCreatedAt` sorts ascending, so it returns the 40
  *oldest* orders. Asha has exactly 40 older orders, so her new one is cut off; Ravi has 1, so his fits.
- **Debugger evidence:** breakpoint in `OrderHistoryService.ordersOf`: the repository returns 40 orders and the
  newest id is not among them.
- **Fix:** newest first (`order by createdAt desc`), together with the order-history-queries fix.
- **Verification:** rerun the `checkout` browser tests: both pass.

### loyalty-points-batch: a member gets no loyalty points

- **Symptom:** members 128 and 245 get 0 purchases and 0 points; members up to 127 are right.
- **Root cause:** `Account.customerId` and `Purchase.customerId` are `Long` objects, and
  `PointsCalculator.statementFor` compares them with `==`. `Long.valueOf` returns cached objects only from -128 to 127,
  so from 128 on the two ids are different objects and never match.
- **Debugger evidence:** conditional breakpoint in `statementFor` on `account.customerId() == 128L`: for the matching
  purchase, `purchase.customerId().equals(account.customerId())` is `true` but `purchase.customerId() ==
  account.customerId()` is `false`; the object ids of the two `Long` values differ (for 127 they are the same).
- **Fix:** `PointsCalculator`: compare with `equals()`.

### flash-sale: the last unit is sold twice

- **Symptom:** two buyers, one unit: both confirmed, stock -1.
- **Root cause:** `FlashSaleCounter.buy` checks `unitsLeft`, then calls the payment provider (about 300 ms), and only
  then takes the unit. Both threads pass the check before either takes the unit (check-then-act). `unitsLeft` is an
  `AtomicInteger`, so each step is safe on its own, but the check and the decrement are two separate steps.
- **Debugger evidence:** breakpoint on the `payments.authorise` line with suspend policy *Thread*: both checkout
  threads stop there, each having seen `unitsLeft` = 1.
- **Fix:** reserve the unit in one atomic step before the payment (`getAndUpdate`), and give it back if the payment
  fails.

### handling-fee-batch: every order shows the same amount

- **Symptom:** every order shows 3,559.00 (the last order's 1,599 plus 40 × 49).
- **Root cause:** `OrderLineParser` keeps one `Amount` and gives the same object to every order; `set()` overwrites it
  for each line, and `HandlingFeeBatch` adds the fee 40 times to that one object.
- **Debugger evidence:** in `HandlingFeeBatch.applyFees`, the `amount` of the first and second order has the same
  object id; after one iteration both orders' amounts changed.
- **Fix:** `OrderLineParser.parse` creates a new `Amount` for every order.

### price-test-suite: a price test that passes alone but fails in the full run

- **Symptom:** `PriceCalculatorTest` expects 1200.00 and gets 960.00, only in the full run.
- **Root cause:** `PromotionRegistry` keeps the active promotions in a static map. `FestivePromotionTest` starts
  DIWALI20 (20% off) and never ends it; it runs first (class-name order), so `PriceCalculatorTest` sees the promotion.
- **Debugger evidence:** in the failing test, `PromotionRegistry.bestRate()` is 0.20 and the static `ACTIVE` map
  holds DIWALI20; a breakpoint in `PromotionRegistry.activate` shows `FestivePromotionTest` in the call stack.
- **Fix:** `FestivePromotionTest` ends its promotions in `@AfterEach`.

## ShopFlow Back Office (module `backoffice`, port 8082)

### member-price: another customer's price

- **Symptom:** after Asha (member) looks up the headphones, Ravi (not a member) gets 2,699.10; the other way round,
  Asha gets 2,999.00.
- **Root cause:** `MemberPriceService.priceFor(productId, customerId)` is `@Cacheable` with `key = "#productId"`. The
  price depends on the customer, but the cache key doesn't, so the first customer's price is served to everyone.
- **Debugger evidence:** a breakpoint in `priceFor` is hit for the first customer only; for the second, the call
  returns without entering the method.
- **Fix:** the key includes the customer (`#productId + ':' + #customerId`).

### supplier-stock: the supplier has 1,200, the Back Office reads 1

- **Symptom:** `available` 1, `reported` "1,200", `canDeliver` false for 5 watches.
- **Root cause:** `SupplierStockService.parseQuantity` parses with the supplier's locale (`supplier.locale=de-DE`). In
  German, the comma is the decimal separator, so the integer parser stops at the comma and reads "1,200" as 1. The
  supplier's API writes numbers in English format.
- **Debugger evidence:** evaluate `NumberFormat.getIntegerInstance(supplier.locale()).parse("1,200")` → 1, and with
  `Locale.US` → 1200.
- **Fix:** parse the API's quantities with `Locale.US`.

### coupon-rejected: a coupon is refused at exactly the minimum

- **Symptom:** WELCOME100 refused for 500.00, accepted for 500.01.
- **Root cause:** `CouponService.check` tests `compareTo(...) > 0 || equals(...)`. The minimum is bound from
  `500.0` (scale 1) and the cart total is `500.00` (scale 2): `BigDecimal.equals` compares the scale too.
- **Debugger evidence:** at the check, `cartTotal.equals(coupon.minimumOrder())` is false and
  `cartTotal.compareTo(coupon.minimumOrder())` is 0; `scale()` is 2 and 1.
- **Fix:** `compareTo(...) >= 0`.

### free-shipping-charged: free delivery, but 50 rupees charged

- **Symptom:** goods 600.00, 20% off, delivery 50.00.
- **Root cause:** `QuoteService.quote` passes the amount after the discount (480.00) to `ShippingService.chargeFor`;
  the promise is about the goods at list price, before discounts.
- **Debugger evidence:** breakpoint in `ShippingService.chargeFor`: `amount` is 480.00, not 600.00.
- **Fix:** `shipping.chargeFor(goods)`.

### pick-request-rejected: a valid product code is rejected

- **Symptom:** SKU-208 → HTTP 400, "Unknown product code".
- **Root cause:** `ProductCodeNormalizer` removes hyphens, but `ProductCodeValidator` expects `SKU-` and three digits.
- **Debugger evidence:** in `FulfilmentService.accept`, `productCode` is `SKU208` after `normalize`.
- **Fix:** the normalizer turns separators into the hyphen instead of removing it.

### warehouse-out-of-stock: out of stock, although the warehouse has 1,200

- **Symptom:** 409 for 5 × SKU-311; SKU-310 works; nothing in the log.
- **Root cause:** the warehouse wrote SKU-311's `updatedAt` as `2026-12-07 04:10:00` (no `T`, no `Z`).
  `Instant.parse` throws `DateTimeParseException`; `WarehouseClient.stockFor` catches every `RuntimeException`,
  logs at debug level (not shown) and returns 0 units.
- **Debugger evidence:** exception breakpoint on `DateTimeParseException` (caught exceptions on): it stops in
  `WarehouseResponseParser.parse` for SKU-311.
- **Fix:** the parser also reads the warehouse's other date format; the client logs a failure as a warning.

### membership-tier: 1,000 points, but still Silver

- **Symptom:** M-1001, 1,000 points, SILVER.
- **Root cause:** `TierPolicy.tierFor` returns the first tier whose minimum is reached, in the order of
  `application.properties`: SILVER (500), GOLD (1,000), BRONZE (0). 1,000 ≥ 500 matches SILVER first.
- **Debugger evidence:** in `tierFor`, `properties.tiers()` lists SILVER, GOLD, BRONZE; the loop returns on its first
  pass.
- **Fix:** check the tiers highest first (sorted by minimum points), whatever the configured order.

### delivery-note-not-saved: a delivery note that doesn't stay

- **Symptom:** the answer shows the new note; the order keeps the old one.
- **Root cause:** `OrderAdminService.updateDeliveryNote` validates the note and builds the answer from it, but never
  calls `order.setDeliveryNote(...)`; `orders.save(order)` saves the unchanged entity.
- **Debugger evidence:** at `orders.save(order)`, `order.deliveryNote` is still the old note while `acceptedNote` holds
  the new one; the SQL log shows no `update`.
- **Fix:** set the note on the order (and return `OrderView.of(order)`).

### stock-after-quantity-change: one more unit, three units gone

- **Symptom:** ORD-1002 from 2 to 3: SKU-208 stock 10 → 7 instead of 9.
- **Root cause:** `StockService.adjustForQuantityChange` subtracts the new quantity; the old quantity was already taken
  out of stock when the order was placed, so only the difference should change it.
- **Debugger evidence:** in `adjustForQuantityChange`, `oldQuantity` 2, `newQuantity` 3, `item.available` 10 → 7.
- **Fix:** `available - (newQuantity - oldQuantity)`.

### order-confirmation-fails: confirming an order fails, and nothing is saved

- **Symptom:** HTTP 500 for ORD-1003, `confirmed` stays false; the log says it was confirmed without an audit entry.
- **Root cause:** `AuditService` is `@Transactional` (REQUIRED), so it joins the confirmation's transaction. Its
  `AuditUnavailableException` passes through its transactional proxy, which marks the shared transaction
  rollback-only. `OrderAdminService.confirm` catches the exception, but at its commit Spring finds the transaction
  rollback-only and throws `UnexpectedRollbackException`.
- **Debugger evidence:** after the catch, `TransactionAspectSupport.currentTransactionStatus().isRollbackOnly()` is
  true; an exception breakpoint on `UnexpectedRollbackException` stops at the commit.
- **Fix:** `AuditService` runs in its own transaction (`Propagation.REQUIRES_NEW`).

