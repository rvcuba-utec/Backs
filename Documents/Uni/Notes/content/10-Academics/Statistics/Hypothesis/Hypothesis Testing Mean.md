---
title: Hypothesis Testing Mean
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - means
  - university
---

This procedure applies the [[Statistical Hypothesis|hypothesis testing]] framework to population means using the [[Sampling Distribution of the Mean]]. Compare with [[One‑Sample Test for a Population Proportion]] for proportions.

## State $H_0$ and $H_a$

Using the [[Null and Alternative Hypothesis]] framework, decide based on context. Always about a population parameter. Three possible cases:

| Case         | $H_0$         | $H_a$        |
| ------------ | ------------- | ------------ |
| Right-tailed | $mu <= mu_0$  | $mu > mu_0$  |
| Left-tailed  | $mu >= mu_0$  | $mu < mu_0$  |
| Two-tailed   | $mu = mu_0$   | $mu != mu_0$ |

## Standard Deviation Unknown

### Test Statistic (Student's t)

$$
t_0 = frac(macron(x) - mu_0, s \/ sqrt(n))
$$

- $macron(x)$ = sample mean, $s$ = sample standard deviation, $n$ = sample size.
- Use when $sigma$ is unknown (the usual case). Compare with the known $sigma$ case below, where we use the standard normal distribution instead of $t$.

### Rejection Region (Critical Value(s))

- The area in the tail(s) equals $alpha$ (the significance level).
- Critical value(s) from the $t$-distribution with $d f = n - 1$.

| $H_a$ sign | Tail(s) shaded              | Critical value(s)                                        |
| ---------- | --------------------------- | -------------------------------------------------------- |
| $>$        | Right tail                  | $t_("crit") = t_(1 - alpha, n - 1)$                     |
| $<$        | Left tail                   | $t_("crit") = t_(alpha, n - 1)$                         |
| $!=$       | Both tails (each $alpha/2$) | $plus.minus t_("crit")$ where $t_("crit") = t_(1 - alpha/2, n - 1)$ |

- Reject $H_0$ if $t_0$ falls in the shaded region.

### Decision

#### Classical approach

Compare $t_0$ to the critical value(s).

- If $t_0$ in rejection region → Reject $H_0$ (evidence supports $H_a$).
- Otherwise → Do not reject $H_0$ (insufficient evidence for $H_a$).

#### p-value approach (often easier in R)

For details on interpreting p-values, see [[P-Value in Hypothesis Testing]].

- Right-tailed: $p = P(T > t_0)$
- Left-tailed: $p = P(T < t_0)$
- Two-tailed: $p = 2 times P(T > |t_0|)$
- **Rule:** If p-value $< alpha$, reject $H_0$. Otherwise, do not reject $H_0$.

## Standard Deviation Known

### Test statistic

$$
Z_0 = frac(macron(x) - mu_0, sigma \/ sqrt(n))
$$

- $Z_0$ follows a standard normal distribution $N(0, 1)$ exactly, regardless of sample size (provided the data are normal or $n$ is large).
- Compare this with the $t$-statistic: $t_0 = frac(macron(x) - mu_0, s \/ sqrt(n))$, which follows a $t$ distribution with $n - 1$ degrees of freedom.

### Rejection region / Critical value(s)

- Critical values come from the standard normal distribution.
- The same three cases as before, but using $z$ instead of $t$:

| $H_a$ sign | Tail(s) shaded              | Critical value(s)                                     |
| ---------- | --------------------------- | ----------------------------------------------------- |
| $>$        | Right tail                  | $z_("crit") = z_(1 - alpha)$                          |
| $<$        | Left tail                   | $z_("crit") = z_(alpha)$                              |
| $!=$       | Both tails (each $alpha/2$) | $plus.minus z_("crit")$ where $z_("crit") = z_(1 - alpha/2)$ |

### Decision

- Same logic: Reject $H_0$ if $Z_0$ falls in the rejection region.
- **p-value:**
  - Right-tailed: $p = P(Z > Z_0)$
  - Left-tailed: $p = P(Z < Z_0)$
  - Two-tailed: $p = 2 times P(Z > |Z_0|)$
