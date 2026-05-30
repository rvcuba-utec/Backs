---
title: Finding the Sample Values that Reject H₀
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - critical-values
  - university
---
## What it asks

After setting up a hypothesis test, a common question is: *For which values of the sample mean $macron(x)$ (or sample proportion $p$) do we reject $H_0$?*

## General method

1. Write the rejection condition using the test statistic (defined in [[Hypothesis Testing Mean]] or [[One‑Sample Test for a Population Proportion]]), e.g., $t_0 < t_("crit")$, $t_0 > t_("crit")$, or $|t_0| > t_("crit")$ (depending on $H_a$).
2. Substitute the formula for the test statistic (e.g., $t_0 = frac(macron(x) - mu_0, s \/ sqrt(n))$ or $Z_0 = frac(p - pi_0, sqrt(pi_0(1 - pi_0) \/ n))$).
3. Solve the inequality for $macron(x)$ (or $p$). The resulting interval(s) define the rejection region in the original units.

## Examples

**1. Sugar-bag machine (two-tailed test on $mu$)**
- $H_0: mu = 1$ kg, $H_a: mu != 1$ kg, $alpha = 0.05$, $n = 36$, $s = 0.08$.
- Critical values: $plus.minus t_(0.025, 35) = plus.minus 2.03$.
- Reject $H_0$ if $|frac(macron(x) - 1, 0.08 \/ sqrt(36))| > 2.03$.
- Solving:
  $-2.03 < frac(macron(x) - 1, 0.01333) < 2.03$ ⇒ $0.9729 < macron(x) < 1.0271$ (acceptance region).
  So reject $H_0$ when $macron(x) < 0.9729$ **or** $macron(x) > 1.0271$.

**2. Differential equations (left-tailed, $sigma$ known)**
- $H_0: mu >= 14$, $H_a: mu < 14$, $alpha = 0.05$, $sigma = 2$, $n = 20$.
- Critical value: $z_(0.05) = -1.645$.
- Reject $H_0$ if $Z_0 = frac(macron(x) - 14, 2 \/ sqrt(20)) < -1.645$.
- Solving: $macron(x) < 14 - 1.645 times frac(2, sqrt(20)) approx 13.264$.
- Reject $H_0$ for $macron(x) < 13.264$; accept otherwise.

**3. Supermarket defectives (left-tailed proportion)**
- $H_0: pi >= 0.10$, $H_a: pi < 0.10$, $alpha = 0.05$, $n = 180$.
- Critical value: $z_(0.05) = -1.645$.
- Reject $H_0$ if $Z_0 = frac(p - 0.10, sqrt(0.10 times 0.90 \/ 180)) < -1.645$.
- Solving: $p < 0.10 - 1.645 times 0.02236 approx 0.0632$.
- Reject $H_0$ when the sample defect rate $p$ is below 6.32%.

## Connection

This is the reverse of the usual [[P-Value in Hypothesis Testing|test approach]]: instead of checking whether a computed statistic falls in the critical region, we determine the critical region on the scale of $macron(x)$ or $p$. It helps answer the practical question "how extreme must the sample result be to take action?" when working with [[Null and Alternative Hypothesis|hypotheses]].
