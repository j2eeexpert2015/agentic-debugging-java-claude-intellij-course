---
name: investigation-report
description: Write an HTML investigation report after an IntelliJ IDEA debugging session, and a separate validation report after a fix. Use when the user asks for a debugging report, an investigation report or a fix validation report.
---

# Investigation report

After the investigation, write a standalone HTML report.

1. Use `template.html` in this skill's folder as the layout. Replace each `{{...}}` placeholder and keep the
   sections; the timeline gets one `<tr>` per step, with three `<td>` cells.
2. Save it in `agent-reports/` in the project, named `investigation-<yyyyMMdd-HHmmss>.html`.
3. Fill in:
   - **Problem and how it was reproduced:** the symptom, and the run configuration, test or request used.
   - **Timeline:** one row per debugger step you actually took (start, breakpoint set, breakpoint hit, value
     inspected, expression evaluated, step), with what you observed.
   - **Root cause and suggested fix:** the conclusion, and which observations prove it.
   - **Limitations:** what you could not observe or check.
4. Write only what happened. Mark missing evidence as missing. Never invent times, order of steps or values.
5. Escape `<`, `>`, `&` and quotes in any text you put into the HTML.

This report is written by the agent from its own account of the session. It is not a recording of the session.

## Validation report

If the user asked you to fix and verify, write a second report with `validation-template.html`, saved as
`agent-reports/validation-<yyyyMMdd-HHmmss>.html`: the change you made, the tests and reproduction you ran before
and after with their actual results, and the verdict. Never change a test's assertion just to make it pass.
