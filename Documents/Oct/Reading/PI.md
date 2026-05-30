# Planteamiento del Problema

La consulta externa de los hospitales públicos peruanos (MINSA y EsSalud) presenta **tasas de ausentismo del 20 % al 35 % en citas programadas**. Este ausentismo en la mayor parte de los casos, es causada por el olvido del paciente de la cita. La mayoría de establecimientos carece de un canal de comunicación bidireccional con el pacientes, causando cupos subutilizados que no pueden ser reasignados a tiempo, y pacientes que esperan meses mientras consultorios quedan vacíos.

El sistema de agendamiento de citas en el sistema de salud público peruano opera en su mayoría de manera presencial o telefónico. No obstante, la alta demanda provoca una congestión significativa, lo que frecuentemente obliga a los usuarios a realizar largas colas presenciales desde horas de la madrugada. Consecuencia de esta saturación, el tiempo de espera para la asignación de una cita en EsSalud, por ejemplo, era en promedio de 23.8 días en 2025, con lugares como la libertad llegando hasta 143 días. Una vez conseguida, el paciente carece de un mecanismo ágil para liberar su cupo, lo que agrava la ineficiencia del sistema.

### Citas

- <https://repositorio.utp.edu.pe/item/2f19fb17-20bf-4db8-bc50-78f0ddf92c6d> (La mayor cantidad de deserciones es debido a olvido)
- <https://andina.pe/ingles/noticia-citas-essalud-por-demoran-tanto-y-estan-haciendo-para-agilizar-atencion-1044970.aspx> (vocera indica que se tarda 23.8 díás)
- <https://rpp.pe/peru/actualidad/citas-medicas-en-essalud-cada-vez-demoran-mas-informe-tecnico-alerta-sobre-brechas-en-regiones-y-especialidades-noticia-1653580?ref=rpp> (cifra de La Libertad)

# Propuesta del Proyecto

Entendido. Si lo que te exigen es una **propuesta tecnológica realista**, mi primera versión se iba demasiado hacia el paper académico y no profundizaba en el "artefacto" que pretenden que diseñes. Aquí la reelaboro con foco en la solución técnica, sin piedad, usando tus fuentes como anclaje.

---

## 1. Planteamiento del Problema (Versión Simplificada, Basada en Datos)

La consulta externa en hospitales públicos (MINSA y EsSalud) registra un ausentismo del **20 % al 35 %** en citas programadas, cuyo principal causante es el simple olvido del paciente. Perú ya cuenta con casos documentados: por ejemplo, el Hospital Villa El Salvador (HVES) en Lima implementó en 2025 un sistema de mensajes de texto que envía un recordatorio 72 horas antes, con un enlace web para confirmar la asistencia. Este es un antecedente directo de que el camino de los recordatorios por SMS ya está en marcha en el país.

A esto se suma que EsSalud reporta un tiempo promedio de espera de **23.8 días** para una cita en 2025, con extremos regionales como La Libertad que llegan a **143 días**. Una vez asignada la cita, el paciente carece de un mecanismo ágil para cancelarla o reprogramarla, obligándolo a trámites presenciales de 4 a 6 horas por gestión.

**El problema no es solo el ausentismo; es la imposibilidad de recuperar cupos que sí se liberarían si existiera un canal bidireccional simple.** Aquí está el foco de tu propuesta tecnológica: un sistema de "doble clic" entre hospital y paciente, usando la tecnología con mayor penetración en Perú: el SMS.

---

## 2. Propuesta del proyecto CitAlértate

### 2.1 Descripción General

Se propone un sistema de notificaciones multicanal basado en SMS o WhatsApp, con componentes de confirmación y reprogramación en tiempo real, denominado **CitAlértate**. El sistema opera como una capa intermedia (*middleware*), lo que busca nuestro grupo es no reemplazar los sistemas HIS existentes, sino que extraer las listas de citas programadas, envía recordatorios, recibe respuestas de los pacientes y actualiza automáticamente la disponibilidad de cupos.

### 2.2 Principios de Diseño

- **Exportación de citas**: Solo requiere una exportación CSV de las citas, que el hospital ya puede generar desde su sistema de admisión.
- **Canal único escalable**: SMS como vía principal, con posibilidad de uso de WhatsApp

### 2.3 Objetivo: Lista de Espera Dinámica y Reasignación

- Al momento de la cancelación, el sistema busca automáticamente entre pacientes con registro previo de "disponibilidad para cita rápida" (marcado al inscribirse).
- Envía un SMS a los primeros 3 pacientes ofreciendo el cupo. El primero que responda "TOMAR" gana la cita.
- Si en 2 horas nadie responde, el cupo volvería a la agenda regular del servicio.

El objetivo principal de esta app, es bastante simple y consideramos que realista. En base a su feedback anterior decidimos centrarnos en la Lista de Espera Dinámica.

---

## 3. Viabilidad Técnica en Contexto Peruano

### 3.1 ¿Por qué SMS y no una app?

