# Scenarios

Each scenario of the course is one problem in the demo applications (repository `agentic-debugging-java-claude-intellij-demos`). This page describes what you
see, not why it happens: finding the cause is the exercise.

Before each scenario, click **Reset demo data** in ShopFlow (or call `POST http://localhost:8080/api/demo/reset`)
so the shop is in its known starting state.

Right after a start, ShopFlow already accepts requests while it is still loading the demo data. Scripts and
agents should first poll `GET http://localhost:8080/api/demo/ready`, with a time limit, until it returns `200`.
Until then a reset is refused with `503`.

| Scenario | Application | What you see | Page |
|---|---|---|---|
| failed-order | ShopFlow | A checkout fails because an item is out of stock, yet the order appears in My Orders as Placed and the stock of the other items goes down | [failed-order.md](lessons/failed-order.md) |
| regional-price | ShopFlow | The West price of a product shows the East price (or the other way round), depending on which region was looked at first | [regional-price.md](lessons/regional-price.md) |
| regional-price-selenium | ShopFlow browser tests | The Selenium test `westShowsWestPricesAfterEast` fails: West shows the East price | [regional-price-selenium.md](lessons/regional-price-selenium.md) |
| loyalty-test | ShopFlow tests | `LoyaltyPointsCalculatorTest` passes on its own but fails in the full test run (expected 72, was 144) | [loyalty-test.md](lessons/loyalty-test.md) |
| discount-batch | Debugging Lab: discount batch | Of 1,000 customers, Gold customer CUST-0427 (7 years) gets 2% instead of 17% | [discount-batch.md](lessons/discount-batch.md) |
| transaction-import | Debugging Lab: transaction import | 200 transactions read, 199 imported, 0 rejected, and no error | [transaction-import.md](lessons/transaction-import.md) |
| invoice | ShopFlow | My Orders shows the orders correctly, but downloading an invoice fails with HTTP 500 | [invoice.md](lessons/invoice.md) |
| confirmation-email | ShopFlow | A Buy now payment is declined and no order is created, but the customer gets an "order confirmed" email | [confirmation-email.md](lessons/confirmation-email.md) |
| order-history-queries | ShopFlow | My Orders runs a long list of SQL statements for a customer with many orders | [order-history-queries.md](lessons/order-history-queries.md) |
| duplicate-orders | ShopFlow | A large checkout that is retried creates the same order twice | [duplicate-orders.md](lessons/duplicate-orders.md) |
| missing-order-playwright, missing-order-selenium | ShopFlow browser tests | The test `cartOrderAppearsInMyOrdersForAsha` fails: Asha's new order is missing from My Orders, while the same test for Ravi passes | [missing-order.md](lessons/missing-order.md) |
| loyalty-points-batch | Debugging Lab: loyalty points batch | Members 128 and 245 get 0 points and 0 purchases, although the sales file has purchases for them; member 127 is right | [loyalty-points-batch.md](lessons/loyalty-points-batch.md) |
| flash-sale | Debugging Lab: flash sale | One unit on sale, two buyers at once: both are confirmed and the stock ends at -1 | [flash-sale.md](lessons/flash-sale.md) |
| handling-fee-batch | Debugging Lab: handling fee batch | Every order shows 3,559 rupees after the 49-rupee handling fee, whatever its own amount | [handling-fee-batch.md](lessons/handling-fee-batch.md) |
| price-test-suite | Debugging Lab tests | `PriceCalculatorTest` passes on its own but fails in the full test run (expected 1200.00, was 960.00) | [price-test-suite.md](lessons/price-test-suite.md) |
| member-price | ShopFlow Back Office | After Asha (member) looks up the headphones, Ravi (not a member) gets her member price of 2,699.10 | [member-price.md](lessons/member-price.md) |
| supplier-stock | ShopFlow Back Office | The supplier reports 1,200 Smart Watches; the Back Office reads 1 and says 5 can't be delivered | [supplier-stock.md](lessons/supplier-stock.md) |
| coupon-rejected | ShopFlow Back Office | WELCOME100 (from 500 rupees) is refused for a cart of exactly 500.00 | [coupon-rejected.md](lessons/coupon-rejected.md) |
| free-shipping-charged | ShopFlow Back Office | Goods worth 600 with a 20% discount are charged 50 for delivery, although delivery is free from 500 | [free-shipping-charged.md](lessons/free-shipping-charged.md) |
| pick-request-rejected | ShopFlow Back Office | A pick request for the valid product code SKU-208 gets HTTP 400, Unknown product code | [pick-request-rejected.md](lessons/pick-request-rejected.md) |
| warehouse-out-of-stock | ShopFlow Back Office | 5 units of SKU-311 are out of stock although the warehouse holds 1,200; no error in the log | [warehouse-out-of-stock.md](lessons/warehouse-out-of-stock.md) |
| membership-tier | ShopFlow Back Office | Member M-1001 has 1,000 points but is SILVER instead of GOLD | [membership-tier.md](lessons/membership-tier.md) |
| delivery-note-not-saved | ShopFlow Back Office | A new delivery note is shown in the answer, but the order keeps its old note | [delivery-note-not-saved.md](lessons/delivery-note-not-saved.md) |
| stock-after-quantity-change | ShopFlow Back Office | Changing an order from 2 to 3 units takes 3 units out of stock instead of 1 | [stock-after-quantity-change.md](lessons/stock-after-quantity-change.md) |
| order-confirmation-fails | ShopFlow Back Office | Confirming ORD-1003 fails with HTTP 500 and the order stays unconfirmed, although the audit error is caught | [order-confirmation-fails.md](lessons/order-confirmation-fails.md) |
| petclinic-visit-date | Spring Petclinic (separate repository) | A visit booked for tomorrow is listed with today's date | [petclinic-visit-date.md](lessons/petclinic-visit-date.md) |

