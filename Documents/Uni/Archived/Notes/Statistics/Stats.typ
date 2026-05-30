#import "../utils/utils.typ": *
#import "@preview/fletcher:0.5.8" as fletcher: *
#import fletcher.shapes: diamond, ellipse, triangle

#show: setup.with(
  title: "Statistics",
  subject: "DS301 - Statistics II",
  author: "Renz",
)

= Class notes
"Para p y -p, normal, justo arriba de distribuciones muestrales"

= Concepts
== Population
Set of *all possible observations* that a random variable $X$ can have. Although in various problems it is not possible to have data of all the population.

== Sample
A subset of the population. Data of this part of the population can give enough information to generalize about parameters of the population.

== Random Sample
Let $X$ be a random variable with PDF $f(x)$, mean $mu$ and variance $sigma^2$. A random sample of size $n$ is a set of $n$ random variables that:

1. Every $X_i space {i = 1,2, dots, n}$ has the same distribution as $X$. This means:
  - $F_(X_i) (x) = F_X (x), space forall x$
  - $f_(X_i) (x) = f_X (x), space forall x$

  Based on the population being infinite, since each experiment is independent.

2. The random variables $X_i space {i = 1,2, dots, n}$ are independent.

  _Consequence_
  - $mu_(X_i) = E[X_i] = E[X]$
  - $sigma^2_(X_i) = "Var"[X_i] = "Var"[X]$
  - $f_X (x_1, x_2, dots, x_n) = product_(i=1)^n f(x_i)$

#note[The definition works when the *sample is finite* and comes from an *infinite population*. If it is not, the independence criterion would not be met; however, if the *sample size is too small compared to the population*, it is still a good approximation.]

= Sampling Distributions
== Sampling Distribution of the Sample Mean $overline(X)$

_Example:_
In a company, there are 3 employees whose salaries are: 1800, 2000, and 2400.
Two employees will be selected with replacement, and their sample mean will be calculated.

1. $mu = (1800+2000+2400)/3 = 2066.67$
2. If we gather every possible combination of sample size $n = 2$, we get $E(overline(X)) = mu$, in this case $2066.67$.

=== With Independence (or small $n/N$ ratio)

Let $X$ be a population with PDF $f(x)$, mean $mu$ and variance $sigma^2$. Let $X_1, X_2, dots, X_n$ be a random sample of size $n$ from $X$. The sample mean is $overline(X) = 1/n sum_(i=1)^n X_i$. Then:

1. $mu_(overline(X)) = mu$
2. $sigma_(overline(X))^2 = sigma^2/n$
3. $sigma_(overline(X)) = sigma/sqrt(n)$

*Central Limit Theorem (CLT):*
For a sufficiently large sample size ($n >= 30$), the sample mean $overline(X)$ is approximately normally distributed with mean $mu$ and variance $sigma^2/n$, regardless of the shape of the population distribution.

$
  overline(X) approx N(mu, sigma^2/n) \
  Z = (overline(X) - mu) / (sigma/sqrt(n)) = ((overline(X) - mu) sqrt(n)) / sigma
$

If the population itself follows a normal distribution, then $overline(X)$ is exactly normal for any sample size $n$.

=== Without Independence (Finite Population Correction)

When sampling *without replacement* from a *finite population* of size $N$, and the sample size $n$ is more than 5% of the population (i.e., $n/N > 0.05$), the Finite Population Correction (FPC) must be applied:

1. $mu_(overline(X)) = mu$
2. $sigma_(overline(X))^2 = sigma^2/n ((N-n)/(N-1))$
3. $sigma_(overline(X)) = sigma/sqrt(n) sqrt((N-n)/(N-1))$

#note[If $n/N <= 0.05$, the FPC is close to 1 and can be ignored; the independence formulas provide a good approximation.]

Assuming normality or large enough $n$ for the CLT to apply:

$
  overline(X) approx N(mu, sigma^2/n ((N-n)/(N-1))) \
  Z = (overline(X)-mu) / (sigma/sqrt(n) sqrt((N-n)/(N-1)))
$

#note[Summary: $n >= 30$ is about normality via the CLT. The FPC is used when $n/N > 0.05$ (sampling without replacement from a finite population). These are separate conditions that can occur together.]
