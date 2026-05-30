---
title: Equivalence Between Confidence Intervals and Two-Tailed Tests
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - confidence-intervals
  - university
---
A fundamental relationship exists between [[Confidence Interval|confidence intervals]] and two-tailed [[P-Value in Hypothesis Testing|hypothesis tests]] on [[Null and Alternative Hypothesis|null hypotheses]].

## The core relationship

A $(1 - alpha) times 100$% confidence interval (CI) for a parameter $theta$ contains all values of $theta_0$ that would not be rejected by a two-tailed test at significance level $alpha$.

Conversely, if the hypothesized value $theta_0$ lies outside the CI, we reject $H_0: theta = theta_0$ in favor of $H_a: theta != theta_0$ at level $alpha$.

## The decision rule

For a two-tailed test ($H_0: theta = theta_0$ vs $H_a: theta != theta_0$):
- **If $theta_0$ is inside** the $(1 - alpha) times 100$% CI → do not reject $H_0$.
- **If $theta_0$ is outside** the $(1 - alpha) times 100$% CI → reject $H_0$.

## Why this works

A confidence interval is constructed so that the probability it captures the true parameter is $1 - alpha$. A two-tailed test rejects $H_0$ when the test statistic falls in the extreme $alpha / 2$ tails. These two concepts are mathematically equivalent: the acceptance region of the [[Statistical Hypothesis|test]] is exactly the set of $theta_0$ values that lie within the CI.

## Example (sugar bags)

- $n = 36$, $macron(x) = 0.98$, $s = 0.08$, $alpha = 0.05$.
- 95% CI for $mu$: $macron(x) plus.minus t_(0.025, 35) times frac(s, sqrt(n)) = 0.98 plus.minus 2.03 times frac(0.08, 6) approx [0.953, 1.007]$.
- The hypothesized value $mu_0 = 1$ lies inside the CI → do not reject $H_0$ (same conclusion as before).
- If the CI were, say, $[0.92, 0.99]$, then $1$ would be outside → we would reject $H_0$.

## Important note

This equivalence holds only for two-tailed tests. For one-tailed tests, you would use a one-sided confidence bound (not the usual two-sided CI).

## Two approaches to the same test

The p-value method and the confidence interval method offer two alternative but consistent ways to conduct a two-tailed test: you can either compare the p-value to $alpha$, or check whether $theta_0$ is inside the CI.

The CI also directly shows the precision of the estimate and the range of plausible values for the parameter, which a [[P-Value in Hypothesis Testing|p-value]] alone does not convey. Both approaches rely on the same test statistic and critical values from hypothesis testing theory.
