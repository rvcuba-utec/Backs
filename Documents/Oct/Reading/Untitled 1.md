Programación

¡Hola! Aquí tienes la resolución detallada paso a paso para cada una de las preguntas de tu examen parcial de **Programación III**.

## Pregunta 1: POO (1 punto)

**Código analizado:** Analizando la traza de ejecución del programa en `main()`:

1. `Buffer b1(50);`

   - Llama al constructor parametrizado `Buffer(int v)`.

   - Este asigna memoria para el valor `50` e imprime `C`.

2. `procesar(std::move(b1));`

   - `std::move(b1)` convierte `b1` en un *r-value reference*, lo que fuerza a que el argumento de la función `procesar(Buffer b)` se construya utilizando el **constructor de movimiento (Move Constructor)**.

   - El constructor de movimiento toma los recursos de `b1`, pone `b1.data = nullptr`, `b1.size = 0` e imprime `M`.

   - Al terminar la función `procesar`, el parámetro local `b` (que ahora tiene el puntero al dato original `50`) sale de su ciclo de vida. Por lo tanto, se llama a su **destructor**. Como `b.data` es válido, entra al `if (data)`, libera la memoria e imprime `D`.

3. `if (b1.data == nullptr) { cout << "N"; } ...`

   - Debido a la transferencia por movimiento anterior, `b1.data` es ahora `nullptr`.

   - Por lo tanto, la condición se cumple e imprime `N`.

4. `return 0;` **(Fin del** `main`**)**

   - Al finalizar el programa, el objeto local `b1` sale de su ciclo de vida y se invoca su **destructor**.

   - Dado que `b1.data` es `nullptr`, el destructor entra en el bloque `else` e imprime `z`.

**Resultado impreso en consola:** `CMDNz`

**Respuesta Correcta:** **b) CMDNz**

## Pregunta 2: Polimorfismo (1 punto)

**Análisis de errores y comportamiento en C++:** Al revisar detalladamente las declaraciones de las clases, notamos un problema de sintaxis crítico en la definición del destructor de la clase base `A`:

C++

```plaintext
virtual void show() { cout << "A"; }
virtual A() { cout << n~A"$; } // <-- Error de sintaxis masivo
```

1. En C++, los destructores deben llevar una tilde de la eñe (`~`) antes del nombre de la clase (ej. `~A()`). Escribir `virtual A()` es la sintaxis de un constructor virtual, **lo cual es completamente ilegal en C++** (no existen constructores virtuales).

2. El cuerpo de la función contiene caracteres corruptos (`n~A"$`) que no compilarán en absoluto.

Asumiendo que el código pretendiera evaluar el comportamiento de los destructores virtuales corrigiendo la sintaxis, tampoco compilaría la definición de la clase `B` debido a la falta de los dos puntos `:` en la herencia : `class B public A`.

Por ende, el compilador fallará inmediatamente al procesar este archivo.

**Respuesta Correcta:** **e) Error de compilación debido al destructor.**

## Pregunta 3: Templates (1 punto)

**Análisis del código:**

- La función plantilla `apply_f` espera como primer parámetro una referencia a un arreglo de tamaño estático/fijo: `T (&arr) [N]`. De esta forma, el compilador deduce automáticamente el tipo `T` y el tamaño entero `N` en tiempo de compilación.

- Sin embargo, en el `main()`, la variable `arr` se declara y crea dinámicamente mediante el operador `new[]`:

  C++

  ```plaintext
  char* arr = new char [10] {...};
  
  ```

- En C++, `char*` es un simple puntero crudo a un bloque de memoria. Los punteros dinámicos no retienen información de su longitud en su firma de tipo.

- Al pasar `arr` (que es de tipo `char*`) a `apply_f`, el mecanismo de deducción de plantillas no puede determinar el valor de `N` , provocando que el código no compile.

**Respuesta Correcta:** *b) Error de compilación: El parámetro de la plantilla N no puede deducirse porque arr es un puntero (char) y no un arreglo de tamaño fijo (char [10]).**

## Pregunta 4: Contenedores (1 punto)

**Análisis de las opciones de** `std::forward_list`**:**

- **a) Incorrecta:** `std::forward_list` es una lista enlazada simple. Para optimizar el espacio de cada nodo, no guarda internamente un contador de tamaño. Por lo tanto, no ofrece el método `.size()`.

- **b) Incorrecta:** Sí soporta iteradores (hacia adelante, es decir, *forward iterators*).

