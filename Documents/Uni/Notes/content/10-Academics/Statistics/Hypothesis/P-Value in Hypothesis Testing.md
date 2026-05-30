---
title: P-Value in Hypothesis Testing
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - p-value
  - university
---

A fundamental concept in [[Statistical Hypothesis]] testing. The p-value provides a standardized way to make decisions about [[Null and Alternative Hypothesis]] using a universal decision rule. It directly relates to [[Errors in Statistic Hypothesis|Type I error control]] and is used in all testing procedures like [[Hypothesis Testing Mean]] and [[One‑Sample Test for a Population Proportion]].

## Definition

The **p-value** is the probability of obtaining a test statistic at least as extreme as the one observed, assuming the [[Null and Alternative Hypothesis|null hypothesis $H_0$]] is true. It measures the strength of the evidence against $H_0$: **smaller p-value → stronger evidence against $H_0$**.

### Formulas by test and alternative

#### When using the $t$ distribution ($sigma$ unknown)

| $H_a$ sign | p-value formula | R code |
|------------|-----------------|--------|
| $>$ | $P(T_(n-1) > t_0)$ | `pt(t0, df, lower.tail=FALSE)` |
| $<$ | $P(T_(n-1) < t_0)$ | `pt(t0, df)` |
| $!=$ | $2 times P(T_(n-1) > \|t_0\|)$ | `2*pt(abs(t0), df, lower.tail=FALSE)` |

#### When using the $z$ distribution ($sigma$ known, or proportion tests)

| $H_a$ sign | p-value formula | R code |
|------------|-----------------|--------|
| $>$ | $P(Z > z_0)$ | `pnorm(z0, lower.tail=FALSE)` |
| $<$ | $P(Z < z_0)$ | `pnorm(z0)` |
| $!=$ | $2 times P(Z > \|z_0\|)$ | `2*pnorm(abs(z0), lower.tail=FALSE)` |

## Decision rule (universal)

For a chosen significance level $alpha$:
- **If p-value $<$ $alpha$** → Reject $H_0$ (accept $H_a$).
- **If p-value $>=$ $alpha$** → Do not reject $H_0$.

## Why this works

- $alpha$ is the significance level, which controls the maximum probability of a [[Errors in Statistic Hypothesis Testing|Type I error]] (rejecting a true $H_0$).
- If the p-value falls below $alpha$, the observed result is too unlikely under $H_0$ — it's safer to conclude that $H_0$ is false.
- The p-value is the smallest $alpha$ level at which you would reject $H_0$ for the given data.

## Practical notes

- The p-value does not tell you the probability that $H_0$ is true; it only tells you how surprising the data are if $H_0$ were true.
- For two-tailed tests, the multiplication by 2 accounts for the fact that an extreme value could appear on either side of the distribution (symmetry assumed).
- Most statistical software reports the p-value directly — you don't need to compute it manually unless doing a step-by-step classical solution.

## Quick example (sugar bags, two-tailed)

- $t_0 = -1.5$, $"df" = 35$.
- p-value $= 2 times P(T > 1.5) = 2 times$ `pt(1.5, 35, lower.tail=FALSE)` $approx 0.142$.
- $alpha = 0.05$, so p-value $> 0.05$ → do not reject $H_0$ (same as classical).
