#statistics

> [!abstract] TL;DR
> When given two continuous random variables $X$ and $Y$ with a joint Probability Density Function (PDF) $f_(X,Y)(x,y)$, we often want to find the PDF of a new variable $Z = g(X,Y)$. There are three primary methods to do this:
> 1. **The CDF Method:** Find $P(Z <= z)$ by integrating over the region, then take the derivative.
> 2. **The Jacobian Method:** Use a 2D change of variables, then marginalize.
> 3. **Convolution:** Use direct formulas for sums, differences, products, or quotients of *independent* variables.

---

## 1. The CDF Method (Method of Distribution Functions)

This is the most fundamental method. It works by finding the Cumulative Distribution Function (CDF) first, and then differentiating it to find the PDF.

### Steps:
1. Express the CDF of $Z$, $F_Z(z)$, as a probability: $F_Z(z) = P(Z <= z) = P(g(X,Y) <= z)$.
2. Set up a double integral of the joint PDF $f_(X,Y)(x,y)$ over the region where $g(X,Y) <= z$:
$$ F_Z(z) = integral_(g(x,y) <= z) f_(X,Y)(x,y) dif x dif y $$
3. Differentiate the resulting CDF with respect to $z$ to obtain the PDF:
$$ f_Z(z) = (d)/(d z) F_Z(z) $$

> [!example]- Example: The CDF Method
> Let $X$ and $Y$ be independent standard exponential random variables, meaning their joint PDF is $f_(X,Y)(x,y) = e^(-x) e^(-y) = e^(-(x+y))$ for $x, y > 0$. Let's find the PDF of their sum, $Z = X + Y$.
> 
> **1. Express the CDF as a probability:**
> $$ F_Z (z) = P(Z <= z) = P(X + Y <= z) $$
> 
> **2. Set up and evaluate the double integral:**
> Since $x, y > 0$, the region where $x + y <= z$ forms a right triangle in the first quadrant bounded by the axes and the line $y = z - x$.
> $$ F_Z (z) = integral_0^z integral_0^(z-x) e^(-(x+y)) d y d x $$
> 
> First, evaluate the inner integral with respect to $y$:
> $$ integral_0^(z-x) e^(-y) d y = [-e^(-y)]_0^(z-x) = 1 - e^(-(z-x)) $$
> 
> Next, substitute this back into the outer integral with respect to $x$:
> $$ F_Z (z) = integral_0^z e^(-x) (1 - e^(-(z-x))) d x $$
> $$ F_Z (z) = integral_0^z (e^(-x) - e^(-z)) d x $$
> $$ F_Z (z) = [-e^(-x)]_0^z - [x e^(-z)]_0^z $$
> $$ F_Z (z) = (1 - e^(-z)) - z e^(-z) $$
> 
> **3. Differentiate to find the PDF:**
> Now, take the derivative of the CDF with respect to $z$:
> $$ f_Z (z) = (d)/(d z) (1 - e^(-z) - z e^(-z)) $$
> $$ f_Z (z) = 0 + e^(-z) - (e^(-z) - z e^(-z)) $$
> $$ f_Z (z) = z e^(-z) $$
> 
> *Result:* The PDF of $Z$ is $f_Z (z) = z e^(-z)$ for $z > 0$, which is the Gamma(2, 1) distribution!

---

## 2. Convolution (Formulas for Independent Variables)

If $X$ and $Y$ are **independent** (meaning $f_(X,Y)(x,y) = f_X(x)f_Y(y)$), we can use derived formulas for common operations. These formulas are special cases of the Jacobian method.

### Sum ($Z = X + Y$)
This operation is called a convolution.
$$ f_Z (z) = integral_(-oo)^oo f_X (x) f_Y (z-x) d x = integral_(-oo)^oo f_X (z-y) f_Y (y) d y $$

### Difference ($Z = X - Y$)
$$ f_Z (z) = integral_(-oo)^oo f_X (x) f_Y (x-z) d x $$

### Product ($Z = X dot Y$)
$$ f_Z (z) = integral_(-oo)^oo f_X (x) f_Y (z/x) 1/abs(x) d x $$

### Quotient ($Z = X / Y$)
$$ f_Z (z) = integral_(-oo)^oo f_X (z dot y) f_Y (y) abs(y) dif y $$

> [!warning] Integration Limits
> When applying convolution formulas, **always check your bounds**. Even though the formula states $integral_(-oo)^oo$, the actual bounds will be restricted by the domain/support of $X$ and $Y$. For example, if $X,Y >= 0$, the sum integral bounds become $integral_0^z$.

---
## Related Topics
- [[Probability Density Function]]
- [[Cumulative Distribution Function]]
- [[Jacobian Matrix and Determinant]]
- [[Marginal Probability]]