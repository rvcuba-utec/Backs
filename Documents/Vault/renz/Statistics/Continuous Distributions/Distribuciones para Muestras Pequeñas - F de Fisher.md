Llegamos a la última y más compleja de las distribuciones de este bloque. La **Distribución F de Fisher-Snedecor** es el "jefe final" de este tema, pero no te preocupes, con la misma lógica de los bloques anteriores la vamos a dominar.

## 1. Teoría Ampliada: ¿Para qué sirve en la vida real?
Mientras que la T de Student sirve para estudiar *medias* de muestras pequeñas, la F de Fisher sirve para comparar **varianzas** (dispersión). Es el motor matemático detrás de una de las pruebas estadísticas más famosas del mundo: el **ANOVA** (Análisis de Varianza), muy usado en agricultura, medicina y *machine learning* para saber si diferentes tratamientos/modelos tienen efectos diferentes.

**Definición Matemática:**
La F de Fisher se genera dividiendo **dos distribuciones Chi-cuadrado independientes**, cada una dividida previamente por sus respectivos grados de libertad.

Sean $U \sim \chi^2(m)$ y $V \sim \chi^2(n)$ variables independientes. La variable F se define como:
$$F(m, n) = \frac{U/m}{V/n}$$
*   **$m$**: Grados de libertad del numerador.
*   **$n$**: Grados de libertad del denominador.
*(Nota: El orden importa muchísimo. $F(m,n)$ no es lo mismo que $F(n,m)$).*

Al igual que la Chi-cuadrado, la distribución F **siempre es positiva** y tiene una forma asimétrica (sesgada a la derecha).

---

## 2. Destripando los Ejemplos 10 y 11: Transformaciones Extremas
Los ejemplos de tu PDF muestran una inecuación que mágicamente se convierte en una probabilidad `pf()`. Vamos a revelar los pasos algebraicos ocultos, usando el poderoso truco de **completar cuadrados**.

### Ejercicio 10 (Paso a paso)
**Problema:**
Sean $Z_2, Z_3, Z_4$ normales estándar ($N(0,1)$).
Sea $Z_1$ una normal con media $\mu=1$ y varianza $\sigma^2=4$.
Calcule $P(Z_1^2 - Z_2^2 - Z_3^2 - Z_4^2 + 1 < 2Z_1)$.

**Resolución:**
1.  **Agrupar a la familia $Z_1$:** Pasamos el $2Z_1$ al lado izquierdo y pasamos las otras $Z$ al lado derecho:
    $Z_1^2 - 2Z_1 + 1 < Z_2^2 + Z_3^2 + Z_4^2$
2.  **Factorizar el lado izquierdo (Trinomio cuadrado perfecto):**
    $(Z_1 - 1)^2 < Z_2^2 + Z_3^2 + Z_4^2$
3.  **Estandarizar $Z_1$:** Sabemos que $Z_1 \sim N(1, 4)$. Su desviación estándar es $\sigma = \sqrt{4} = 2$.
    Para volverla estándar, le restamos la media (1) y la dividimos entre la desviación (2): $\frac{Z_1 - 1}{2} \sim N(0,1)$.
4.  **Adaptar la inecuación:** Para lograr esa fracción, dividimos toda la inecuación entre $4$ (que es $2^2$):
    $\frac{(Z_1 - 1)^2}{4} < \frac{Z_2^2 + Z_3^2 + Z_4^2}{4}$
5.  **Identificar las Chi-cuadrados:**
    *   Lado izquierdo: Es una normal estándar al cuadrado $\implies \chi^2(1)$.
    *   Lado derecho (arriba): Son 3 normales estándar al cuadrado $\implies \chi^2(3)$.
    Reescribimos: $\chi^2(1) < \frac{\chi^2(3)}{4}$
6.  **Armar la F de Fisher:** Queremos la estructura $F(1, 3) = \frac{\chi^2(1)/1}{\chi^2(3)/3}$.
    Pasamos $\chi^2(3)$ dividiendo al lado izquierdo:
    $\frac{\chi^2(1)}{\chi^2(3)} < \frac{1}{4}$
    Para que quede exactamente como la fórmula de F, el numerador debe estar dividido por 1 (ya está) y el denominador por 3. Es decir, multiplicamos ambos lados de la inecuación por 3:
    $3 \cdot \frac{\chi^2(1)}{\chi^2(3)} < 3 \cdot \frac{1}{4}$
    $\frac{\chi^2(1) / 1}{\chi^2(3) / 3} < \frac{3}{4}$
