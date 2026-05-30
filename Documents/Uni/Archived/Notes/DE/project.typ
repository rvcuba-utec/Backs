#import "../utils/utils.typ": *
#import "@preview/fletcher:0.5.8" as fletcher: *

#show: setup.with(
  title: "Project",
  subject: "DS301 - Differential Ecuations I",
  author: "Renz",
)

= Contexto del Proyecto

== Modelo Epidemiológico SEIR
#_callout(
  "RESUMEN",
)[Se presenta una solución para el modelo epidemiológico SEIR, usando una técnica matemática llamada *aproximante asintótico*.]

== Modelos sin solución Exacta
- El *modelo SEIR* predice cómo se propaga esta enfermedad

- Es formulado como un *sistema de ecuaciones diferenciales no lineales*, para el cual *no* se había encontrado una *solución analitica exacta* (fórmula matemática cerrada)

  - La *solución analítica* exacta significa una fórmula que tiene de input el tiempo y da como resultado el número de personas infectadas. *Simple*
  - Los algoritmos lo que hacen es *necesitan calcular todos los días anteriores* para calcular el actual

- Por lo que siempre se resolvía mediante simulaciones numericas por computadora.

== Innovación: Aproximante Asintótico

- Se propone una *alternativa a los métodos numéricos* tradicionales

- Transforman el sistema de ecuaciones en una *única ecuacion diferencial de segundo orden* (basada en el logaritmo de la población suceptible)

- Se usa un *Aproximante Asintótico*, que es una estrucutra matematica que combina una serie de potencias con una funcion que captura el amortiguamiento exponencial

  - Es una serie infinita de potencias ($t, t^2, t^3, dots$), que funciona bien para describir el inicio de el brote.
  - Se usa el amortiguamiento exponencial para evitar que divergencia de la serie

#pagebreak()

= Matemática

== Parte 1
Se parte de 4 ecuaciones diferenciales interconectadas que describen la tasa de cambio respecto al tiempo

$
  (d S)/(d t) & = - beta (S I)/N \
  (d E)/(d t) & = beta (S I)/N - sigma E \
  (d I)/(d t) & = sigma E - gamma I \
  (d R)/(d t) & = gamma I
$

- Sumar S y E:
$ (d S)/(d t) +(d E) / (d t) = − sigma E $

- Se despeja E de la ecuación de Infectados $(d I)/(d t) = sigma E − gamma I$

$ (d^2 I)/(d t^2) + (gamma + sigma) (d I)/(d t) + sigma (d S)/(d t) + sigma gamma I = 0 $

- Expresar la población de Infectados en función de $ln(S)$: $ I = −1/beta (d ln S)/(d t) $

- Integrar para reducir el orden: La ecuación (5) se integra respecto al tiempo para obtener una ecuación de segundo orden:

$ (d^2 ln S) / (d t^2) + (gamma + sigma) (d ln S) / (d t) - sigma beta S + sigma gamma ln S = C $


- Determinar la constante de integración (C): La constante $C$ se evalúa en $t = 0$ utilizando las condiciones iniciales y las ecuaciones (1c), (1e) y (4):

$ C = sigma gamma ln(S_0) - sigma beta (E_0 + I_0 + S_0) $


- Formulación final en $f = ln S$: Realizando la sustitución de variable $f = ln S$ (y por tanto $S = e^f$), se llega a la ecuación diferencial no lineal de segundo orden definitiva:

$ (d^2 f) / (d t^2) + (gamma + sigma) (d f) / (d t) - sigma beta e^f + sigma gamma f = C $

== Parte 2: Solución del Sistema no lineal resultante
El sistema no se puede resolver debido al término $e^f$, por lo que se decide resolver usando Series de Taylor

=== Por qué?
Debido a que cumple *analiticidad* (significa que la curva es infinitamente suave y que la *suma de taylor es exactamente igual a la función*), esto se sabe, debido a que cada componente puede ser infinitamente derivado sin ningún problema, este es el *Teorema de Existencia y Unicidad* (que no solo te dice que bajop ciertas condiciones hay existencia y unicidad sino que también te dice que la solución hereda la calidad de la ecación)

$ f(t) = sum_(n=0)^infinity a_n t^n = a_0 + a_1 t + a_2 t^2 + dots $

Se calcula los coeficientes de una *manera recursiva*
- Primero se halla $a_0$ y $a_1$ por condiciones iniciales
- Luego remplazo la Serie de Taylor dentro de la ecuación diferencial de segundo grado.
- Claro que para el término por ejemplo $e^t$, se usará la serie de teylor de $e^x$.

Para la computación de valores avanzados de a, se usa la *fórmula de Faa Di Bruno* que es una *generalización de la regla de la cadena para cualquier orden*.

== Parte 3: Explosión
La Suma de Taylor, solo funciona hasta valores bajos de t, luego termina explotando y divergiendo, por lo que *y esta es la innovación del paper*:

- Deciden no usar la Serie de Taylor para la predicción
- Usa las constantes para construir una nueva función (Aproximante asintótico)
- Lo meto en la formula del Aproximante de Padé Modificado

=== Pasos

- Primero se realiza un cambio de variable
$ z = 1 - e^(-lambda t) $

- Se despeja t de ese cambio de variable
$ t = -1/lambda ln(1 - z) $

- Se traduce el logaritmo con series de taylor
$ t approx z/lambda + z^2/(2 lambda) + dots $

- Se remplaza en la original de taylor
$
  f(z) = a_0 + a_1 underbrace((sum b_k z^k), t) + a_2 underbrace((sum b_k z^k )^2, t^2) + a_3 underbrace((sum b_k z^k)^3, t^3) + dots
$

- Se reorganiza
$ f(z) = c_0 + c_1 z + c_2 z^2 + c_3 z^3 + dots + c_N z^N $

- Ahora esta es mejor que la anterior, ya que esta tiene un límite que es 1 y no se dispara

== Parte 4: Aprocimación de Padé
