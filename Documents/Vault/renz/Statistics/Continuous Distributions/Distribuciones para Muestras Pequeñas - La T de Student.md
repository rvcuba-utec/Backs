## 1. La fascinante historia detrás de la "T"
A principios del siglo XX, un químico y matemático llamado **William Sealy Gosset** trabajaba para la cervecería **Guinness** en Dublín. Su trabajo era controlar la calidad de la cerveza tomando muestras de cebada y lúpulo. El problema era que tomar grandes muestras (como exigen las reglas de la curva Normal) era muy caro y arruinaba la cerveza. 

Gosset tuvo que inventar una nueva matemática que funcionara con **muestras muy pequeñas** (ej. $n < 30$). Como Guinness le prohibía publicar bajo su propio nombre por secretos industriales, publicó su descubrimiento bajo el seudónimo de **"Student"**. Así nació la distribución T de Student.

**¿Para qué sirve en la práctica?**
Se usa cuando tienes una muestra pequeña y **no conoces la desviación estándar de toda la población** (lo cual pasa el 99% de las veces en la vida real). Tiene forma de campana como la Normal, pero tiene **"colas más gruesas"**. Esto significa que asume que hay más riesgo y más variabilidad porque, al tener pocos datos, tenemos mayor incertidumbre. A medida que tu muestra crece (ej. $n > 30$), la T de Student se encoge y se vuelve exactamente igual a la Normal Estándar.

---

## 2. Teoría Matemática (Lo que muestra tu PDF)

La variable $T$ se construye combinando las dos distribuciones que acabamos de ver: la Normal Estándar ($Z$) y la Chi-cuadrado ($\chi^2$).

Sean dos variables **independientes**:
1.  $Z \sim N(0, 1)$  *(Representa la media de tu muestra).*
2.  $W \sim \chi^2(n)$ *(Representa la varianza/error de tu muestra).*

La variable T de Student con $n$ grados de libertad se define como:
$$T(n) = \frac{Z}{\sqrt{\frac{\chi^2(n)}{n}}}$$

**Propiedades Clave:**
*   **Parámetro:** Solo depende de $n$ (grados de libertad).
*   **Esperanza (Media):** $E(T(n)) = 0$ (Al igual que la normal estándar, está centrada en 0).
*   **Varianza:** $V(T(n)) = \frac{n}{n-2}$ (Válido solo si $n > 2$).
    *Nota que la varianza siempre es un poco mayor a 1, confirmando que tiene las "colas más gruesas" que la Normal Estándar (cuya varianza es exactamente 1).*

---

## 3. Uso en R-Studio
Las funciones siguen la misma lógica, usando la letra `t` y los grados de libertad (`df`):
*   `pt(q, df, lower.tail)`: Probabilidad acumulada $P(T \le q)$.
*   `qt(p, df, lower.tail)`: Inversa. Hallar el valor $k$ dada un área $p$.

---

## 4. Destripando el Ejercicio Avanzado (Ejemplo 9 del PDF)

En tu PDF aparece un problema que parece sacado de una pesadilla algebraica, y la respuesta es solo una línea mágica de código: `pt(1, 4)`. Te voy a enseñar de dónde sale esa magia paso a paso.

**El Problema:**
Sean las variables normales estándar $Z_1, Z_2, Z_3, Z_4, Z_5 \sim N(0,1)$ y todas independientes.
Calcule: $P(\sqrt{Z_2^2 + Z_3^2 + Z_4^2 + Z_5^2} > 2Z_1)$

**El Arte de la Transformación Matemática:**
Nuestra meta es manipular esa inecuación para que se parezca exactamente a la fórmula de la definición de la $T$ de Student: $T = \frac{Z}{\sqrt{W/n}}$.

**Paso 1: Identificar las piezas.**
*   Tenemos a $Z_1$, que es una Normal Estándar aislada. Servirá como el numerador ($Z$).
*   Tenemos la suma de 4 normales estándar al cuadrado: $Z_2^2 + Z_3^2 + Z_4^2 + Z_5^2$. 
    Como vimos en la parte anterior, esto es por definición una **Chi-cuadrado con 4 grados de libertad**.
    Llamémosla $W = Z_2^2 + Z_3^2 + Z_4^2 + Z_5^2 \implies W \sim \chi^2(4)$.

**Paso 2: Reescribir la inecuación con la nueva variable $W$.**
$$P(\sqrt{W} > 2Z_1)$$

**Paso 3: Despejar $Z_1$ para armar la fracción.**
Dividimos todo entre 2:
$$P\left(\frac{\sqrt{W}}{2} > Z_1\right)$$
Es lo mismo que escribir:
$$P\left(Z_1 < \frac{\sqrt{W}}{2}\right)$$

**Paso 4: Forzar la aparición de los grados de libertad ($n=4$).**
Sabemos que $2 = \sqrt{4}$. Sustituimos el 2 en el denominador:
$$P\left(Z_1 < \frac{\sqrt{W}}{\sqrt{4}}\right)$$
Juntamos la raíz del denominador:
$$P\left(Z_1 < \sqrt{\frac{W}{4}}\right)$$

Pasamos la raíz al lado izquierdo dividiendo:
$$P\left(\frac{Z_1}{\sqrt{\frac{W}{4}}} < 1\right)$$

**Paso 5: ¡El momento Eureka!**
Observa bien la fracción que hemos creado a la izquierda:
*   Numerador: $Z_1 \sim N(0,1)$
*   Denominador: La raíz de una $\chi^2(4)$ dividida entre sus grados de libertad (4).

¡Eso es la definición exacta de una variable T de Student con 4 grados de libertad!
Entonces, la fracción entera es igual a $T(4)$.
Sustituimos:
$$P(T(4) < 1)$$

**Paso 6: El cálculo final en R.**
Ahora sí, la línea de código tiene todo el sentido del mundo. Buscamos la probabilidad acumulada por la izquierda (menor que) del valor 1, con 4 grados de libertad.
```R
pt(1, df=4)
# Resultado: 0.8130495 (81.30%)
```
*¡Boom! Acabas de dominar una transformación de variables continuas de nivel universitario avanzado.*

---

Dime **"next"** para abordar la última distribución de este material: la **Distribución F de Fisher-Snedecor**, la cual compara varianzas y es el motor del famosísimo análisis ANOVA. También resolveremos los Ejemplos 10, 11 y 12.