7.  **Sustitución final:**
    $P(F(1, 3) < 0.75)$
8.  **Código R (Exactamente como en tu PDF):**
```R
pf(0.75, df1=1, df2=3)
# Resultado: 0.5498151
```

---

### Ejercicio 11 (Reto de consolidación)
Es la misma lógica, pero con valores distintos.
*   $Z_1 \sim N(2, 9) \implies \mu=2, \sigma=3$
*   Inecuación: $Z_1^2 - Z_2^2 - Z_3^2 - Z_4^2 + 4 < 4Z_1$

**Pasos rápidos:**
1. Agrupar: $Z_1^2 - 4Z_1 + 4 < Z_2^2 + Z_3^2 + Z_4^2$
2. Trinomio: $(Z_1 - 2)^2 < Z_2^2 + Z_3^2 + Z_4^2$
3. Estandarizar $Z_1$ dividiendo entre $\sigma^2 = 9$:
   $\frac{(Z_1 - 2)^2}{9} < \frac{Z_2^2 + Z_3^2 + Z_4^2}{9}$
4. Sustituir por Chi-cuadrado: $\chi^2(1) < \frac{\chi^2(3)}{9}$
5. Despejar formando fracciones: $\frac{\chi^2(1)}{\chi^2(3)} < \frac{1}{9}$
6. Multiplicar por 3 para armar el $F(1, 3)$:
   $\frac{\chi^2(1)/1}{\chi^2(3)/3} < \frac{3}{9}$
7. Simplificar 3/9 a 1/3:
   $P(F(1, 3) < 1/3)$
8. **Código en R:** `pf(1/3, df1=1, df2=3)` (Resultado: 0.3958)

---

## 3. Destripando el Ejercicio 12: Inversa de F (El detalle que el PDF omite)

**Problema:**
$Z_1, Z_2, Z_3, Z_4, Z_5 \sim N(0,1)$. Calcular $k$ si $P(kZ_1^2 + kZ_2^2 < Z_3^2 + Z_4^2 + Z_5^2) = 0.5$.

1.  **Factorizamos e identificamos Chi-cuadrados:**
    $k(Z_1^2 + Z_2^2) < (Z_3^2 + Z_4^2 + Z_5^2)$
    Sustituimos por Chi: $k \cdot \chi^2(2) < \chi^2(3)$
2.  **Buscamos formar una F.** La F en el código de tu profe tiene 3 y 2 grados de libertad, así que construiremos una $F(3, 2)$.
    Pasamos la $\chi^2(2)$ dividiendo:
    $k < \frac{\chi^2(3)}{\chi^2(2)}$
3.  **Adaptamos a la fórmula F:** Sabemos que $F(3, 2) = \frac{\chi^2(3)/3}{\chi^2(2)/2} = \frac{2 \cdot \chi^2(3)}{3 \cdot \chi^2(2)}$.
    Para que el lado derecho de nuestra inecuación se convierta en una F, multiplicamos toda la inecuación por $\frac{2}{3}$:
    $\frac{2k}{3} < \frac{2}{3} \cdot \frac{\chi^2(3)}{\chi^2(2)}$
    $\frac{2k}{3} < F(3, 2)$
4.  **Reescribimos la probabilidad:**
    El problema nos dice que $P\left(F(3, 2) > \frac{2k}{3}\right) = 0.5$. *(Nota que invertí la inecuación para leerla desde la F).*
5.  **Uso de R-Studio:**
    Buscamos el valor crítico en R que deja un 50% de área a su derecha (cola superior).
```R
Q <- qf(0.5, df1=3, df2=2, lower.tail=FALSE)
# R devuelve: 1.134943
```
6.  **¡Cuidado aquí!** El PDF te muestra la captura de R que da `1.134943` y parece detenerse ahí. ¡Pero ese no es el valor de $k$! Ese es el valor de $\frac{2k}{3}$.
    Para responder al problema correctamente, falta despejar $k$:
    $\frac{2k}{3} = 1.134943$
    $k = \frac{3 \cdot 1.134943}{2}$
    **$k = 1.7024$**

*(Es muy común en clases universitarias que los profesores pongan la captura del código base y esperen que el estudiante haga ese último despeje algebraico en su examen).*
