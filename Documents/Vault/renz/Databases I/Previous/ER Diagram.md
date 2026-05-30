## Cheat-Sheet: ¿Cómo saber si mi Diagrama ER está mal?
El secreto es la **"Prueba de la Llave Única"**. Aunque no dibujes la tabla, el rombo (relación) actúa como una. Si el diseño te obliga a repetir la llave para meter un dato nuevo, el modelo **está roto**.

### 1. El síntoma del "Atributo Multivaluado"

- **El Error:** Poner un óvalo (atributo) en un rombo cuando ese dato puede tener varios valores para los mismos participantes.
    
- **Ejemplo:** Relación `Alumno` -- `Nota` -- `Examen`. Si pones un atributo "Pregunta", solo puedes guardar **una** pregunta por alumno/examen.
    
- **La Alarma:** Si el enunciado dice "varios/as [dato]" o usa plurales, ese dato no puede ser un atributo; debe ser una **Entidad**.
    

### 2. La regla de la Flecha (Cardinalidad)

- **Flecha (→):** Significa "Uno".
    
- **Línea (—):** Significa "Muchos".
    
- **El Error:** Poner una flecha hacia una entidad cuando el enunciado dice que esa entidad puede participar varias veces con la misma pareja.
    
    - _Caso Préstamo:_ Si hay una flecha hacia `Cliente` en la relación `Préstamo`, ese cliente **solo puede tener un préstamo** en toda la base de datos. Si el banco permite dos, quita la flecha.
        

### 3. El Check de la Relación Ternaria

En un rombo que conecta tres entidades (A,B,C):

- **Sin flechas:** La llave es (A+B+C). Puedes combinar todo con todo.
    
- **Con una flecha hacia C:** La llave es (A+B). Esto significa que para una combinación de A y B, **solo existe un** C.
    
    - _Tip de examen:_ Si el enunciado dice que un `Paciente` puede ver a varios `Médicos` para el mismo `Tratamiento`, **no** puede haber flecha hacia `Médico`.
        

---

## 💡 Tips Extra para reventar el examen:

- **¿Atributo o Entidad?**: Si el "dato" tiene sus propios detalles (ej. la _Pregunta_ tiene un _puntaje_ y un _tema_), **es una Entidad**. Si es un valor simple (ej. _precio_), es un **Atributo**.
    
- **Entidades Débiles:** No olvides el **doble recuadro**. Si una `Evaluación` no existe sin un `Curso`, es débil. Su llave real es `(ID_Curso + ID_Evaluación)`.
    
- **Participación Total (Línea Doble):** Úsala si el enunciado dice "Todo X **debe** tener un Y". Si es opcional (ej. "El cliente _puede_ tener un préstamo"), usa línea simple.
    
- **Atributos Derivados:** Si ves algo como "Edad" o "Total de la factura", dibújalos con **línea punteada**. Se calculan a partir de otros datos (Fecha de nacimiento o Precios), no se guardan "fijos".
    
- **El truco del "Identificador":** Siempre, siempre subraya el atributo principal (PK) de cada caja. Si una caja no tiene nada subrayado, o es una entidad débil o te olvidaste de la llave.