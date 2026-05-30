---
title: Computing Errors from a Given Rejection Rule
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - errors
  - university
---

## When does this appear?

When the problem does not fix $alpha$ in advance (as controlled in [[Errors in Statistic Hypothesis]]), but instead gives a concrete decision rule like:
- "Reject $H_0$ if $macron(x) > 230$."
- "Reject $H_0$ if the sample proportion is less than 0.08."

Then we are asked to find the actual [[Errors in Statistic Hypothesis|significance level $alpha$ and Type II error $beta$]] (and power $= 1 - beta$) that this rule entails.

## How to find $alpha$

$alpha = P("Reject " H_0 divides H_0 " is true")$.

- Use the sampling distribution of the test statistic under $H_0$ (i.e., the parameter equals the null value).
- Standardize the boundary using the null standard error and compute the tail probability ($t$ or $z$).

## How to find $beta$

$beta = P("Do not reject " H_0 divides H_0 " is false")$.

- We need a specific true value of the parameter that satisfies $H_a$ (e.g., $mu_("true") = 225$, $pi_("true") = 0.09$).
- Compute the probability that the sample statistic falls in the acceptance region using the distribution centered at that true value.

## Important

- The standard error for $alpha$ uses the null parameter value.
- The standard error for $beta$ uses the true parameter value (the one from $H_a$).
- The distribution ($t$ or $z$) follows the same rules as the original test.

## Examples

**1. Cardiologist (mean, $sigma$ unknown)**
- Test: $H_0: mu <= 220$ vs $H_a: mu > 220$. Data gave $s = 13.094$, $n = 20$.
- Given rule: reject $H_0$ if $macron(x) > 230$.
- $alpha = P(macron(x) > 230 divides mu = 220) = P(T_(19) > frac(230 - 220, 13.094 \/ sqrt(20)) = 3.415) approx 0.00145$ (very small).
- For $beta$, assume true $mu = 225$ (which satisfies $H_a$).
  $beta = P("accept " H_0 divides mu = 225) = P(macron(x) <= 230 divides mu = 225) = P(T_(19) <= frac(230 - 225, 13.094 \/ sqrt(20)) approx 1.708) approx 0.948$.
  Power $= 1 - beta approx 0.052$ (very low – the rule has high $beta$ because the cutoff 230 is far from the true mean 225).

**2. Supermarket defectives (proportion)**
- $H_0: pi >= 0.10$, $H_a: pi < 0.10$, $n = 180$.
- Given rule: reject $H_0$ if sample proportion $p < 0.08$.
- $alpha = P(p < 0.08 divides pi = 0.10) = P(Z < frac(0.08 - 0.10, sqrt(0.10 times 0.90 \/ 180)) = -0.8944) approx 0.1855$.
- Suppose the true defective proportion is $pi_("true") = 0.09$.
- $beta = P(p >= 0.08 divides pi = 0.09) = P(Z >= frac(0.08 - 0.09, sqrt(0.09 times 0.91 \/ 180)) approx -0.46) approx 0.3227$.
- Power $= 1 - beta approx 0.6773$.

## Connection

This topic completes the error picture by quantifying $alpha$ and $beta$ for a specific [[Null and Alternative Hypothesis|decision rule]], showing how the choice of critical value influences both error probabilities. It illustrates that $alpha$ and $beta$ are computed under different parameter values (null vs. alternative hypothesis).
