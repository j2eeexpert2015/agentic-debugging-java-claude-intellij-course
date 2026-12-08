---
name: debug-with-intellij
description: Investigate a Java bug with IntelliJ IDEA's debugger and runtime evidence, not by reading code alone. Use when the user asks to debug, investigate or find the cause of a problem in a Java project open in IntelliJ IDEA.
---

# Debug with IntelliJ IDEA

Find the cause from what the program actually does at run time.

1. **Symptom.** Restate the symptom in one sentence: what happens, and what should happen instead.
2. **How to reproduce.** Find the run configuration, main class or test that shows the problem. If the application
   is already running, use it; never start a second copy on the same port.
3. **Hypotheses.** Read only the code you need to form one or two hypotheses about where it goes wrong.
4. **Test them in the debugger.** Use IntelliJ IDEA's debugger tools: start in debug mode, set a few targeted
   breakpoints (conditional ones when a loop or batch passes the same line many times), reproduce, and inspect the
   stack frames and values where it stops. Step only as far as you need.
5. **Keep evidence apart from guesses.** Note what you observed (breakpoint hits, values, the call stack) separately
   from what you assume. Never report a breakpoint hit or a value you did not observe.
6. **When something is blocked.** If a debugger tool fails or times out, say so and try a safe alternative. If a
   step needs the user (a click in the browser), say exactly what to do and wait.
7. **Don't change anything unasked.** Do not change source, tests, data or variable values unless the user asked
   for a fix.
8. **Finish.** Stop the debug session and any application you started. Report the cause, the evidence that proves
   it, and a proposed fix.

If the user asked for a fix: make the smallest change that removes the cause, then show that it works by running
the same reproduction and the existing tests. Never weaken or change a test's assertion to make it pass.
