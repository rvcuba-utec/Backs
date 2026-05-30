---
title: Sampling Distribution of the Difference of Means
date: 2026-05-26
tags:
  - statistics
  - university
---


# Definition
It is a specific type of [[Sampling Distribution]], extending concepts from the [[Sampling Distribution of the Mean]] to compare two independent populations.

Let $X$ be a probability function $f(x)$ and $Y$ the probability function of $f(y)$, then same as with the [[Sampling Distribution of the Mean]] we have:

$$
E(overline(X)) = mu_X, space "Var"(overline(X)) = sigma^2_X /n, \
E(overline(Y)) = mu_Y, space "Var"(overline(Y)) = sigma^2_Y /n
$$

Therefore we can get:

$$
E(overline(X)-overline(Y)) &= mu_X - mu_Y \
"Var"(overline(X)-overline(Y)) &= sigma^2_X/n + sigma^2_Y/m
$$

# Normal Approximation
For a sufficiently large $n$ and $m$, $X$ and $Y$ are distributted as normal distributions. Then $X-Y$ also

$$
overline(X)-overline(Y) = N(mu_X - mu_Y, sqrt(sigma^2_X/n + sigma^2_Y/m)) -> Z = ((overline(X) - overline(Y)) - (mu_X - mu_Y))/sqrt(sigma^2_X/n + sigma^2_Y/m)
$$

# Solution Methods
### Standard Deviations Known
$$
T = ((macron(X)_1 - macron(X)_2) -(mu_1 - mu_2))/sqrt(S_p^2 dot.op (1/(n_1) + 1/(n_2))) \

S_p^2 = ((n_1 - 1) S_1^2 + (n_2 - 1) S_2^2)/(n_1 + n_2 - 2)
$$
In R:
```R
pnorm(x, mu1 − mu2, sqrt(sd1^2/n1 + sd2^2/n2))
```

### Standard Deviations Unknown but equal
$$
T_(n-1) = (overline(X)-mu)/(S/sqrt(n))
$$
In R:
```R
df  <- n1 + n2 - 2
Sp  <- sqrt(((n1-1)*S1^2 + (n2-1)*S2^2) / df)

t_val <- ((xbar1-xbar2) - (mu1-mu2)) / (Sp*sqrt(1/n1+1/n2))
pt(t_val, df=df)
```

### Standard Deviations Unknown and different
$$
T = ((macron(X)_1 - macron(X)_2) -(mu_1 - mu_2))/sqrt((S_1^2)/(n_1) + (S_2^2)/(n_2)) \

v = (((S_1^2)/(n_1) + (S_2^2)/(n_2))^2)/((((S_1^2)/(n_1))^2)/(n_1 - 1) + (((S_2^2)/(n_2))^2)/(n_2 - 1))
$$
In R:
```R
num_df <- (s1^2/n1 + s2^2/n2)^2
den_df <- ((s1^2/n1)^2 / (n1 - 1)) + ((s2^2/n2)^2 / (s2 - 1))
df <- num_df / den_df

diff_observed <- xbar1 - xbar2
mean_theoretical <- mu1 - mu2
stderr <- sqrt(s1^2/n1 + s2^2/n2)

t_val <- (diff_observed - mean_theoretical) / stderr
pt(t_val, df = df)
```
