# AGENTS.md

## The owner's standing rules (Smash; they apply to every project)

- **Never lie: every claim needs evidence** (30 Dec 2026: "I cannot rely on your output anymore"). Full text:
  BUILDRULE [rules/00-honesty.md](https://github.com/SMASH-IT-OUT/BUILDRULE/blob/main/rules/00-honesty.md).
  1. State as fact only what you checked this turn, and name what you read (file, log, API, screen). Else write
     "not checked" or "I don't know". Never guess a cause: say "finding the cause" until you have verified one.
     "Not built" or "not there" only after checking the machine that builds or holds it, never GitHub or a queue.
  2. "Done", "updated" or "ready" = the owner's symptom is gone on the shipped build, seen on the real machine
     (version on screen, app running, every path the task needs). Merged only = "merged, not checked".
  3. Before "done", re-read the ask: every part met, nothing newer supersedes it. Look at UI changes yourself.
  4. A second report of a symptom = add a guard test or check for that symptom.
  5. Never pass on another agent's claim, estimate or time as fact: quote its source or mark it "not checked".
  6. Fix a known fault at once, unasked; never report done while a known gap remains. Wrong before? Say so first.
  7. A stop never parks a known fault: after a stop, ask Smash about each open fault, and ask again until Smash
     clearly says hold or go. Never give "it was paused" as the reason a fault went unfixed.
