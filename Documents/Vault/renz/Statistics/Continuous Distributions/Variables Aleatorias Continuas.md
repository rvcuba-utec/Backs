Una **variable aleatoria continua (VAC)** es aquella que puede tomar un número infinito no numerable de valores dentro de un intervalo de la recta real $\mathbb{R}$. A diferencia de las variables discretas (que se cuentan), las continuas se *miden* (ej. tiempo, peso, distancia, dinero).

**Rigurosidad Matemática:**
Formalmente, una función $X: \Omega \rightarrow \mathbb{R}$ es una VAC si existe una función no negativa $f(x)$, llamada **Función de Densidad de Probabilidad (FDP)**, tal que para cualquier intervalo $[a, b]$:
$$P(a \le X \le b) = \int_{a}^{b} f(x) dx$$

**Propiedades clave que no siempre te enseñan al principio:**
1. **La probabilidad en un punto exacto es cero:** Para cualquier valor específico $c$, $P(X = c) = 0$. Esto se debe a que el área bajo la curva en un solo punto (una línea) es cero. Por lo tanto: $P(a \le X \le b) = P(a < X < b)$.
2. El área total bajo la curva de FDP siempre es 1: $\int_{-\infty}^{\infty} f(x) dx = 1$.