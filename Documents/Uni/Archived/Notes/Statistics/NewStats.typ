
#import "@preview/bananote:0.1.2": *
#import "@preview/pergamon:0.7.1": *


#show: note.with(
  title: [Statistics],
  authors: (([Renzo], [Data Science]),),
)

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

The definition works when the *sample is finite* and comes from an *infinite population*. If it is not, the independence criterion would not be met; however, if the *sample size is too small compared to the population*, it is still a good approximation.


// Change of subject
#pagebreak()


= Sampling Distributions

== Sampling Distribution of the Sample Mean $overline(X)$

*Central Limit Theorem (CLT):*
For a sufficiently large sample size ($n >= 30$), the sample mean $overline(X)$ is approximately normally distributed with mean $mu$ and variance $sigma^2/n$, regardless of the shape of the population distribution.

$
  overline(X) approx N(mu, sigma^2/n) \
  Z = (overline(X) - mu) / (sigma/sqrt(n)) = ((overline(X) - mu) sqrt(n)) / sigma
$

If the population itself follows a normal distribution, then $overline(X)$ is exactly normal for any sample size $n$.

=== With Independence (or small $n/N$ ratio)

Let $X$ be a population with PDF $f(x)$, mean $mu$ and variance $sigma^2$. Let $X_1, X_2, dots, X_n$ be a random sample of size $n$ from $X$. The sample mean is $overline(X) = 1/n sum_(i=1)^n X_i$. Then:

1. $mu_(overline(X)) = mu$
2. $sigma_(overline(X))^2 = sigma^2/n$
3. $sigma_(overline(X)) = sigma/sqrt(n)$

=== Without Independence (Finite Population Correction)

When sampling *without replacement* from a *finite population* of size $N$, and the sample size $n$ is more than 5% of the population (i.e., $n/N > 0.05$), the Finite Population Correction (FPC) must be applied:

1. $mu_(overline(X)) = mu$
2. $sigma_(overline(X))^2 = sigma^2/n ((N-n)/(N-1))$
3. $sigma_(overline(X)) = sigma/sqrt(n) sqrt((N-n)/(N-1))$

If $n/N <= 0.05$, the FPC is close to 1 and can be ignored; the independence formulas provide a good approximation.

Assuming normality or large enough $n$ for the CLT to apply:

$
  overline(X) approx N(mu, sigma^2/n ((N-n)/(N-1))) \
  Z = (overline(X)-mu) / (sigma/sqrt(n) sqrt((N-n)/(N-1)))
$

Sampling Distribution of the Sample MeanSummary: $n >= 30$ is about normality via the CLT. The FPC is used when $n/N > 0.05$ (sampling without replacement from a finite population). These are separate conditions that can occur together.

=== To Solve Problems

*Case 1*: Known $sigma$ and Normal Population
If the population is normal ($X tilde N(mu, sigma^2)$) and the population standard deviation ($sigma$) is *known*, then $overline(X)$ is exactly normal for any $n$.

$ overline(X) tilde N(mu, sigma^2/n) $
$ Z = (overline(X) - mu) / (sigma/sqrt(n)) tilde N(0, 1) $

*Case 2*: Known $sigma$ and Large Sample (CLT)
If the population is *not* normal (or distribution is unknown) but $n >= 30$, we apply the *Central Limit Theorem*. We still use the Z-score.

$ overline(X) approx N(mu, sigma^2/n) $
$ Z = (overline(X) - mu) / (sigma/sqrt(n)) approx N(0, 1) $

*Case 3*: Unknown $sigma$ and Small Sample (t-student)
If the population is normal but $sigma$ is *unknown* and the sample is small ($n < 30$), we must use the sample standard deviation ($s$) and the *t-student distribution* with $n - 1$ degrees of freedom.

$ T_((n-1)) = (overline(X) - mu) / (s/sqrt(n)) $

_Note: The t-distribution is used because $s$ is only an estimate of $sigma$, adding more uncertainty to the calculation._


#pagebreak()


== Sampling Distribution of the Sample Variance $S^2$

Let $X_1, X_2, dots, X_n$ be a random sample from a normal population with mean $mu$ and variance $sigma^2$. The sample variance is defined as:

