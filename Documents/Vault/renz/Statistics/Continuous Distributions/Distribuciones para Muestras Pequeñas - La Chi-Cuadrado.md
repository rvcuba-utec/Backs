Al entrar al terreno de la estadística inferencial (donde sacamos conclusiones sobre una población usando solo una pequeña muestra), la Normal ya no siempre es suficiente. Aquí nacen distribuciones derivadas de la Normal, empezando por la **Distribución Chi-Cuadrado** (pronunciado "ki cuadrado" o "ji cuadrado").

## 1. Teoría Ampliada: ¿Qué es y de dónde sale?
La distribución Chi-Cuadrado no modela datos naturales directamente (como el peso o el salario). Es una distribución **teórica y matemática** que modela **varianzas** y suma de errores al cuadrado.

**Definición Fundamental:**
Si tomas una variable Normal Estándar $Z \sim N(0, 1)$ y la elevas al cuadrado, el resultado ya no tiene forma de campana. Los valores negativos se vuelven positivos, creando una curva asimétrica (sesgada hacia la derecha) que empieza en cero.
$$Z^2  chi^2(1)$$
Esto se lee como: *"Zeta al cuadrado sigue una distribución Chi-Cuadrado con 1 grado de libertad"*.

Si tomas $n$ variables normales estándar **independientes** ($Z_1, Z_2, ..., Z_n$), las elevas al cuadrado y las sumas, obtienes una Chi-cuadrado con $n$ grados de libertad:
$$Z_1^2 + Z_2^2 + Z_3^2 + \dots + Z_n^2 = \chi^2(n)$$

**Propiedades Clave:**
1.  **Siempre es positiva:** Como es suma de cuadrados, la variable toma valores en $[0, \infty)$.
2.  **Parámetros:** Su único parámetro son los **grados de libertad ($n$)**.
3.  **Esperanza (Media):** $E(\chi^2(n)) = n$
4.  **Varianza:** $V(\chi^2(n)) = 2n$
5.  **Propiedad Aditiva:** Si sumas dos variables Chi-cuadrado independientes, los grados de libertad se suman. $\chi^2(n) + \chi^2(m) = \chi^2(n+m)$.

---

## 2. Uso en R-Studio
La sintaxis es idéntica a la Normal, pero cambiando la letra base a `chisq` y usando los grados de libertad (`df` o *degrees of freedom* en inglés):
*   `pchisq(q, df, lower.tail)`: Probabilidad acumulada.
*   `qchisq(p, df, lower.tail)`: Inversa (encuentra el valor crítico $k$).

---

## 3. Ejercicios Desbloqueados (La matemática detrás del PDF)

En tu PDF (Ejemplos 6, 7 y 8), las diapositivas te dan la respuesta en código de R, pero omiten el "truco" algebraico necesario para llegar a ese código. El secreto aquí es **completar cuadrados**. Vamos a destriparlos paso a paso.

### Ejercicio A (Basado en el Ejemplo 6)
**Problema:** Sea la variable $Z_1$ una normal con media 2 y varianza 1. 
Calcule $P( (Z_1 - 6)(Z_1 + 2) + 10 > 0 )$

**Desarrollo paso a paso:**
1.  Sabemos que $Z_1 \sim N(2, 1)$. Para convertirla en una normal *estándar* ($N(0,1)$), debemos restarle su media. Es decir, $(Z_1 - 2) \sim N(0, 1)$.
2.  Operemos la inecuación del problema:
    $(Z_1 - 6)(Z_1 + 2) + 10 > 0$
    $Z_1^2 - 4Z_1 - 12 + 10 > 0$
    $Z_1^2 - 4Z_1 - 2 > 0$
3.  **¡Truco de completar cuadrados!** Queremos forzar que aparezca nuestra normal estándar $(Z_1 - 2)^2$. Sabemos que $(Z_1 - 2)^2 = Z_1^2 - 4Z_1 + 4$.
    Sumamos y restamos 4 a nuestra expresión:
    $(Z_1^2 - 4Z_1 + 4) - 4 - 2 > 0$
    $(Z_1 - 2)^2 - 6 > 0$
4.  Como $(Z_1 - 2) \sim N(0,1)$, entonces **$(Z_1 - 2)^2 \sim \chi^2(1)$**.
    Reemplazamos:
    $\chi^2(1) - 6 > 0 \implies P(\chi^2(1) > 6)$
5.  **Código en R:**
```R
pchisq(6, df=1, lower.tail=FALSE)
# Resultado: 0.01430588 (Coincide con tu diapositiva)
```

---

### Ejercicio B (Basado en el Ejemplo 7)
**Problema:** Sean $Z \sim N(0, 1)$ y $Z_1 \sim N(2, 1)$, independientes. 
Calcular el valor de $k$, si $P(Z^2 + Z_1^2 < 4(Z_1 + k)) = 0.80$.

**Desarrollo paso a paso:**
1.  Pasamos todo a un lado de la inecuación:
    $Z^2 + Z_1^2 - 4Z_1 < 4k$
2.  Completamos cuadrados para $Z_1$ (sumamos 4 a ambos lados):
    $Z^2 + (Z_1^2 - 4Z_1 + 4) < 4k + 4$
    $Z^2 + (Z_1 - 2)^2 < 4k + 4$
3.  Analizamos las variables:
    *   $Z \sim N(0,1) \implies Z^2 \sim \chi^2(1)$
    *   $Z_1 \sim N(2,1) \implies (Z_1 - 2) \sim N(0,1) \implies (Z_1 - 2)^2 \sim \chi^2(1)$
4.  Por la propiedad aditiva: $\chi^2(1) + \chi^2(1) = \chi^2(2)$.
    Llamemos a esta suma $W \sim \chi^2(2)$. La inecuación queda:
    $P(W < 4k + 4) = 0.80$
5.  Buscamos el cuantil en R para el 80% (0.80) con 2 grados de libertad.
```R
valor_critico <- qchisq(0.80, df=2)
# R nos devuelve: 3.218876
```
6.  *El PDF se detiene aquí, pero falta despejar $k$:*
    $4k + 4 = 3.218876$
    $4k = -0.781124$
    **$k = -0.195281$**

---

### Ejercicio C (Basado en el Ejemplo 8 - Propiedades Teóricas)
**Problema:** Sean 4 variables normales estándar independientes $Z_1, Z_2, Z_3, Z_4$.
Calcule $E( (Z_1^2 + Z_2^2 + Z_3^2 + Z_4^2)^2 )$

**Desarrollo paso a paso:**
1.  Sabemos que la suma de 4 normales estándar al cuadrado es una $\chi^2(4)$.
    Sea $X = Z_1^2 + Z_2^2 + Z_3^2 + Z_4^2$. Entonces $X \sim \chi^2(4)$.
2.  Nos están pidiendo la Esperanza matemática de esa variable al cuadrado: $E(X^2)$.
3.  **El super truco estadístico:** Usar la fórmula de la varianza. Sabemos que, para cualquier variable, la varianza es:
    $V(X) = E(X^2) - [E(X)]^2$
4.  Despejamos lo que nos piden:
    $E(X^2) = V(X) + [E(X)]^2$
5.  Por las fórmulas teóricas de la Chi-cuadrado con $n=4$:
    *   $E(X) = n = 4$
    *   $V(X) = 2n = 2(4) = 8$
6.  Reemplazamos:
    $E(X^2) = 8 + (4)^2 = 8 + 16 =$ **$24$**

*(¡Un ejercicio elegante que no requiere ni una sola línea de código en R!)*
