Perfecto. A continuación te presento **un problema resuelto por cada uno de los 13 conceptos** que entran en el Quiz 4. Cada problema está diseñado para aislar el concepto central, aunque a veces se solapen ligeramente con otros. Al final de cada solución indico la conexión con la teoría.

---

### Concepto 1: ¿Qué son las hipótesis estadísticas?
**Problema:**  
**Indica cuáles de las siguientes afirmaciones son hipótesis estadísticas. Justifica.

a) El ingreso promedio de los hogares en Lima es mayor a S/ 2500.\
b) En una encuesta a 200 personas, el 60% prefiere la marca X.\
c) La varianza del peso de las bolsas de azúcar es igual a 4 g².\
d) El tiempo medio de espera en la cola del banco, calculado con los datos de hoy, es menor a 5 minutos.

*Solución:*

- a) *Sí* es hipótesis estadística. Habla de la media poblacional ($mu > 2500$).
- b) *No* es hipótesis estadística. Es un resultado muestral (proporción muestral $p = 0.60$), no un parámetro poblacional.
- c) *Sí* es hipótesis estadística. Habla de la varianza poblacional ($sigma^2 = 4$).
- d) *No* es hipótesis estadística. Se refiere a la media calculada a partir de los datos de hoy, es decir, a $macron(x)$, no a $mu$.

*Conexión:* Recordar que las hipótesis siempre se refieren a parámetros ($mu$, $sigma$, $pi$), no a estadísticos ($macron(x)$, $s$, $p$).**

---

### Concepto 2: Hipótesis nula y alternativa
*Problema:*
Un fabricante afirma que la duración media de sus baterías es de al menos 120 horas. Se sospecha que esta afirmación es exagerada. Escribe $H_0$ y $H_a$ con símbolos.

*Solución:*

- La afirmación del fabricante es “al menos 120 horas” → $mu >= 120$. Esta afirmación se coloca en $H_0$ porque es el supuesto que se quiere poner a prueba.
- La sospecha es que la duración es menor → $mu < 120$ va en $H_a$.

$H_0 : mu >= 120$\
$H_a : mu < 120$ (prueba unilateral izquierda)

*Conexión:* $H_0$ contiene $>=, <=, =$ ; $H_a$ contiene $<, >, !=$. El signo de $H_a$ determina el tipo de cola.

---

### Concepto 3: Formulación de hipótesis (investigación vs. supuesto a rebatir)

*Problema:*
Se desarrolla un nuevo fertilizante y se quiere demostrar que aumenta el rendimiento promedio del maíz, que actualmente es de 4.2 toneladas por hectárea. Formula las hipótesis apropiadas.

*Solución:*

- Lo que se quiere probar es que el nuevo fertilizante *aumenta* el rendimiento → $mu > 4.2$. Esto debe ser $H_a$ (hipótesis de investigación).
- La hipótesis nula es el complemento: el fertilizante *no aumenta* el rendimiento → $mu <= 4.2$.

$H_0 : mu <= 4.2$\
$H_a : mu > 4.2$ (unilateral derecha)

*Conexión:* En estudios de mejora, $H_a$ es lo que se desea demostrar (es mejor, más efectivo, etc.). $H_0$ es la negación de esa mejora.

---

### Concepto 4: Errores Tipo I y Tipo II

*Problema:*\
En el contexto del problema anterior (fertilizante, $H_0 : mu <= 4.2$, $H_a : mu > 4.2$), describe con palabras en qué consiste un error Tipo I y un error Tipo II. ¿Cuál de los dos errores sería más grave para el agricultor si adopta el nuevo fertilizante basándose en el estudio?

*Solución:*

