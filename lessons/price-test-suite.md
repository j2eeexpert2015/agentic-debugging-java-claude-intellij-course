# A price test that passes alone but fails in the full run

## What you see in IntelliJ IDEA

1. Open `debugging-lab/src/test/java/org/learningfromexperience/debugginglab/promotions/PriceCalculatorTest.java`
   and run it: both tests pass.
2. Run all the Debugging Lab tests: in the Project tool window, select the `debugging-lab/src/test/java` folder and
   press **Ctrl+Shift+F10** (or right-click it and choose Run). `PriceCalculatorTest.customersPayTheListPrice` fails with
   `expected: <1200.00> but was: <960.00>`, and `membersGetFivePercentOff` fails too.

Nothing in `PriceCalculatorTest` changed between the two runs.

(The promotion test classes are tagged `flaky`, so the normal Maven build leaves them out and stays green. Run them
from IntelliJ IDEA. Test classes run in the order of their fully qualified names, set in
`debugging-lab/src/test/resources/junit-platform.properties`, so the result is the same on every run.)

## Prompt in your own words

The same problem, described the way a developer would. The agent works out the rest from the project.
The prompt is also in `prompts/lessons/price-test-suite-debug.txt`; `prompts/lessons/price-test-suite-fix.txt` is the same prompt with one sentence
changed, so the agent also fixes the problem and shows that it works.

```
In the debugging-lab module, PriceCalculatorTest passes when I run it on its own, but when I run all the tests in debugging-lab/src/test/java together in IntelliJ IDEA, customersPayTheListPrice fails: expected 1200.00 but was 960.00. Nothing in the test changed. Can you debug this with the IntelliJ IDEA debugger and show me why the same test gives a different result in the full run? Don't change any code.
```
