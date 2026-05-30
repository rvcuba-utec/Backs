Es la distribución continua más importante en estadística, principalmente gracias al **Teorema del Límite Central**, el cual establece que la suma de muchas variables aleatorias independientes tiende a seguir una distribución normal, sin importar la distribución original de dichas variables.

**Notación:** $X \sim N(\mu, \sigma^2)$
*   **$\mu$ (Media):** Parámetro de *localización*. Determina dónde está el centro de la campana.
*   **$\sigma^2$ (Varianza) / $\sigma$ (Desviación Estándar):** Parámetro de *escala*. Determina qué tan ancha o estrecha es la campana.

**Función de Densidad:**
$$f(x) = \frac{1}{\sigma\sqrt{2\pi}} e^{-\frac{1}{2}\left(\frac{x-\mu}{\sigma}\right)^2}$$
*(Nota: Aunque la fórmula asusta, en la práctica moderna jamás la integramos a mano; usamos software como R).*

### La Normal Estándar ($Z$)
Para simplificar cálculos matemáticos históricos, se creó la variable estándar $Z \sim N(0, 1)$ (media 0, desviación estándar 1). 
Cualquier variable Normal $X$ se puede "estandarizar" restándole su media y dividiéndola por su desviación estándar:
$$Z = \frac{X - \mu}{\sigma}$$
Esto permite comparar manzanas con naranjas. Por ejemplo, comparar el rendimiento de un estudiante en un examen de Matemáticas (calificado sobre 20) con uno de Historia (calificado sobre 100) observando a cuántas desviaciones estándar ($\sigma$) se encuentran de sus respectivas medias ($\mu$).

---

## 3. Uso de R-Studio para la Normal
En lugar de tablas obsoletas, usamos 4 funciones base en R (prefijos `p`, `q`, `d`, `r`):

*   `pnorm(q, mean, sd, lower.tail)`: **P**robabilidad Acumulada. Calcula $P(X \le q)$. Si `lower.tail = FALSE`, calcula $P(X > q)$.
*   `qnorm(p, mean, sd, lower.tail)`: **Q**uantil (Inversa). Le das una probabilidad $p$ (área) y te devuelve el valor $k$ en el eje X.
*   `dnorm(x, mean, sd)`: **D**ensidad. Te da la altura de la curva en $x$ (útil para graficar, no para probabilidades).
*   `rnorm(n, mean, sd)`: **R**andom. Genera $n$ valores aleatorios simulados de esa distribución normal.

---

## 4. Ejercicio Integral Mejorado

**Contexto:** Una empresa embotelladora de agua tiene una máquina que llena botellas. El volumen de agua depositado en cada botella sigue una distribución normal con una media de $\mu = 502$ ml y una desviación estándar de $\sigma = 4$ ml. Las regulaciones de calidad exigen que las botellas tengan entre 495 ml y 510 ml.

**Pregunta A:** ¿Qué porcentaje de las botellas cumplen con la regulación de calidad?
*   **Desarrollo analítico:** Buscamos $P(495 < X < 510)$.
    Por propiedad de integrales (o áreas): $P(a < X < b) = P(X < b) - P(X < a)$
    $P(495 < X < 510) = P(X < 510) - P(X < 495)$
*   **Código en R:**
```R
prob_a <- pnorm(510, mean=502, sd=4) - pnorm(495, mean=502, sd=4)
# Resultado: 0.9371 (93.71%)
```

**Pregunta B:** El 5% de las botellas con mayor cantidad de agua sufren derrames al taparse. ¿A partir de qué volumen en mililitros una botella corre riesgo de derrame?
*   **Desarrollo analítico:** Buscamos un cuantil $k$ tal que el área a su *derecha* sea 5% (0.05). Esto equivale a decir que el área a su *izquierda* es 95% (0.95). Buscamos $k$ tal que $P(X > k) = 0.05$.
*   **Código en R:**
```R
# Opción 1 (por la izquierda, 95%):
k <- qnorm(0.95, mean=502, sd=4)

# Opción 2 (directo por la derecha):
k <- qnorm(0.05, mean=502, sd=4, lower.tail=FALSE)
# Resultado: 508.579 ml
```

**Pregunta C (Probabilidad Condicional):** Si seleccionamos al azar una botella y observamos que *pasó el control mínimo* (tiene más de 495 ml), ¿cuál es la probabilidad de que contenga menos de 505 ml?
*   **Desarrollo analítico:** Es una probabilidad condicional $P(A|B) = \frac{P(A \cap B)}{P(B)}$.
    Buscamos $P(X < 505 \mid X > 495)$.
    La intersección entre "ser menor que 505" y "ser mayor que 495" es $P(495 < X < 505)$.
    Por tanto, calculamos: $\frac{P(495 < X < 505)}{P(X > 495)}$
*   **Código en R:**
```R
numerador <- pnorm(505, mean=502, sd=4) - pnorm(495, mean=502, sd=4)

denominador <- pnorm(495, mean=502, sd=4, lower.tail=FALSE)

prob_c <- numerador / denominador
# Resultado: 0.7733 / 0.9599 = 0.8055 (80.55%)
```