- *Error Tipo I:* Rechazar $H_0$ cuando es verdadera. En este caso: concluir que el fertilizante aumenta el rendimiento ($mu > 4.2$) cuando en realidad no lo hace ($mu <= 4.2$). El agricultor adoptaría un producto ineficaz, perdiendo dinero y tiempo.
- *Error Tipo II:* No rechazar $H_0$ cuando es falsa. Es decir, concluir que el fertilizante no aumenta el rendimiento cuando en realidad sí lo hace ($mu > 4.2$). El agricultor perdería la oportunidad de usar un producto beneficioso.
- ¿Cuál es más grave? Depende del contexto. Si el fertilizante es caro o tiene efectos secundarios, el error Tipo I sería más grave (invertir en algo que no sirve). Si el fertilizante es barato y seguro, el error Tipo II podría ser más grave (perder una mejora real). Generalmente, en pruebas de eficacia, se controla más el error Tipo I fijando un $alpha$ pequeño.

*Conexión:* $alpha = P("Error Tipo I")$ y $beta = P("Error Tipo II")$. La elección de $alpha$ refleja la tolerancia al error más costoso.

---

### Concepto 5: Procedimiento general de prueba de hipótesis (paso a paso, media con $sigma$ desconocida)

*Problema:*\
Una muestra de 25 latas de conserva tiene un peso medio de 198 g con una desviación estándar muestral de 5 g. El peso neto declarado es 200 g. Con $alpha = 0.05$, ¿hay evidencia de que el peso medio real es menor al declarado? Realiza la prueba completa (hipótesis, estadístico, región crítica, decisión).

*Solución:*

+ $H_0 : mu >= 200$, $H_a : mu < 200$ (unilateral izquierda).
+ $n = 25$, $macron(x) = 198$, $s = 5$, $mu_0 = 200$. Estadístico: $t_0 = (198 - 200)/(5 \/ sqrt(25)) = (-2)/1 = - 2$.
+ Región crítica: cola izquierda. $t_(c r i t) = q t(0.05, 24) approx - 1.711$. Se rechaza $H_0$ si $t_0 < - 1.711$.
+ Como $t_0 = - 2 < - 1.711$, *se rechaza $H_0$*.\
Conclusión: Con 5% de significancia, hay evidencia de que el peso medio real es menor a 200 g.

*Conexión:* Aplicación directa de los pasos clásicos (Nota 5). Se usa $t$ porque $sigma$ es desconocida.

---

### Concepto 6: Prueba de una media con $sigma$ desconocida (uso de p‑valor)
*Problema:*\
Con los mismos datos del problema anterior (peso de latas), calcula el p‑valor y toma la decisión con $alpha = 0.05$.

*Solución:*

- $t_0 = - 2$, $d f = 24$.
- Como $H_a : mu < 200$, el p‑valor es $P(T < - 2)$.
- En R: `pt(-2, 24)` $approx 0.0285$.
- Comparación: $0.0285 < 0.05$ → se rechaza $H_0$. Misma conclusión que antes.

*Conexión:* El p‑valor mide la fuerza de la evidencia contra $H_0$. Si es menor que $alpha$, la muestra es demasiado extrema para ser compatible con $H_0$.

---

### Concepto 7: Prueba de una media con $sigma$ conocida
*Problema:*\
El gerente de producción sabe, por experiencia, que la desviación estándar del llenado de botellas es $sigma = 15$ ml. Se toma una muestra de 36 botellas y se obtiene un volumen medio de 495 ml. La especificación es 500 ml. Con $alpha = 0.01$, ¿está la máquina descalibrada? (prueba bilateral)

*Solución:*

- $H_0 : mu = 500$, $H_a : mu != 500$.
- $sigma = 15$, $n = 36$, $macron(x) = 495$.
- $Z_0 = (495 - 500)/(15 \/ sqrt(36)) = (-5)/2.5 = - 2$.
- Región crítica: $alpha = 0.01$ bilateral → valores críticos $plus.minus z_0.005 = plus.minus 2.576$.
- Como $| Z_0 | = 2 < 2.576$, *no se rechaza $H_0$*.
- Conclusión: No hay suficiente evidencia para afirmar que la máquina está descalibrada al nivel del 1%.

*Conexión:* Al conocer $sigma$, se usa la distribución normal ($z$) en lugar de $t$. El procedimiento es idéntico en lo demás.

---

### Concepto 8: p‑valor (cálculo en prueba bilateral)

