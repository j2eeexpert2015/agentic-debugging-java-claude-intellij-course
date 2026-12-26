# A test that passes alone but fails in the full run

## What you see in IntelliJ IDEA

1. Open `shopflow/src/test/java/org/learningfromexperience/shopflow/loyalty/LoyaltyPointsCalculatorTest.java`
   and run it: both tests pass.
2. Run all the ShopFlow tests: in the Project tool window, select the `shopflow/src/test/java` folder and press
   **Ctrl+Shift+F10** (or right-click it and choose Run). `LoyaltyPointsCalculatorTest.earnsOnePointPerFullHundredRupees`
   fails with `expected: <72> but was: <144>`.

Nothing in `LoyaltyPointsCalculatorTest` changed between the two runs.

(The two loyalty test classes are tagged `flaky`, so the normal Maven build leaves them out and stays green.
Run them from IntelliJ IDEA.)

This runs every test in the ShopFlow module. Test classes run in the order of their fully
qualified names (set in `shopflow/src/test/resources/junit-platform.properties`), so the result is the same on every
run.

## Prompt for Claude Code

```
In the shopflow module, LoyaltyPointsCalculatorTest passes when I run it on its own, but
earnsOnePointPerFullHundredRupees fails (expected 72, was 144) when I run all the ShopFlow tests together in
IntelliJ IDEA (the folder shopflow/src/test/java).

Debug it with the IntelliJ IDEA debugger: run the tests in debug mode and find out why the same test gives a
different result in the full run. Don't modify the code.
```

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/exercises/loyalty-test-debug.txt`; `prompts/exercises/loyalty-test-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
In ShopFlow, LoyaltyPointsCalculatorTest passes when I run it on its own, but when I run all the ShopFlow tests together, earnsOnePointPerFullHundredRupees fails: expected 72 but was 144. Nothing in the test changed. Can you debug this with the IntelliJ IDEA debugger and show me why the same test gives a different result in the full run? Don't change any code.
```
