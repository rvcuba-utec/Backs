---
title: Confidence Interval for the Mean
date: 2026-05-26
tags:
  - statistics
  - university
---
These are known [[Confidence Interval]] methods for means, based on the [[Sampling Distribution of the Mean]].

# Confidence Interval for the mean with known standard deviation
### Conditions
- Population normal or $n >= 30$
- $sigma$ known

### Formula
The confidence interval formula:

$$
overline(x) - E < mu < overline(x) + E
$$

| Element                       | Formula           | Notes |
| ----------------------------- | ----------------- | ----- |
| $alpha$: Significance level   | Given             |       |
| $1 - alpha$: Confidence level | Given             |       |
| $n$: Sample size              | Given             |       |
| $Z$: Critical value           | $z_{1 - alpha/2}$ |       |
| Standard error                | $sigma / sqrt(n)$ |       |
| $E$: Margin of error          | $Z dot E E$       |       |

### In R

```R
xbar  <- 
n     <- 
sigma <- 
alpha <- 

z_crit <- qnorm(1-alpha/2, 0, 1)
E      <- z_crit * sigma / sqrt(n)

LI <- xbar - E
LS <- xbar + E
cat("CI (", (1-alpha)*100, "%): ", LI, "< μ <", LS, "\n")
```

# Confidence Interval for the mean with unknown standard deviation
### Conditions
- Population normal or $n >= 30$
- $sigma$ unknown
- Sample standard deviation $s$ is available
- Use Student's **t-distribution** with $n - 1$ degrees of freedom

### Formula
The confidence interval formula:

$$
overline(x) - E < mu < overline(x) + E
$$

| Element                                | Formula             | Notes |
| -------------------------------------- | ------------------- | ----- |
| $alpha$: Significance level            | Given               |       |
| $1 - alpha$: Confidence level          | Given               |       |
| $n$: Sample size                       | Given               |       |
| $T$: Critical value                    | $t_{n-1, 1-alpha/2}$ |       |
| Standard error                         | $s / sqrt(n)$       |       |
| $E$: Margin of error                   | $T dot E E$         |       |
### In R

```R
xbar  <- 
n     <- 
s     <- 
alpha <- 

t_crit <- qt(1-alpha/2, df=n-1)
E      <- t_crit * s / sqrt(n)

LI <- xbar - E
LS <- xbar + E
cat("CI (", (1-alpha)*100, "%): ", LI, "< μ <", LS, "\n")
```
