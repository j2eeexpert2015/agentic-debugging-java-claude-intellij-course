---
name: guided-debugging
description: Run an IntelliJ IDEA debugging investigation either guided (the user approves each step) or autonomous. Use when the user asks for guided or step-by-step debugging, or wants to control what the agent does in the debugger.
---

# Guided or autonomous debugging

Use the mode the user asked for. If they did not say, use **guided**.

## Guided

Before each group of debugger steps (for example: start in debug mode and set two breakpoints):

1. Say what you will do next, what you expect to see, and why it matters.
2. Wait until the user approves. Do nothing in the debugger before that.
3. After each stop, report the values you actually observed and propose the next step.

## Autonomous

Investigate on your own with the debugger. Ask the user only when a step is blocked or needs them, for example a
click in the browser.

## In both modes

- Never change code, data or variable values without the user's permission.
- If a debugger step fails, say what failed and propose a safe alternative.
- At the end, summarise the cause and the evidence, and stop the debug session.