$
  S^2 = 1/(n-1) sum_(i=1)^n (X_i - overline(X))^2
$

=== Distribution of $S^2$

If the population is *normal*, then the random variable:

$
  ((n-1)S^2)/sigma^2 tilde chi_(n-1)^2
$

follows a *chi-square distribution* with $n-1$ degrees of freedom.

_Properties of the chi-square distribution:_
- Always non-negative (since it's a sum of squares).
- Skewed to the right, especially for small degrees of freedom.
- As $"df"$ increases, the distribution becomes more symmetric and approaches a normal distribution.
- Mean: $E[chi^2] = "df"$
- Variance: $"Var"[chi^2] = 2 dot "df"$

=== Why $n-1$ degrees of freedom?

When calculating $S^2$, we use $overline(X)$ as an estimate of $mu$. This consumes one degree of freedom because $overline(X)$ imposes the constraint:

$
  sum_(i=1)^n (X_i - overline(X)) = 0
$

So even though there are $n$ deviations $(X_i - overline(X))$, only $n-1$ of them are free to vary independently.

=== Conditions Required

- The population must be *normally distributed*.
- The chi-square result does *not* rely on large sample sizes (it is exact for normal populations).
- If the population is *not normal*, the distribution of $S^2$ is not chi-square, and this approach is not valid.

#pagebreak()

== Sampling Distribution of the Sample Proportion $hat(p)$

The sample proportion $hat(p)$ is used when we are interested in a *categorical variable* with two possible outcomes (success/failure). It estimates the true population proportion $p$.

=== Definition

Let $X$ be the number of successes in a random sample of size $n$. Then:

$
  hat(p) = X/n
$

Where $X tilde "Binomial"(n, p)$.

=== Mean and Variance

For a random sample:

1. $mu_(hat(p)) = E[hat(p)] = p$
2. $sigma_(hat(p))^2 = "Var"(hat(p)) = (p(1-p))/n$
3. $sigma_(hat(p)) = sqrt((p(1-p))/n)$

$hat(p)$ is an *unbiased estimator* of $p$, meaning its expected value equals the true population proportion.

=== Normal Approximation

By the *Central Limit Theorem*, for sufficiently large $n$, the sampling distribution of $hat(p)$ is approximately normal:

$
  hat(p) approx N(p, (p(1-p))/n)
$

So the standardized statistic is:

$
  Z = (hat(p) - p) / sqrt((p(1-p))/n) tilde N(0,1) \
  mu = p \
  sigma = sqrt((p(1-p))/n)
$

=== Conditions for Normal Approximation

The normal approximation is valid when *both* of the following conditions are met:

$
  n p >= 10 space "and" space n(1-p) >= 10
$

Alternatively, some textbooks use the more conservative condition:

$
  n p >= 5 space "and" space n(1-p) >= 5
$

These conditions ensure that the binomial distribution is sufficiently symmetric and that the normal approximation is reasonable. If these conditions are not met, exact binomial methods should be used instead.

=== Finite Population Correction (FPC)

When sampling *without replacement* from a *finite population* of size $N$, and $n/N > 0.05$, apply the FPC:

$
  sigma_(hat(p))^2 = (p(1-p))/n dot (N-n)/(N-1)
$


#pagebreak()


== Sampling Distribution of the Difference of Two Means $overline(X)_1 - overline(X)_2$

When comparing two populations, we often want to estimate or test the difference between their means: $mu_1 - mu_2$. The natural estimator is the difference of the sample means: $overline(X)_1 - overline(X)_2$.

=== Mean and Variance

Let $overline(X)_1$ be the sample mean from population 1 (size $n_1$, mean $mu_1$, variance $sigma_1^2$)
and $overline(X)_2$ from population 2 (size $n_2$, mean $mu_2$, variance $sigma_2^2$).

Assuming the samples are *independent*:

1. $mu_(overline(X)_1 - overline(X)_2) = E[overline(X)_1 - overline(X)_2] = mu_1 - mu_2$
2. $sigma_(overline(X)_1 - overline(X)_2)^2 = "Var"(overline(X)_1 - overline(X)_2) = (sigma_1^2)/(n_1) + (sigma_2^2)/(n_2)$
3. $sigma_(overline(X)_1 - overline(X)_2) = sqrt((sigma_1^2)/(n_1) + (sigma_2^2)/(n_2))$

The variances *add* because the samples are independent: $"Var"(a X - b Y) = a^2 "Var"(X) + b^2 "Var"(Y)$ when $X$ and $Y$ are independent.

=== Case 1: Both $sigma_1^2$ and $sigma_2^2$ Known + Normal Populations (or Large $n$)

If both populations are normal (or both $n_1 >= 30$ and $n_2 >= 30$ by CLT), then:

$
  overline(X)_1 - overline(X)_2 tilde N(mu_1 - mu_2, (sigma_1^2)/(n_1) + (sigma_2^2)/(n_2))
$

The standardized statistic is:

$
  Z = ((overline(X)_1 - overline(X)_2) - (mu_1 - mu_2)) / sqrt((sigma_1^2)/(n_1) + (sigma_2^2)/(n_2)) tilde N(0,1)
$

=== Case 2: Both $sigma_1^2$ and $sigma_2^2$ Unknown but Equal ($sigma_1^2 = sigma_2^2 = sigma^2$) + Normal Populations

When the population variances are unknown but can be assumed equal, we pool the sample variances:

$
  S_p^2 = ((n_1 - 1)S_1^2 + (n_2 - 1)S_2^2) / (n_1 + n_2 - 2)
$

The test statistic follows a t-distribution with $n_1 + n_2 - 2$ degrees of freedom:

$
  T = ((overline(X)_1 - overline(X)_2) - (mu_1 - mu_2)) / (S_p sqrt(1/n_1 + 1/n_2)) tilde t_(n_1 + n_2 - 2)
$

=== Case 3: Both $sigma_1^2$ and $sigma_2^2$ Unknown and Unequal ($sigma_1^2 != sigma_2^2$) + Normal Populations

This is the *Welch's t-test* (or Satterthwaite approximation). The test statistic is:

$
  T = ((overline(X)_1 - overline(X)_2) - (mu_1 - mu_2)) / sqrt((S_1^2)/(n_1) + (S_2^2)/(n_2))
$

The degrees of freedom are approximated by:

$
  d f = (((S_1^2)/(n_1) + (S_2^2)/(n_2))^2) / (((S_1^2)/(n_1))^2/(n_1 - 1) + ((S_2^2)/(n_2))^2/(n_2 - 1))
$

Welch's t-test is generally preferred over the pooled t-test because it does not assume equal variances. However, the df will be smaller, making the test more conservative.

=== Case 4: Large Samples + Unknown Variances ($n_1 >= 30$, $n_2 >= 30$)

By the Central Limit Theorem, we can use the normal approximation even with unknown variances:

$
  Z = ((overline(X)_1 - overline(X)_2) - (mu_1 - mu_2)) / sqrt((S_1^2)/(n_1) + (S_2^2)/(n_2)) approx N(0,1)
$

=== Summary Table

#table(
  columns: 4,
  [*Case*], [*Conditions*], [*Distribution*], [*df*],
  [Known $sigma_1^2$, $sigma_2^2$], [Normal pops. or large $n$], [$Z$ (Normal)], [N/A],
  [Unknown, equal $sigma^2$], [Normal pops.], [$t$ (Student)], [$n_1 + n_2 - 2$],
  [Unknown, unequal $sigma^2$], [Normal pops.], [$t$ (Welch)], [Satterthwaite approx.],
  [Large samples], [$n_1, n_2 >= 30$], [$Z$ approx.], [N/A],
)

=== Assumptions

- The two samples are *independent* of each other.
- Each sample is a random sample from its respective population.
- For t-based methods: both populations should be approximately normal (check with QQ-plots or tests).
- For Z-based methods (large samples): CLT applies, normality not required.

=== Decision Flow

When choosing a method:
1. Are variances known? → Use Z.
2. Are variances unknown + normal populations? → Use t (pooled or Welch).
3. Are variances unknown + large samples? → Use Z (CLT).
4. Are the samples paired/dependent? → Use *paired t-test* (not covered here).
