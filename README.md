# Agentic Debugging in Java with Claude Code & IntelliJ IDEA: course material

The lesson material for the course **Agentic Debugging in Java with Claude Code & IntelliJ IDEA** by Learning From
Experience: what you see in each scenario, the prompts for Claude Code, and the intended fixes.

The applications are in the separate repository
[agentic-debugging-java-claude-intellij-demos](https://github.com/j2eeexpert2015/agentic-debugging-java-claude-intellij-demos).
They are kept apart on purpose: Claude Code works inside the application's folder, and it must not find the lessons,
the prompts or the answers there. The Spring Petclinic scenario uses its own repository,
`spring-petclinic-agentic-debugging-by-claude`.

## What's inside

| Folder or file | What it is |
|---|---|
| [COURSE.md](COURSE.md) | The lessons in order, and the scenario each one uses |
| [SCENARIOS.md](SCENARIOS.md) | All scenarios at a glance, the demo data and the ShopFlow API |
| `lessons/` | One page per scenario: what you see, and the prompt for Claude Code (detailed, and in your own words) |
| `prompts/` | The prompts in your own words, one per file: `<scenario>-debug.txt` to debug only, `<scenario>-fix.txt` to debug, fix and show that it works (the agent may change code) |
| `skills/` | Three Claude Code skills you add yourself in lessons 15–17: debugging with the debugger, an investigation report, guided debugging ([skills/README.md](skills/README.md)) |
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

## Licence

[Apache License 2.0](LICENSE)
