---
title: Sampling Distribution of the Mean
date: 2026-05-26
tags:
  - statistics
  - university
---


# Definition
It is a specific type of [[Sampling Distribution]]

Let $X$ be a probability function $f(x)$, mean $mu$ and variance $sigma^2$, then the Sampling Distribution of the mean is:
$$
overline(X) = 1/n sum_(i=1)^n X_i, space "where": mu_overline(X) = mu space "and" space sigma_overline(X)^2 = sigma^2/n
$$

# Normal Approximation

## Independence
For a sufficiently large $n$, we can apply the **Central Limit Theorem**. This is essential for [[Confidence Interval for the Mean|confidence intervals for the mean]].
$$
overline(X) = N(mu, sigma/sqrt(n)) -> Z = ((X-mu)sqrt(n))/sigma
$$

This applies when:
- $n>=30$
- $X$ has a Normal Distribution


## No Independence
When the population is finite and we have a Sampling without replacement, then we follow a Hypergeometric Distribution.

$$
mu_overline(X) = mu space "and" space sigma_overline(X)^2 = sigma^2/n ((N-n)/(N-1))
$$

And therefore:

$$
overline(X) = N(mu, sqrt(sigma^2/n ((N-n)/(N-1)))) -> Z = (X-mu)/(sigma/sqrt(n) sqrt((N-n)/(N-1)))
$$

# Solution Methods
### Normal Population
$$
overline(X) = N(mu, sigma/sqrt(n)) -> Z = ((X-mu)sqrt(n))/sigma
$$
In R:
```R
pnorm(x, μ, σ/sqrt(n))
```
### Normal Population, n > 30, but sigma unknown
$$
T_(n-1) = (overline(X)-mu)/(S/sqrt(n))
$$
In R:
```R
t_calc = (smu - mu) / (S / sqrt(n))
pt(t_calc, df = n-1)
```
