---
title: Confidence Intervals
date: 2026-05-26
tags:
  - statistics
  - university
---
# Definition
A **confidence interval** for a parameter $theta$ (population) is a range of values:
$$A < theta < B$$

constructed from **sample data**, with a **probability** $gamma$ (**confidence level**) that **the interval contains the true parameter**. Confidence intervals are based on [[Sampling Distribution|sampling distributions]] and the [[Maximum Sample Error and Sample Size Determination|margin of error]].

- $gamma$ is typically close to 1: 0.90, 0.95, 0.98, etc.
- $alpha = 1 - gamma$ is the **significance level** (probability of error).

### Meaning of the confidence level

> If we take 100 different samples of the same size and calculate their respective intervals, approximately **95 of those intervals will contain** the true parameter $theta$.

It does not mean there is a 95% probability that $theta$ is in a particular interval (θ is fixed, not random). The probability refers to the **procedure**.

### Standard error and margin of error

- **Standard error**: $sigma / sqrt(n)$
- **Margin of error (tolerance)**: $E = z_{1 - alpha/2} dot sigma / sqrt(n)$
- The CI can be written as: $overline(x) plus.minus E$
