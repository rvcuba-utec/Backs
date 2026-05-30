---
title: Sampling Distribution of a Proportion
date: 2026-05-26
tags:
  - statistics
  - university
---
# Definition
It is a specific type of [[Sampling Distribution]]

Let $X$ be a binomial distribution, then the proportion of successes is:
$$
hat(p) = X/n
$$
Based on this we know that $p in [0,1]$,

$$
mu_hat(p) = E(X/n) = 1/n E(X) = (n hat(p)) / n = hat(p) \
sigma^2_hat(p) = "Var"(X/n) = 1/n^2 "Var"(X) = (n hat(p) (1-hat(p)))/n^2 = (hat(p) (1-hat(p)))/n
$$

# Binomial Form
$$
P(hat(p) <=p_o) = P(X/n<=p_o) = P(X<=n p_o) = sum_(x=0)^(floor(n p_o)) binom(n, x) hat(p)^x hat(q)^(1-x)
$$

# Normal Approximation

## Independence
For a sufficiently large $n$, we can apply the **Central Limit Theorem**

$$
hat(p) ~ N(p, sqrt((p(1-p))/n)) \
Z = (hat(p) - p) / sqrt((p(1-p))/n)
$$

This applies when:
- $n>=30$
- $X$ has a Normal Distribution

These conditions are used when constructing [[Confidence Interval for Proportion|confidence intervals for proportions]].

# Solution Methods
### Normal Approximation
$$
hat(p) ~ N(hat(p), sqrt((hat(p)(1-hat(p)))/n)) \
Z = (hat(p) - p) / sqrt((hat(p)(1-hat(p)))/n)
$$
In R:
```R
sigma_p <- sqrt( pi*(1-pi)/n )
pnorm( p_valor, pi, sigma_p )
```
