# Claude Code skills for the course

Three skills you write yourself and compare in lessons 15–17 (see [COURSE.md](../COURSE.md)). They are teaching
material: nothing installs them for you.

| Skill | What it does | Lesson |
|---|---|---|
| [debug-with-intellij](debug-with-intellij/SKILL.md) | Tells the agent to find the cause with IntelliJ IDEA's debugger and runtime evidence, not by reading code alone | 15 |
| [investigation-report](investigation-report/SKILL.md) | The agent writes an HTML report of its investigation (`template.html`) and, after a fix, a validation report (`validation-template.html`) | 16 |
| [guided-debugging](guided-debugging/SKILL.md) | Guided mode (you approve each step) or autonomous mode | 17 |

## Use a skill

1. Copy the skill's folder into the demos project, under `.claude/skills/`, for example
   `agentic-debugging-java-claude-intellij-demos\.claude\skills\debug-with-intellij\`.
2. Start a new Claude Code session in the project. `/skills` lists it.
3. To compare with a run without it, delete that folder again and start a new session.

The demos repository ignores `.claude/`, so copied skills are never committed there.

If you use Agent Debug Recorder's option to keep the agent's context small, tick the copied skill in its **Keep**
list, or Set Up switches it off. The recorder also adds its own debugging skill (`intellij-debugging`); for a fair
before/after comparison in lesson 15, run both sides with the same setup.

## A report without a skill

For lesson 16, first ask for a report in the prompt itself, by adding this sentence to a debugging prompt:

```
At the end, write an HTML investigation report with the problem, the debugger steps you actually took, the values you observed, the root cause, a suggested fix and the limitations. Keep what you observed apart from what you assume.
```

Run it twice and compare: the layout and what is included change from run to run. The `investigation-report` skill
makes the layout the same every time, but it still reports only what the agent says it did. Agent Debug Recorder's
report is made from what actually happened in IntelliJ IDEA; comparing the two is the point of lesson 16.
