## 1. Teoría Ampliada: La Magia de las Combinaciones Lineales
Una de las propiedades matemáticas más hermosas y útiles de la distribución Normal es que **cualquier combinación lineal de variables aleatorias normales independientes resulta en otra variable aleatoria que también es perfectamente Normal**. 

¿Qué significa esto en la práctica? Si sumas, restas o multiplicas por constantes diferentes procesos que son normales, el resultado final no cambia de "forma" (sigue siendo una campana de Gauss), solo cambian su centro (media) y su ancho (varianza).

**Teorema Fundamental (Asumiendo Independencia):**
Sean $X \sim N(\mu_X, \sigma_X^2)$ y $Y \sim N(\mu_Y, \sigma_Y^2)$ dos variables aleatorias continuas e **independientes**, y sean $a$ y $b$ números constantes reales. Si definimos una nueva variable $W = aX \pm bY$, entonces $W$ se distribuye de manera normal:
$$W \sim N(\mu_W, \sigma_W^2)$$

Donde los nuevos parámetros se calculan así:
1.  **Esperanza (Media):** Sigue la lógica algebraica básica.
$$\mu_W = E(aX \pm bY) = a\mu_X \pm b\mu_Y$$
2.  **Varianza (¡ATENCIÓN AQUÍ!):** Las varianzas **siempre se suman**, incluso si estás restando las variables. Esto se debe a que restar variables añade incertidumbre, no la reduce. Además, las constantes salen elevadas al cuadrado.
$$\sigma_W^2 = V(aX \pm bY) = a^2\sigma_X^2 + b^2\sigma_Y^2$$
    *(Nota vital: Para operar, debes usar varianzas $\sigma^2$. Si el problema te da desviaciones estándar $\sigma$, debes elevarlas al cuadrado primero).*

---

## 2. Ejercicio Práctico Mejorado: Ensamblaje y Tolerancias

Vamos a tomar el problema de la fábrica de puertas del PDF original (Ejemplo 5) y lo vamos a resolver de dos maneras diferentes, añadiendo un escenario adicional de control de calidad.

**Contexto:**
Una fábrica produce puertas rectangulares. 
*   El **Largo ($L$)** sigue una distribución normal con media $2.40$ m y desviación estándar de $24$ cm.
*   El **Ancho ($W$)** sigue una distribución normal con media $1.20$ m y desviación estándar de $18$ cm.
*(Se asume que el corte del ancho y del largo son procesos independientes).*

### Misión 1: Calcular la probabilidad de que el perímetro de una puerta supere los 7 metros.

**Paso 1: Estandarizar unidades.**
El mayor enemigo en estos problemas son las unidades mixtas. Pasemos todo a metros.
*   $L \sim N(\mu_L = 2.4, \sigma_L = 0.24)$
*   $W \sim N(\mu_W = 1.2, \sigma_W = 0.18)$

**Paso 2: Definir la variable objetivo (Perímetro).**
El perímetro es $P = 2L + 2W$. Notamos que es una combinación lineal con $a=2$ y $b=2$.

**Paso 3: Calcular los nuevos parámetros.**
*   **Media del Perímetro:** $\mu_P = 2(2.4) + 2(1.2) = 4.8 + 2.4 = 7.2$ metros.
*   **Varianza del Perímetro:** $\sigma_P^2 = 2^2(\sigma_L)^2 + 2^2(\sigma_W)^2$
    $\sigma_P^2 = 4(0.24^2) + 4(0.18^2) = 4(0.0576) + 4(0.0324) = 0.2304 + 0.1296 = 0.36 \text{ m}^2$
*   **Desviación Estándar del Perímetro:** $\sigma_P = \sqrt{0.36} = 0.6$ metros.

Entonces, la nueva variable es **$P \sim N(7.2, 0.36)$** (usando la notación de varianza).

**Paso 4: Calcular la probabilidad.**
Buscamos $P(P > 7)$.
*   En R: `pnorm(7, mean = 7.2, sd = 0.6, lower.tail = FALSE)`
*   **Resultado:** $0.6305$ o **$63.05\%$**

*(Nota sobre el PDF: En las diapositivas, el profesor dividió toda la inecuación entre 2 astutamente. Dijo: $2L + 2W > 7 \rightarrow L + W > 3.5$. Ambas formas matemáticas llegan exactamente al mismo resultado `pnorm(3.5, 3.6, 0.30, lower.tail=F)`).*

---

### Misión 2: Probabilidad de variables comparadas (La Resta)
**Pregunta:** ¿Cuál es la probabilidad de que el largo de una puerta elegida al azar sea **más del doble** que su ancho?

**Análisis:**
Buscamos $P(L > 2W)$. Para resolver esto usando combinaciones lineales, debemos pasar todas las variables a un lado de la inecuación para compararlas con cero:
$P(L - 2W > 0)$

Definamos la nueva variable **Diferencia ($D$)**: $D = L - 2W$. Aquí $a=1, b=2$.

**Calculamos parámetros para $D$:**
*   **Media:** $\mu_D = \mu_L - 2\mu_W = 2.4 - 2(1.2) = 2.4 - 2.4 = 0$
*   **Varianza (Sumamos las incertidumbres):** $\sigma_D^2 = 1^2(0.24)^2 + (-2)^2(0.18)^2$
    $\sigma_D^2 = 0.0576 + 4(0.0324) = 0.0576 + 0.1296 = 0.1872$
*   **Desviación estándar:** $\sigma_D = \sqrt{0.1872} \approx 0.4326$

Entonces, $D \sim N(0, 0.1872)$.

Queremos $P(D > 0)$. Como la media de la diferencia es exactamente 0 y la distribución normal es perfectamente simétrica, la mitad de los valores estarán por encima de 0 y la otra mitad por debajo.
*   En R: `pnorm(0, mean = 0, sd = 0.4326, lower.tail = FALSE)`
*   **Resultado analítico e intuitivo:** $0.5$ o **$50\%$**.

---

## 3. Ejemplo Aplicado a Finanzas / Negocios (Extra)
**Contexto:** Los ingresos mensuales de un local de café en San Isidro son $I \sim N(15000, 2000^2)$ soles. Sus costos operativos fijos y variables mensuales son $C \sim N(11000, 1500^2)$ soles. 
¿Cuál es la probabilidad de que la cafetería opere con **pérdidas** en un mes dado?

**Resolución:**
1.  Definimos Ganancia (Utilidad): $U = I - C$
2.  $\mu_U = 15000 - 11000 = 4000$ soles esperados de ganancia.
3.  $\sigma_U^2 = (1^2)(2000^2) + (-1^2)(1500^2) = 4,000,000 + 2,250,000 = 6,250,000$
4.  $\sigma_U = \sqrt{6,250,000} = 2500$ soles.
5.  Hay pérdidas cuando la Utilidad es menor a 0: $P(U < 0)$.
6.  Código en R: `pnorm(0, mean = 4000, sd = 2500)`
7.  **Resultado:** $0.0548$ o **$5.48\%$**. Hay casi un 5.5% de riesgo mensual de reportar pérdidas.

---

Dime **"next"** para adentrarnos en las distribuciones para **Muestras Pequeñas**, empezando por la **Distribución Chi-Cuadrado ($\chi^2$)**, cómo surge, para qué sirve en la vida real y cómo se calcula.