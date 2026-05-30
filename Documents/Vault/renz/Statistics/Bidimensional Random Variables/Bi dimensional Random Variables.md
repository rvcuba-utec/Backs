#statistics
## Definition
Sometimes, an experiment give us more than one numerical result, in that case we can assign a random variable, two results
$$
R_(X times Y) = { (x,y) space \/ space x in R_X, space y in R_Y} 
$$
### Joint Probability Distribution
We define
$$
P (x,y) = P(X = x, Y =y)
$$
This is called the Joint Probability Distribution and it follows:
1. $p(x,y) >= 0$
2. $sum_(x in R_X) sum_(y in R_Y) p (x,y) = 1$
3. $P((X,Y) in A) = sum_((x,y) in A) p(x,y)$

## Marginal Distributions
Like a partial derivative, we are only interested in one variable

### Discrete Functions
In this case to find the probability of a certain value of $X$.
$$
P_X (x) = sum_(y in R_Y | X = x) P(X = x, Y = y) = sum_(y in R_Y | X = x) P(x,y)
$$

### Continuous Functions
Similar to the discrete version, but we find now the probability of a range lets say $x in (a,b)$
$$
P_X (a < x < b) = integral_a^b f(x,y) space d y
$$
It's important to remember that it is integrated by the opposite random variable that we want to get the marginal distribution 

## Expected value
To find the expected value of a function of both variables
$$
E(H(X,Y)) = integral_(- infinity) ^ infinity integral_(- infinity) ^ infinity H(x,y) dot f(x,y) space d x d y
$$
### Linearity of Expectation
$$
E(a H(X)+b G(Y)) = a E(H(X)) + b E(G(X))
$$
### Theorems
If $X$ and $Y$ are independent
- $E(H(X) dot G(Y)) = E(H(X)) dot E(G(Y))$
- $"Var"(X +- Y) = "Var"(X) +- "Var"(Y)$

## Independent variables
Two random variables are independent if
$$
"Discrete case: " &forall(x,y) in R_(X times Y), space space p(x,y) = p_X (x) times p_Y (y) \
"Continouous case: " &forall(x,y) in R_(X times Y), space space f(x,y) = f_X (x) times f_Y (y)
$$
