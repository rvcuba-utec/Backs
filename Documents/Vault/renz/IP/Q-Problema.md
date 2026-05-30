## FORMULACIÓN DEL PROBLEMA (Versión Académica)

El sistema de salud público peruano (MINSA y EsSalud) opera bajo una paradoja estructural: una demanda insatisfecha que genera listas de espera de 3 a 6 meses para consultas especializadas coexiste con una tasa de ausentismo (`no-show`) del 20% al 30% en citas programadas. Esta desincronización genera subutilización crítica de recursos humanos especializados y espacios clínicos, mientras que la ciudadanía invierte entre 4 y 6 horas diarias en gestiones presenciales de agendamiento, trámites administrativos y validación de certificados médicos. La ausencia de mecanismos de reasignación dinámica de citas, la digitalización fragmentada de procesos clínicos y la falta de interoperabilidad entre sistemas de gestión hospitalaria impiden capitalizar los “huecos” de agenda y externalizar trámites de baja complejidad. Como consecuencia, se produce pérdida de productividad laboral, congestión hospitalaria innecesaria y costos de oportunidad no cuantificados para el Estado, los empleadores y los usuarios. No existe evidencia empírica en el contexto peruano que cuantifique el impacto operativo y productivo de un ecosistema integrado de gestión inteligente de citas y automatización de trámites de salud, ni se ha validado su viabilidad bajo restricciones de infraestructura `legacy`, brecha digital y marco regulatorio vigente.

### Pregunta General de Investigación

> ¿En qué medida la implementación de un modelo digital de gestión dinámica de citas y automatización de trámites médicos reduce la tasa de ausentismo, el tiempo improductivo dedicado a gestiones de salud y la congestión en establecimientos públicos del Perú, sin requerir expansión de infraestructura física ni contratación adicional de especialistas?

### Preguntas Específicas (alineadas a disciplinas)

1. **Operativa/Industrial:** ¿Cómo un algoritmo de reasignación en tiempo real y priorización por urgencia/flexibilidad afecta la tasa de utilización de agendas médicas y el tiempo promedio de espera?
2. **Económica/Productividad:** ¿Cuál es el volumen de horas laborales recuperadas y el valor económico asociado al reducir trámites presenciales y ausentismos en la población económicamente activa?
3. **Tecnológica/UX:** ¿Qué nivel de adopción, usabilidad y fricción percibida presenta la plataforma en usuarios con distintos niveles de alfabetización digital y acceso a dispositivos?
4. **Legal/Políticas Públicas:** ¿Qué ajustes normativos y de interoperabilidad de datos son necesarios para validar digitalmente certificados médicos y garantizar el cumplimiento de la Ley N° 29733 y el D.L. 1414?

### Variables Propuestas

|Tipo|Variable|Indicador|Unidad de medida|
|---|---|---|---|
|**Independiente**|Grado de implementación del modelo digital (gestión de citas + automatización)|Nivel de funcionalidad activa (MVP → Piloto → Escala)|Escala ordinal (0-3)|
|**Dependientes**|1. Tasa de ausentismo (`no-show`)|Citas no atendidas / Citas programadas|%|
||2. Tiempo improductivo en gestiones de salud|Horas dedicadas a trámites/citas por usuario/mes|horas|
||3. Congestión operativa|Aforo en ventanillas/consultas vs. capacidad instalada|% de saturación|
|**Intervinientes/Moderadoras**|Brecha digital, marco regulatorio, resistencia al cambio del personal de salud, conectividad institucional|Índices compuestos cuali-cuantitativos|Escalas validadas|

### 📍 Delimitación

- **Geográfica:** Establecimientos de primer y segundo nivel de EsSalud/MINSA en Lima Metropolitana y Callao.
- **Temporal:** Período de 6 meses (validación en fase piloto + 2 meses de post-evaluación).
- **Poblacional:** Pacientes crónicos y adultos en edad laboral (18-65 años) con acceso básico a celular o quiosco digital.
- **Alcance técnico:** Capa middleware de interoperabilidad + prototipo funcional (no reemplazo de HIS existentes).