*Problema:*\
En el problema anterior (botellas, $Z_0 = - 2$), calcula el p‑valor y decide con $alpha = 0.01$.

*Solución:*

- Prueba bilateral: $p = 2 times P(Z > | -2 |) = 2 times P(Z > 2)$.
- `pnorm(2, lower.tail=FALSE)` $approx 0.02275$, entonces $p approx 2 times 0.02275 = 0.0455$.
- $p = 0.0455 > alpha = 0.01$ → no se rechaza $H_0$. Coincide con la decisión clásica.
- Nota: El p‑valor es mayor que 0.01, por eso no rechazamos, aunque sería significativo al 5%. Esto muestra la importancia de fijar $alpha$ antes del análisis.

*Conexión:* El p‑valor es la probabilidad de obtener un resultado tan extremo como el observado si $H_0$ fuera cierta. No se multiplica por 2 en pruebas unilaterales.

---

### Concepto 9: Prueba de una proporción

*Problema:*\
Un partido político afirma que al menos el 30% de los electores lo apoya. En una muestra aleatoria de 400 electores, 108 declararon apoyarlo. Con $alpha = 0.05$, ¿se puede refutar la afirmación del partido?

*Solución:*

- La afirmación “al menos 30%” es $pi >= 0.30$. Se quiere refutar → $H_0 : pi >= 0.30$, $H_a : pi < 0.30$ (unilateral izquierda).
- $p = 108 \/ 400 = 0.27$, $pi_0 = 0.30$, $n = 400$.
- $Z_0 = (0.27 - 0.30)/sqrt(0.30 times 0.70 \/ 400) = (-0.03)/0.0229 approx - 1.309$.
- Valor crítico: $z_0.05 = - 1.645$.
- $Z_0 = - 1.309$ no es menor que $-1.645$ → no se rechaza $H_0$.
- p‑valor: `pnorm(-1.309)` $approx 0.095 > 0.05$, misma decisión.
- Conclusión: No hay evidencia suficiente para refutar que el apoyo es al menos del 30%.

*Conexión:* Las pruebas de proporciones siempre usan $z$ y el error estándar bajo $H_0$ (con $pi_0$). La lógica es idéntica a la de medias con $sigma$ conocida.

---

### Concepto 10: Prueba de diferencia de proporciones
*Problema:*\
En una encuesta, a 200 hombres y 150 mujeres se les preguntó si practican deporte regularmente. Respondieron “sí” 120 hombres y 75 mujeres. ¿Existe diferencia significativa en la proporción de deportistas entre sexos? Usa $alpha = 0.05$.

*Solución:*

- $H_0 : pi_H = pi_M$, $H_a : pi_H != pi_M$.
- $p_H = 120 \/ 200 = 0.60$, $p_M = 75 \/ 150 = 0.50$.
- Proporción combinada: $overline(p) = (120 + 75)/(200 + 150) = 195 \/ 350 approx 0.5571$.
- $Z_0 = (0.60 - 0.50)/sqrt(0.5571 times 0.4429 times(1 \/ 200 + 1 \/ 150)) = 0.10/sqrt(0.2468 times(0.005 + 0.00667)) approx 0.10/sqrt(0.2468 times 0.01167) approx 0.10/0.0536 approx 1.866$.
- Valores críticos: $plus.minus 1.96$. $Z_0 = 1.866$ no cae en la región de rechazo.
- p‑valor: $2 times$ `pnorm(1.866, lower.tail=FALSE)` $approx 0.062 > 0.05$.
- No se rechaza $H_0$. No hay evidencia suficiente de diferencia en la proporción de deportistas entre sexos.

*Conexión:* Se usa la proporción combinada $overline(p)$ bajo $H_0$ para estimar el error estándar común. La prueba es bilateral por defecto si no se especifica dirección.

---

### Concepto 11: Valores de $\bar{x}$ (o $p$) que llevan al rechazo de $H_0$

*Problema:*\
En el problema de las latas (Concepto 5), con $H_0 : mu >= 200$, $H_a : mu < 200$, $n = 25$, $s = 5$, $alpha = 0.05$, ¿para qué valores de la media muestral $macron(x)$ se rechazará $H_0$?

