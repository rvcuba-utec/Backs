---
title: One-Sample Test for a Population Proportion
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - proportions
  - university
---

Testing hypotheses about a single population proportion $pi$ follows the same logical structure as [[Hypothesis Testing Mean]], but uses a different test statistic and distribution. See [[Two‑Sample Test for a Difference of Proportions]] for comparing two proportions.

## 1. Hypotheses

The parameter of interest is the population proportion $pi$. The null hypothesis usually states a specific value, and the alternative expresses what we suspect.

| Case         | $H_0$             | $H_a$            |
| ------------ | ----------------- | ---------------- |
| Right-tailed | $pi <= pi_0$      | $pi > pi_0$      |
| Left-tailed  | $pi >= pi_0$      | $pi < pi_0$      |
| Two-tailed   | $pi = pi_0$       | $pi != pi_0$     |

See [[Null and Alternative Hypothesis]] for guidance on formulating these correctly.

## 2. Test statistic (z-test)

When $H_0$ is true, the test statistic is:

$$
Z_0 = frac(p - pi_0, sqrt(pi_0(1 - pi_0) \/ n))
$$

where:
- $p = x \/ n$ is the sample proportion
- $pi_0$ is the hypothesized population proportion
- $n$ is the sample size

**Assumptions:**
- Random sample from the population.
- Large enough: $n pi_0 >= 5$ and $n(1 - pi_0) >= 5$ (ensures approximate normality).
- $Z_0$ approximately follows $N(0, 1)$ under $H_0$.

## 3. Critical value(s) and rejection region

| $H_a$ sign | Tail(s) shaded              | Critical value(s)                    |
| ---------- | --------------------------- | ------------------------------------ |
| $>$        | Right tail                  | $z_("crit") = z_(1 - alpha)$         |
| $<$        | Left tail                   | $z_("crit") = z_(alpha)$             |
| $!=$       | Both tails (each $alpha/2$) | $plus.minus z_("crit") = plus.minus z_(1 - alpha/2)$ |

- Reject $H_0$ if $Z_0$ falls in the rejection region.

## 4. p-value

See [[P-Value in Hypothesis Testing]] for interpretation.

| $H_a$ sign | p-value formula        |
| ---------- | ---------------------- |
| $>$        | $P(Z > Z_0)$           |
| $<$        | $P(Z < Z_0)$           |
| $!=$       | $2 times P(Z > |Z_0|)$ |

- **Rule:** If p-value $< alpha$, reject $H_0$. Otherwise, do not reject $H_0$.

## 5. Decision

- If p-value $< alpha$ (or $Z_0$ falls in rejection region) → reject $H_0$.
- Otherwise → do not reject $H_0$.

## Example (blood bank)

- A blood bank claims that 42% of blood donors are Type O. You suspect the true proportion is higher.
- $n = 120$, $x = 57$ (donors with Type O).
- $p = 57 \/ 120 = 0.475$, $pi_0 = 0.42$, $alpha = 0.05$.
- $H_0: pi = 0.42$, $H_a: pi > 0.42$ (right-tailed).
- $Z_0 = frac(0.475 - 0.42, sqrt(0.42 times 0.58 \/ 120)) approx frac(0.055, 0.0451) approx 1.219$.
- Critical value: $z_(0.95) approx 1.645$.
- $Z_0 = 1.219 < 1.645$ → do not reject $H_0$.
- p-value $approx P(Z > 1.219) approx 0.111 > 0.05$ → same conclusion.
- **Conclusion:** No sufficient evidence to conclude that the proportion exceeds 42%.
