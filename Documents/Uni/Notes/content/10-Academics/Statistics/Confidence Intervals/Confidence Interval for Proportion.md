---
title: Confidence Interval for Proportion
date: 2026-05-26
tags:
  - statistics
  - university
---
### When to use

- The variable is *qualitative* (success/failure, yes/no, male/female, etc.).
- You have a sample of size $n$ and observe $x$ successes.
- The sample proportion is $p = x / n$.
- The distribution of $p$ is approximated by a normal distribution (Central Limit Theorem for proportions), valid if $n$ is large: typically $n p >= 5$ and $n(1 - p) >= 5$.

This method uses the [[Sampling Distribution of a Proportion]] to construct the interval.

### Confidence Interval Formula

$$
p - E < pi < p + E
$$

| Element                       | Formula            | Notes |
| ----------------------------- | ------------------ | ----- |
| $alpha$: Significance level   | Given              |       |
| $1 - alpha$: Confidence level | Given              |       |
| $n$: Sample size              | Given              |       |
| $Z$: Critical value           | $z_{1 - alpha/2}$  |       |
| Standard error                | $sqrt((p(1-p))/n)$ |       |
| $E$: Margin of error          | $Z dot E E$        |       |
### In R

```R
p_hat  <- 
n      <- 
alpha  <- 

z_crit <- qnorm(1-alpha/2, 0, 1)
E      <- z_crit * sqrt(p_hat*(1-p_hat)/n)

cat("CI (", (1-alpha)*100, "%): ", p_hat-E, "< π <", p_hat+E, "\n")
```