- **c) Correcta:** Por definición de diseño en la STL, `std::forward_list` busca emular el rendimiento y almacenamiento mínimo de una lista enlazada simple de C nativo. No tiene puntero al nodo anterior (no hay iteración hacia atrás) y carece de `.size()` para eliminar el sobrecosto (*overhead*) de almacenamiento por cada instancia.

- **d) Incorrecta:** La inserción en posiciones intermedias se realiza mediante `insert_after()`, y al ser una estructura enlazada, los elementos no se almacenan de manera contigua en memoria ni se desplazan.

- **e) Incorrecta:** No soporta iteración bidireccional bajo ningún contexto.

**Respuesta Correcta:** **c) Por diseño, no proporciona un iterador de retroceso (decremento) y carece de la función miembro.size(), con el fin de ahorrar espacio en memoria y mantener un overhead mínimo.**

## Pregunta 5: Complejidad Algorítmica (4 puntos)

Se nos pide resolver la ecuación de recurrencia sin emplear el Método Maestro:

$$T(n) = 3T\\left(\\frac{n}{3}\\right) + c \\cdot n$$

Utilizaremos el **Método del Árbol de Recurrencia** o **Sustitución Directa**.

### Desarrollando por niveles (Árbol de recurrencia):

- **Nivel 0:** Hay 1 nodo de tamaño $n$. Trabajo realizado = $cn$.

- **Nivel 1:** Hay 3 nodos de tamaño $\frac{n}{3}$. Trabajo realizado = $3 \times c\left(\frac{n}{3}\right) = cn$.

- **Nivel 2:** Hay 9 nodos de tamaño $\frac{n}{9}$. Trabajo realizado = $9 \times c\left(\frac{n}{9}\right) = cn$.

Generalizando para cualquier **nivel $k$**:

- El número de subproblemas es $3^k$.

- El tamaño de cada subproblema es $\frac{n}{3^k}$.

- El trabajo realizado en el nivel $k$ es:

  $$3^k \\cdot c\\left(\\frac{n}{3^k}\\right) = cn$$

### Determinación de la altura:

El árbol termina de dividirse cuando el tamaño del problema llega al caso base, es decir, cuando $\frac{n}{3^k} = 1$.

$$\\implies n = 3^k \\implies k = \\log_3 n$$

### Trabajo total realizado:

Sumamos el trabajo de todos los niveles desde $k = 0$ hasta el nivel de las hojas $k = \log_3 n$:

$$T(n) = \\sum_{k=0}^{\\log_3 n} cn = cn \\cdot (\\text{número de niveles})$$

$$T(n) = cn \\cdot (\\log_3 n + 1) = cn\\log_3 n + cn$$

Al tomar el término de mayor crecimiento en notación asintótica Big-O:

$$T(n) = O(n \\log n)$$

## Pregunta 6: Algoritmo de Partición (6 puntos)

1. Definición formal del Invariante de Bucle (2 pts)

Al inicio de cada iteración del ciclo `for` en la línea 147 (para un índice dado $j$), el arreglo de entrada $A$ se encuentra dividido en cuatro zonas que cumplen las siguientes condiciones de manera invariable:

1. Para todo índice $k$ tal que $p \le k \le i$: $A[k] \le x$ (Elementos menores o iguales al pivote).

2. Para todo índice $k$ tal que $i + 1 \le k \le j - 1$: $A[k] > x$ (Elementos mayores al pivote).

3. Para el índice $k = r$: $A[r] = x$ (El pivote permanece en la última posición).

4. Las posiciones desde $j$ hasta $r-1$ corresponden a elementos que aún no han sido evaluados.

2. Demostración de Correctitud por Inducción (4 pts)

- 

  **Inicialización (Caso Base):** Antes de la primera iteración del bucle, $j = p$ e $i = p - 1$.

  - Los rangos de elementos comprobados $p \le k \le i$ y $i + 1 \le k \le j - 1$ quedan vacíos.

  - La condición se cumple trivialmente en el vacío, y $A[r] = x$ es verdadero por asignación inicial. El invariante se mantiene.

