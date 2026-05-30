#statistics 
## CDF to PDF
If you have a joint CDF denoted as $F_(X,Y) (x,y)$, the joint PDF $f_(X,Y) (x,y)$ is obtained by taking the **second mixed partial derivative**.

The fundamental formula is:
$$
f_(X,Y)(x,y) = partial^2/(partial x partial y) F_(X,Y)(x,y)  
$$


### Steps for the calculation:
1. **Differentiate with respect to the first variable:** Take your function $F(x,y)$ and differentiate it with respect to ${} x$, treating $y$ as a constant.
2. **Differentiate the result with respect to the second variable:** Take the result from step 1 and differentiate it with respect to $y$, this time treating $x$ as a constant.
3. **Define the support:** Remember that the PDF is only valid over the range of values where the CDF is defined (typically where it is not 0 or 1).

## Practical Example

Suppose you have the following joint CDF for $0 <= x <= 1$ and $0 <= y <= 1$:
$$
F_{X,Y}(x,y) = x y (x + y) / 2 = (x^2 y + x y^2) / 2
$$
- Step 1: Differentiate with respect to $x$
$$
partial / (partial x) ( (x^2 y + x y^2) / 2 ) = x y + y^2 / 2
$$
- Step 2: Differentiate the result with respect to $y$
$$
partial / (partial y) ( x y + y^2 / 2 ) = x + y
$$
- Result: The joint PDF is:

$$
f_(X,Y)(x,y) = x + y
$$

for $0 <= x <= 1$, $0 <= y <= 1$, and 0 otherwise.
