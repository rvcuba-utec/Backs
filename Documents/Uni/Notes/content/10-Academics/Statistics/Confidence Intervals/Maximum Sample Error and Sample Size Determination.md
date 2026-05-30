---
title: Maximum Sample Error and Sample Size Determination
date: 2026-05-26
tags:
  - statistics
  - university
---

> [!concept] Concepts
> - *True sample error*: $E = |overline(x) - mu|$
> - *Maximum error (tolerance)*: The margin of error $E_"max"$ we are willing to accept. This is the *E* term in [[Confidence Interval|confidence intervals]]. Obtained from the interval:
> 
> $$
> E_"max" = ("critical value") times sigma / sqrt(n) quad "or" quad E_"max" = ("critical value") times s / sqrt(n)
> $$

## Calculating sample size
Given a confidence level $gamma$ (or $alpha$) and a desired maximum error $E_"max"$, what sample size $n$ do we need?

### Formula

#### With known standard deviation

$$
n = ((z_{1 - alpha / 2} dot.op sigma) / E_"max")^2
$$

### In R
```R
E_max <- 
sigma <- 
alpha <- 

z_crit <- qnorm(1-alpha/2, 0, 1)
n_needed <- ((z_crit * sigma) / E_max)^2
cat("Sample size needed (", (1-alpha)*100, "%):", n_needed)
```