*Solución:*

- Condición de rechazo: $t_0 < t_(c r i t)$ donde $t_(c r i t) = - 1.711$.
- $t_0 = (macron(x) - 200)/(5 \/ sqrt(25)) = (macron(x) - 200)/1 = macron(x) - 200$.
- Entonces $macron(x) - 200 < - 1.711$ → $macron(x) < 198.289$ g.
- Se rechazará $H_0$ para cualquier media muestral menor a 198.289 g. (Como en el problema original $macron(x) = 198$ cumplía, se rechazó.)

*Conexión:* Se traduce la región crítica de la escala del estadístico a la escala de la media muestral, útil para establecer reglas prácticas de control.

---

### Concepto 12: Cálculo de $alpha$ y $\beta$ a partir de una regla de rechazo
*Problema:*\
En el contexto de las latas, supón que el inspector decide rechazar $H_0$ (peso correcto) si el peso medio de la muestra es menor a 198.5 g. Además, por estudios anteriores se sospecha que el verdadero peso medio podría ser 199 g. Calcula el nivel de significación real ($alpha$) y la probabilidad de error tipo II ($beta$) para esta regla, suponiendo $s = 5$ y $n = 25$.

*Solución:*

- Regla: Rechazar $H_0$ si $macron(x) < 198.5$.
- $alpha = P(macron(x) < 198.5 divides mu = 200)$ (bajo $H_0$).\
Estandarizando: $t_0 = (macron(x) - 200)/1 < 198.5 - 200 = - 1.5$.\
$alpha = P(T_24 < - 1.5)$. `pt(-1.5, 24)` $approx 0.073$.
- $beta$: Se necesita un valor verdadero bajo $H_a$, digamos $mu = 199$.\
$beta = P("aceptar " H_0 divides mu = 199) = P(macron(x) >= 198.5 divides mu = 199)$.\
Bajo $mu = 199$, la media muestral sigue distribución $t$ no central, pero usamos la misma estandarización: $t = (198.5 - 199)/1 = - 0.5$.\
$beta = P(T_24 >= - 0.5) = 1 - P(T_24 < - 0.5) = 1 -$ `pt(-0.5, 24)` $approx 1 - 0.310 = 0.690$.
- Potencia $= 1 - beta approx 0.31$.

*Conexión:* $alpha$ y $beta$ se calculan bajo distribuciones diferentes: $alpha$ bajo $H_0$, $beta$ bajo un valor concreto de $H_a$. La regla de rechazo fija ambos errores; cambiar el punto de corte los modifica en sentidos opuestos.


---

### Concepto 13: Gráficos de región crítica

*Problema:*
Dibuja (describe) la región crítica para el problema de las latas (unilateral izquierda, $alpha = 0.05$, $d f = 24$). Indica el valor crítico y sombrea la zona de rechazo.

*Solución (descripción):*

- Se grafica la función de densidad $t$ con 24 grados de libertad.
- El eje horizontal va de -4 a 4.
- Se marca el valor crítico $t_(c r i t) = - 1.711$.
- Se sombrea toda el área bajo la curva a la *izquierda* de $-1.711$ (cola izquierda). Esa área es $alpha = 0.05$.
- La región *no sombreada* (desde $-1.711$ hacia la derecha) representa la zona de aceptación.
- Si el estadístico $t_0$ cae en la zona sombreada, se rechaza $H_0$.

En R (código conceptual):

```r
curve(dt(x, 24), from=-4, to=4, main="Región crítica unilateral izquierda")
abline(v = -1.711, col="red", lty=2)
polygon(c(-4, seq(-4, -1.711, length=100), -1.711), 
        c(0, dt(seq(-4, -1.711, length=100), 24), 0), col=rgb(1,0,0,0.3))
```

*Conexión:* La visualización refuerza que $alpha$ es el área de la cola definida por $H_a$, y el valor crítico se obtiene con `qt(α, df)` (cola izquierda) o `qt(1-α, df)` (cola derecha).