- En Perú, el 92% de la población adulta tiene acceso a teléfono celular (ENAHO 2023), pero solo el 65% posee smartphone con datos móviles permanentes.
- El SMS no requiere internet, no ocupa espacio de almacenamiento y funciona en cualquier equipo, incluso los más básicos.
- La experiencia del proyecto peruano "Citas Médicas en Línea" (2014) ya validó la integración con el DNI para consultas básicas; tu sistema hereda esa lógica de identificación numérica.
- El Hospital Villa El Salvador ya demostró que es posible implementar un sistema de SMS en un hospital público peruano sin modificar el HIS central.

### 3.2 Costos Operativos Mensuales (Estimación para 1 Hospital con 3000 Citas/mes)

| Concepto | Costo unitario | Mensual (S/) |
| --- | --- | --- |
| Envío de 3000 SMS recordatorios | S/ 0.08 | 240.00 |
| Envío de 500 SMS de reasignación | S/ 0.08 | 40.00 |
| Número corto + recepción de respuestas | Tarifa plana | 80.00 |
| Servidor cloud (Lambda, 1M ejecuciones) | Escala por uso | 45.00 |
| Mantenimiento (10 horas/mes de soporte técnico) | S/ 25/hora | 250.00 |
| **Total mensual** |  | **S/ 655.00** |

Compara esto con el costo de una hora-médico especialista ociosos por ausentismo: S/ 180-220/hora.

### 3.3 Despliegue Progresivo

| Fase | Meses | Actividad | Entregable |
| --- | --- | --- | --- |
| 1 | 1–2 | Desarrollo del módulo de envío/recepción SMS y base de datos | Prototipo funcional en laboratorio |
| 2 | 3–4 | Pruebas en 1 hospital (HVES) con datos reales y ajustes de UX | Piloto validado |
| 3 | 5–7 | Escalamiento a 3 hospitales MINSA/EsSalud en Lima | Operación controlada |
| 4 | 8–12 | Evaluación de impacto con grupo control, ajustes normativos | Informe de resultados y manual de implementación |

---

## 4. Métricas de Éxito (Indicadores Clave)

| Indicador | Línea base (sin sistema) | Meta con sistema (12 meses) |
| --- | --- | --- |
| Tasa de ausentismo | 25% | ≤15% |
| Tasa de confirmación de citas vía SMS | 0% | ≥40% |
| Tiempo promedio de espera para cita | 23.8 días | ≤18 días (por reasignación) |
| Cupos recuperados por cancelación voluntaria | 0 | ≥8% de citas programadas |
| Horas ahorradas por paciente en trámites | 4–6 horas | ≤1.5 horas (solo para reprogramación) |
| Costo por ausentismo evitado | — | ≤ S/ 15.00 por cita |

---

## 5. Respuesta a las Variables de tu Proyecto Original

| Tu variable | Cómo la aborda CitAlértate |
| --- | --- |
| **Algoritmo de reasignación en tiempo real** | Lista de espera dinámica con SMS competitivo; priorización automática por orden de registro |
| **Tiempo improductivo en gestiones** | El paciente ya no necesita ir al hospital para cancelar o reprogramar; lo hace por SMS en 30 segundos |
| **Congestión operativa** | Al reducir ventanillas de admisión saturadas por cancelaciones presenciales, se libera personal |
| **Interoperabilidad** | No requiere HL7/FHIR completo; la capa middleware solo intercambia CSV, lo cual es viable con los HIS actuales |
| **Brecha digital** | SMS es accesible para el 92% de la población; pacientes sin celular reciben llamada automática al teléfono fijo registrado |

---

## 6. Crítica Realista (Para que No Te Rechacen)

1. **¿Y si el HIS no exporta CSV?** Algunos hospitales aún usan agendas en papel. En esos casos, el piloto se limita a servicios que ya tienen agendamiento digital (Medicina Interna, Endocrinología). La expansión requiere digitalización previa de la agenda.
2. **¿Qué pasa si el paciente no responde ni confirma ni cancela?** La cita sigue vigente. El sistema no penaliza al paciente; solo optimiza los casos en que sí hay respuesta voluntaria. Con un 40% de tasa de respuesta, ya se logra impacto significativo.
3. **¿Costo de envío masivo?** A escala de 10,000 citas/mes, el gasto mensual en SMS sería de S/ 800, lo cual es menor que el costo de una hora de especialista subutilizado. El retorno de inversión es inmediato.
4. **¿Es ético contactar pacientes sin consentimiento previo?** Se incluye una cláusula de aceptación en el formato de inscripción al hospital: "Autorizo recibir recordatorios de citas vía SMS o llamada automatizada". Quien no autorice, no recibe el servicio pero tampoco es excluido de la atención normal.
5. **¿Resistencia del personal de salud?** Es la variable más peligrosa. Se mitiga involucrando al jefe de servicio en el diseño del tablero de indicadores y demostrando en el piloto que la reducción de ausentismo incrementa su productividad sin exigir más horas de trabajo.

---

¿Quieres que ahora lo estructure en el formato exacto que te pide tu sílabo (objetivos, metodología, fases, presupuesto) o prefieres que afine algún componente técnico específico (por ejemplo, el algoritmo de reasignación o la integración con el número corto)?