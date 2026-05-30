---
title: Null and Alternative Hypothesis
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - university
---

Every [[Statistical Hypothesis]] involves two opposite statements about a population parameter $theta$ (like $mu$, $pi$, $sigma$). Together, the null and alternative hypothesis form the foundation for [[Errors in Statistic Hypothesis|hypothesis testing errors]], [[P-Value in Hypothesis Testing|p-values]], and decision procedures like [[Hypothesis Testing Mean]].

## Concepts

### Null hypothesis ($H_0$)

The "status quo" or a statement of no effect / no difference.

- Usually contains an equality: $<=$, $>=$, $=$.
- We assume it is true unless sample evidence strongly contradicts it.

### Alternative hypothesis ($H_a$)

The opposite of $H_0$, what we suspect or want to prove.

- Contains a strict inequality: $>$, $<$, $!=$
- **Key rule:** $H_0$ is always stated first, then $H_a$.

**Examples:**
1. Suspect that the population proportion is greater than 5%:
   - $H_0: pi <= 0.05$
   - $H_a: pi > 0.05$
2. Suspect the average is below 13:
   - $H_0: mu >= 13$
   - $H_a: mu < 13$

## How to Formulate

Often it is easier to identify $H_a$ first (what you want to prove), then $H_0$ is simply the opposite.

## The Court Analogy

Think of hypothesis testing as a trial in court:

### The Defendant ($H_0$ — Null Hypothesis)

- Represents the status quo, the current state of affairs.
- **Principle of innocence:** Considered true unless there is strong evidence to the contrary.
- **Burden of proof:** Statistics is skeptical; it won't give you the benefit of the doubt for a new claim. It assumes your idea doesn't work until you prove otherwise.
- **Symbols:** Always carries equality (explicit or implicit): $<=$, $>=$, $=$.

### The Prosecutor ($H_a$ — Alternative Hypothesis)

- Represents the suspicion, the researcher's claim, innovation, or accusation.
- What you seek to prove with sample data. If the sample provides sufficient evidence, you "convict" $H_0$ and accept $H_a$.
- **Symbols:** Never carries equality: $>$, $<$, $!=$

> [!tip] Test strategy
> It's almost always easier to identify the prosecutor's claim ($H_a$) first by carefully reading the problem, then define the defendant ($H_0$) as the opposite. Watch out for language traps: if a new method is "faster," it means less time ($H_a: mu < "time"$).

## Common Scenarios

### A. Alternative hypothesis as research hypothesis

You want to prove that a new method, program, or drug is better, more effective, or faster.

**Example (Faster medication):** Current standard takes 20 minutes.
- $H_0: mu >= 20$ (Defendant: The new drug is NOT faster, takes the same or more).
- $H_a: mu < 20$ (Prosecutor: The new drug IS faster, takes less time).

### B. Null hypothesis as an assumption to be challenged (Quality Control)

A company or label claims to meet a standard, and you suspect they're cheating or the machine failed.

**Example (Container fill level):** A bottle claims to contain 1 L. Are they cheating?
- $H_0: mu >= 1$ (Defendant: No cheating, at least 1 L is inside).
- $H_a: mu < 1$ (Prosecutor: They're cheating, less than 1 L is inside).
