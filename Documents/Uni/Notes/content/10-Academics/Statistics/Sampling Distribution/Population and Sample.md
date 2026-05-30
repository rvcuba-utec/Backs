---
title: Population and Sample
date: 2026-05-26
tags:
  - statistics
  - university
---

## Population
The complete set of all elements or observations of interest from which conclusions are drawn.

## Random Sample
Let $X$ be a random variable with distribution $f(x)$, mean $mu$, and variance $sigma^2$. A random sample of size $n$ is a set of random variables $X_1, X_2, dots, X_n$ satisfying the requirements below. Random samples form the basis for the [[Sampling Distribution|sampling distributions]] used in statistical inference.

1. **Identical distribution:** Each $X_i$ has the same distribution as $X$:
   $$F_{X_i}(x) = F_X(x), quad forall x in RR$$

2. **Independence:** $X_1, X_2, dots, X_n$ are mutually independent.

As a consequence: $E(X_i) = mu$ and $"Var"(X_i) = sigma^2$ for all $i$.

> [!note]
> This definition assumes an infinite population or sampling with replacement. For finite populations sampled without replacement, the i.i.d. assumption holds approximately when the sampling fraction $n/N$ is small (typically $n/N < 0.05$).