[COURSE.md](COURSE.md) says which lesson uses each scenario.

More scenarios are added as the course grows.

## Demo data after a reset

**Customers**

| ID | Name | Email | Past orders | Saved card limit (Buy now) |
|---|---|---|---|---|
| C-1001 | Asha Verma | asha@example.com | 40 | ₹1,00,000 |
| C-1002 | Ravi Kumar | ravi@example.com | 1 | ₹4,000 |

**Products** (list prices; regional prices add the region's surcharge)

| ID | Name | List price | Stock |
|---|---|---|---|
| P-HEADPHONES | Wireless Headphones | ₹2,999.00 | 1 |
| P-WATCH | Smart Watch | ₹4,499.00 | 12 |
| P-BACKPACK | Laptop Backpack | ₹1,299.00 | 25 |
| P-KEYBOARD | Mechanical Keyboard | ₹3,199.00 | 8 |
| P-MOUSE | Ergonomic Mouse | ₹899.00 | 40 |
| P-HUB | USB-C Hub | ₹1,599.00 | 3 |
| P-SPEAKER | Bluetooth Speaker | ₹2,499.00 | 15 |
| P-WEBCAM | Full HD Webcam | ₹2,199.00 | 6 |

**Delivery regions**

| Region | Surcharge on the list price |
|---|---|
| North | 0% |
| South | 3% |
| East | 0% |
| West | 5% |

**Other rules**

- Cart orders are paid on delivery. **Buy now** charges the customer's saved card at once.
- Orders above ₹15,000 are reviewed by the risk provider, which takes about 3 seconds.
- Customers earn one loyalty point per full ₹100 of an order.
- Emails the shop sends appear under **Notifications**.

## Debugging Lab

Plain Java programs without a server. Run them in IntelliJ IDEA from their main class, or from a terminal:

| Program | Main class | Terminal (Windows) | Data |
|---|---|---|---|
| Discount batch | `DiscountBatchApplication` | `mvnw.cmd -q -pl debugging-lab exec:java -Dexec.mainClass=org.learningfromexperience.debugginglab.discountbatch.DiscountBatchApplication` | `debugging-lab/src/main/resources/discountbatch/customers.csv` (1,000 customers) |
| Transaction import | `TransactionImportApplication` | `mvnw.cmd -q -pl debugging-lab exec:java -Dexec.mainClass=org.learningfromexperience.debugginglab.transactionimport.TransactionImportApplication` | `debugging-lab/src/main/resources/transactionimport/transactions.csv` (200 transactions) |
| Loyalty points batch | `PointsBatchApplication` | `mvnw.cmd -q -pl debugging-lab exec:java -Dexec.mainClass=org.learningfromexperience.debugginglab.loyaltypoints.PointsBatchApplication` | `debugging-lab/src/main/resources/loyaltypoints/accounts.csv` (300 members), `purchases.csv` |
| Flash sale | `FlashSaleApplication` | `mvnw.cmd -q -pl debugging-lab exec:java -Dexec.mainClass=org.learningfromexperience.debugginglab.flashsale.FlashSaleApplication` | none (1 Smart Watch, 2 buyers) |
| Handling fee batch | `HandlingFeeBatchApplication` | `mvnw.cmd -q -pl debugging-lab exec:java -Dexec.mainClass=org.learningfromexperience.debugginglab.feebatch.HandlingFeeBatchApplication` | `debugging-lab/src/main/resources/feebatch/orders.csv` (40 orders) |

Loyalty points: one point per full 100 rupees spent in the month. Handling fee: 49 rupees per order.

Discount rules: Gold 15%, Silver 10%, Bronze 5%, no tier 0%; plus 2% for customers with 5 or more years.

## ShopFlow Back Office

A second Spring Boot application for the shop's staff, in the module `backoffice`: run `BackOfficeApplication`,
or `mvnw.cmd -pl backoffice spring-boot:run`, then http://localhost:8082. Each card on its page calls one endpoint and
shows the answer. Before each scenario, click **Reset demo data** (or `POST http://localhost:8082/api/demo/reset`).

| Card | Method and path | Demo data and rules |
|---|---|---|
| Customer price | `GET /api/prices/{productId}?customer=C-1001` | C-1001 Asha Verma is a ShopFlow Plus member (10% off); C-1002 Ravi Kumar is not |
| Supplier stock | `GET /api/supplier-stock/{productId}?quantity=5` | Supplier Rhein Elektronik GmbH: P-WATCH, P-HEADPHONES |
| Coupon | `GET /api/coupons/{code}/check?cartTotal=500.00` | WELCOME100: 100 off from 500; FESTIVE250: 250 off from 2,000 |
| Shipping quote | `POST /api/quotes` `{"unitPrice":300.00,"quantity":2,"discountPercent":20}` | Free delivery when the goods are worth 500 or more at list price, before discounts; otherwise 50 |
| Pick request | `POST /api/pick-requests` `{"productCode":"SKU-208","quantity":1}` | Product codes: `SKU-` and three digits |
| Warehouse stock order | `POST /api/stock-orders` `{"productCode":"SKU-311","quantity":5}` | The warehouse holds 85 of SKU-310 and 1,200 of SKU-311 |
| Membership tier | `GET /api/members/{memberId}/tier` | Bronze from 0 points, Silver from 500, Gold from 1,000; M-1001 has 1,000, M-1002 750, M-1003 200 |
| Order: delivery note | `PUT /api/orders/{orderId}/delivery-note` `{"deliveryNote":"..."}`, `GET /api/orders/{orderId}` | ORD-1001 (Asha, 1 × SKU-310, "Leave with the security desk") |
| Order: quantity | `PUT /api/orders/{orderId}/quantity` `{"quantity":3}`, `GET /api/stock/SKU-208` | ORD-1002 (Ravi, 2 × SKU-208); 10 more SKU-208 in stock |
| Order: confirm | `POST /api/orders/{orderId}/confirm` | ORD-1003 (Asha, 1 × SKU-208), not confirmed; the audit service is not reachable |

`GET /api/demo/ready` returns `200` once the demo data is loaded.

## ShopFlow API

| Method and path | What it does |
|---|---|
| `GET /api/products?region=WEST` | Catalog with prices for a delivery region (default `NORTH`) and stock |
| `GET /api/regions` | Delivery regions |
| `GET /api/customers` | Customers |
| `POST /api/orders` | Cart checkout. Optional header `Idempotency-Key`. Body: `{"customerId":"C-1002","region":"NORTH","items":[{"productId":"P-BACKPACK","quantity":1}]}` |
| `POST /api/orders/buy-now` | Buy one product and pay with the saved card. Body: `{"customerId":"C-1002","productId":"P-WATCH","quantity":1,"region":"NORTH"}` |
| `GET /api/customers/{customerId}/orders` | A customer's orders, newest first, with loyalty points |
| `GET /api/orders/{orderId}/invoice` | Printable HTML invoice |
| `GET /api/customers/{customerId}/notifications` | Emails sent to a customer, newest first |
| `GET /api/demo/ready` | `200` `{"status":"READY"}` once the demo data loaded at start-up is committed, `503` `{"status":"INITIALIZING"}` before that |
| `POST /api/demo/reset` | Puts the demo data back to its starting state. Resets run one at a time; `503` while the start-up load is not committed |
