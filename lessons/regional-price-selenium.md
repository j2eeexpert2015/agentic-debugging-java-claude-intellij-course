# From failing Selenium test to verified bug fix: the West price

The regional price problem (see [regional-price.md](regional-price.md)), this time found by a browser test.

## What you see

```
mvnw.cmd -pl e2e-selenium -am verify -Pe2e-selenium -Dtest=FunctionalSeleniumTest#westShowsWestPricesAfterEast -Dsurefire.failIfNoSpecifiedTests=false
```

`FunctionalSeleniumTest.westShowsWestPricesAfterEast` **fails**: it shows the catalog for East, then for West, and
expects the Wireless Headphones at **₹3,149.00** in West, but they still show **₹2,999.00**, the East price.

In IntelliJ IDEA, tick the `e2e-selenium` profile in the Maven tool window and reload, so the module and its tests
are available. The test starts ShopFlow itself, so the test and the shop run in one Java process (see the
application's README, "How a browser test runs").

## Prompt in your own words

Also in `prompts/exercises/regional-price-selenium-debug.txt`; `prompts/exercises/regional-price-selenium-fix.txt` is the same prompt with
one sentence changed, so the agent also fixes it and shows that the test passes.

Debugging:

```
In our Selenium browser tests, FunctionalSeleniumTest.westShowsWestPricesAfterEast fails: after the catalog is shown for East, West shows the Wireless Headphones at the East price of 2,999 rupees instead of 3,149 rupees. Can you debug this with the IntelliJ IDEA debugger and show me why West shows the East price? Don't change any code.
```

Debugging, fix and verify (the agent may change code):

```
In our Selenium browser tests, FunctionalSeleniumTest.westShowsWestPricesAfterEast fails: after the catalog is shown for East, West shows the Wireless Headphones at the East price of 2,999 rupees instead of 3,149 rupees. Can you debug this with the IntelliJ IDEA debugger and show me why West shows the East price? Then fix it in ShopFlow without changing the test, and show me that the test passes afterwards.
```
