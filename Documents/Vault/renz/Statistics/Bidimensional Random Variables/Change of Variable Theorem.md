#statistics
Let $X$ be a continuous random variable that satisfies $f(x) > 0$. For $x in (a, b)$ and $Y = H(X)$ is also a continuous function of $X$, strictly increasing or decreasing.
## Formula
$$
f_Y (y) = f_X (f_Y^(-1) (y)) dot abs( d/(d y) f_Y^(-1) (y))
$$
- $"if" f_Y^(-1) (y) "is increasing" -> H(a) <= y <= H(b)$
- $"if" f_Y^(-1) (y) "is decreasing" -> H(a) <= y <= H(b)$

> [!example] Example
> Let $X$ be a random variable with $f_X (x) = x/10, space R_X = (0, 2 sqrt(5))$
> If $Y = H(X) = 2X+6$, find the PDF of $Y$
> 
> 1. Replacing
> $$
> f_Y (y) &= f_X ((y-6)/2) dot abs(d/(d y) ((y-6)/2)) \
> &= (y-6)/20 dot abs(1/2) \
> f_Y (y) &= (y-6)/40
> $$
> 2. Find $R_Y$, since the function is increasing
> $$
> R_Y = (6, 2sqrt(5))
> $$

