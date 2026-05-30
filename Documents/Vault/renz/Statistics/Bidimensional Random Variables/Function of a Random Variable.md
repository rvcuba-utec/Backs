#statistics 
## Definition
Let $X$ and $Y$ be discrete random variables st. 
$$Y = H(X)$$
in that case ${} y in Y {}$ would be defined:  $forall x in X, space y = H(x)$

### Probabilities of Function of Random Variables
There are to cases, depending on the relation $H(x)$, whether it's **continuous** or **not**
#### Discrete Function
For the probability of one event in $Y$ is the sum of every event of $X$ that maps on $Y$ in that point 
$$
p_x (y_i) = sum _ (H(x) = y_i) p_x (x)
$$
#### Continuous Function
In here I find also 2 cases.

##### Discrete Function of a Continuous Function
Here we have a continuous function mapped onto a discrete variable
$$
P(Y = y_i) = p_y (y_i) = integral_A_j p_x(x) space d x
$$
Where $A_j = {x = X space \/ space H(x) = y_i}$

> [!example] Example
> Let's say that we have a random variable $X$ so that it's PMF is
> $$
> f(x) = cases( 0 &"if" x < 0, 1 &"if" 0 <= x < 1, 2 &"if" x >= 1 )
> $$
> and then we have another random variable defined as
> $$
> Y = cases( 0 &"if" X <= 1/a, 1 &"if" X > 1/a)
> $$
> To find for example $p_Y (0)$
> $$
> p_Y (0) = p_X (x > 1/a) = integral_0^(1/a) a e^(- a x)
> $$
> So the answer is $- e^(-1) + 1$

##### Continuous Function of a Continuous Function
In this case both $X$ and $Y$ are continuous functions. To obtain the PDF of $Y$ we

1. Find the formula of the CDF of $X$
2. Obtain the CDF of $y$ using: $F_Y (y) = P(Y <= y)$ and replace it with $X$, so ${} P(X <= Y^(-1)(y)) {}$
3. Differentiate $G(y)$ to obtain the PDF $g(y)$
4. Find the range of $y$, $R_Y$. Simply by plotting the border ranges in $H(x)$ 

> [!example] Example
> Let $X$ be a random variable with $f_X (x) = x/10, space R_X = (0, 2 sqrt(5))$
> if $Y = H(X) = 2X+6$, find the PDF of $Y$
> 
> 1. First Step
> $$
> F_X (x) = integral_0^x x/10 space d x = [x^2/20]_0^x = x^2/20
> $$
> 2. Second Step 
> $$
> F_Y (y) = P(Y <= y) = P_X (2X+6 <= y) = P_X (X <= (y-6)/2) = F_X ((y-6)/2)
> $$
> 3. Third Step
> $$
> F_Y (y) = ((y-6)^2)/80 space -> space f_Y (y) = (2(y-6))/80 = (y-6)/40
> $$
> 4. Fourth Step
> $$
> f_Y (y) = (y-6)/40, space R_Y = (6, 4 sqrt(5)+6)
> $$

But, happily we have a formula to find it easier, the [[Change of Variable Theorem]]
