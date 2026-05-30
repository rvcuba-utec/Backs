---
title: Confidence Interval for Variance
date: 2026-05-26
tags:
  - statistics
  - university
---
### When to use

- You want to estimate the *population variance* $sigma^2$ (or the standard deviation $sigma$).
- The population has a *normal* distribution (necessary assumption for the test statistic to follow chi-squared).
- You have a sample of size $n$ and its sample variance $s^2$ (where $s^2 = (sum_(i=1)^n (x_i - overline(x))^2) / (n - 1)$).

This is a specialized [[Confidence Interval|confidence interval]] method using the chi-squared distribution instead of the normal distribution.

### Confidence Interval Formula

$$
((n - 1) s^2) / chi^2_{1 - alpha/2, n - 1} < sigma^2 < ((n - 1) s^2) / chi^2_{alpha/2, n - 1}
$$

| Element                        | Formula                                    | Notes |
| ------------------------------ | ------------------------------------------ | ----- |
| $alpha$: Significance level    | Given                                      |       |
| $1 - alpha$: Confidence level  | Given                                      |       |
| $n$: Sample size               | Given                                      |       |
| $s^2$: Sample variance         | Calculated from data                       |       |
| $chi^2$ critical values        | $chi^2_{alpha/2, n-1}$ and $chi^2_{1-alpha/2, n-1}$ |       |

### Important notes
- **Quantile order is reversed**: The lower limit uses the larger quantile ($1 - alpha/2$), and the upper limit uses the smaller quantile ($alpha/2$).
- To obtain the standard deviation $sigma$, take the *square root* of the endpoints of the $sigma^2$ interval.
- The chi-squared distribution is *not symmetric*, which is why the quantiles are different and the formula has this order.

### In R

```R
n      <- 
s_sq   <- 
alpha  <- 

chi_lower <- qchisq(1 - alpha/2, df = n - 1)
chi_upper <- qchisq(alpha/2, df = n - 1)

LI <- ((n - 1) * s_sq) / chi_lower
LS <- ((n - 1) * s_sq) / chi_upper

cat("CI (", (1-alpha)*100, "%): ", LI, "< σ² <", LS, "\n")
```