- **Mantenimiento (Paso Inductivo):** Asumimos que el invariante es verdadero para una iteración con un índice $j$. Analizamos qué ocurre al evaluar $A[j]$:

  - 

    **Caso 1 ($A[j] > x$):** La condición `if` no se cumple. El código no altera $i$ ni hace intercambios. Al incrementarse $j$ para la siguiente iteración, el elemento $A[j]$ (que ahora pertenece al grupo de los ya evaluados) queda correctamente ubicado en el rango superior ya que pertenece a los mayores que $x$. El invariante se mantiene.

  - 

    **Caso 2 ($A[j] \le x$):** La condición `if` se cumple. Se incrementa $i$ en 1 (`i = i + 1`) , y luego se ejecuta `swap(A[i], A[j])`. Esto coloca al elemento menor o igual a $x$ en la zona izquierda e intercambia un elemento que sabíamos que era mayor que $x$ (debido al rango previo de $i+1$) hacia la posición $j$. Al incrementar $j$, ambas zonas siguen preservando las propiedades del invariante de bucle.

- 

  **Finalización:** El ciclo termina de ejecutarse cuando $j = r$. Sustituyendo $j = r$ en nuestro invariante, el arreglo queda particionado en tres subconjuntos definidos por:

  - Los elementos en $A[p \dots i]$ son $\le x$.

  - Los elementos en $A[i+1 \dots r-1]$ son $> x$.

  - 

    $A[r] = x$.

  Inmediatamente después del ciclo, el algoritmo ejecuta `swap(A[i+1], A[r])`. Esto desplaza de forma definitiva el pivote $x$ a la mitad (posición $i+1$), garantizando que todo elemento a su izquierda sea menor o igual y todo elemento a su derecha sea mayor. El algoritmo es **correcto**.

## Pregunta 7: Intervalos de Cobertura (6 puntos)

Este problema clásico de cobertura de intervalos se resuelve de forma óptima mediante un **enfoque voraz (Greedy)**. Para maximizar la eficiencia de selección y cumplir con la restricción temporal de $O(N \log N)$, debemos ordenar los recursos iniciales.

1. Pseudocódigo Detallado (4 pts)

Dado que los sensores se pueden ubicar en *cualquier* punto de la línea para cubrir la longitud $M$ , la estrategia más óptima para minimizar la cantidad consiste en usar primero los sensores que tengan el mayor alcance posible ($w_i$).

Plaintext

```plaintext
ALGORITMO MínimosSensores(W, N, M)
    // Entrada: W es un arreglo con las longitudes de cobertura de los N sensores
    //          M es la longitud del segmento objetivo [0, M]
    // Salida: Entero que representa la mínima cantidad de sensores, o -1 si es imposible
    
    // Paso 1: Ordenar los sensores de mayor a menor cobertura
    Ordenar_Descendente(W)  
    
    Puntos_Cubiertos := 0
    Sensores_Usados := 0
    i := 1  // Índice para recorrer el arreglo de sensores (1-indexed)
    
    // Paso 2: Ir tomando los sensores más grandes greedy-mente
    MIENTRAS Puntos_Cubiertos < M HACER
        SI i > N ENTONCES
            // Se agotaron los sensores y no logramos cubrir la distancia M
            RETORNAR -1 
        FIN_SI
        
        // Colocamos el sensor contiguo al último punto cubierto para aprovechar todo su alcance
        Puntos_Cubiertos := Puntos_Cubiertos + W[i]
        Sensores_Usados := Sensores_Usados + 1
        i := i + 1
    FIN_MIENTRAS
    
    RETORNAR Sensores_Usados
FIN_ALGORITMO
```

2. Justificación de Complejidad $O(N \log N)$ (2 pts)

La complejidad total de la solución planteada se desglosa de la siguiente manera:

1. **Ordenamiento inicial:** Ordenar el arreglo `W` de tamaño $N$ en orden descendente toma **$O(N \log N)**$utilizando algoritmos estándar eficientes basados en comparaciones como *Merge Sort*, *Heap Sort* o *Quick Sort* moderno.

2. **Ciclo de selección Greedy:** El bucle `MIENTRAS` realiza recorridos y acumulaciones lineales de variables de manera contigua. En el peor escenario posible (donde necesitemos evaluar todos los sensores), el bucle se ejecutará como máximo $N$ veces. Cada iteración realiza operaciones matemáticas básicas de tiempo constante $O(1)$. Por lo tanto, el tiempo empleado en este bloque es **$O(N)$**.

Sumando ambos costos temporales:

$$T(N) = O(N \\log N) + O(N) = O(N \\log N)$$

Cumple perfectamente con la restricción asintótica exigida en el enunciado.