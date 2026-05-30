---
title: Confidence Interval for the Difference of Proportions
date: 2026-05-26
tags:
  - statistics
  - university
---
### When to use

- You have two populations or two independent groups.
- In each group, a binary qualitative variable is measured (success/failure).
- Independent samples of sizes $n_1$ and $n_2$ are taken.
- You want to compare the population proportions $pi_1$ and $pi_2$.

This extends the [[Confidence Interval for Proportion]] concept using the [[Sampling Distribution of the Difference of Proportions]].

### Confidence Interval Formula

$$
(p_1 - p_2) - E < pi_1 - pi_2 < (p_1 - p_2) + E
$$

| Element                       | Formula                                               | Notes |
| ----------------------------- | ----------------------------------------------------- | ----- |
| $alpha$: Significance level   | Given                                                 |       |
| $1 - alpha$: Confidence level | Given                                                 |       |
| $n$: Sample size              | Given                                                 |       |
| $Z$: Critical value           | $z_{1 - alpha/2}$                                     |       |
| Standard error                | $sqrt((p_1 (1 - p_1))/(n_1) + (p_2 (1 - p_2))/(n_2))$ |       |
| $E$: Margin of error          | $Z dot E E$                                           |       |
### In R

```R

```