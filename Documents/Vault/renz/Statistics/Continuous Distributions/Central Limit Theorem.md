## Formal Definition
Let $x_1, \, x_2, \, \dots, \, x_n$ be indepentent random variables with both mean and variance finite.

If $Y_n = \sum_{i} x_i$, under **some conditions**, the random variable defined by that will approximately follow a **normal distribution**

$$
Z_n = \frac{\sum_{i=1}^n x_i - \sum_{i=1}^n \mu_i}{\sqrt{\sum_{i=1}^n \sigma_i^2}}
$$

### What are "some conditions"?
If the effect of the sum of each random variable is negligible.

## Corollary
If $x_1, \, x_2, \, \dots, \, x_n$ are equally distributed, then:
$$
Z_n = \frac{\sum_{i=1}^n x_i - n\mu}{\sigma_i^2\sqrt{n}} = \frac{\bar{X} - \mu}{\sigma_i^2/\sqrt{n}}
$$
