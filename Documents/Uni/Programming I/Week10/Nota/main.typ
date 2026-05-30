#import "@preview/minicise:0.1.0": sheet

#show: sheet.with(
  title: [Base de Datos I],
  course: [Base de Datos I],
  author: [ Maxwell Collazos, Renzo Vladimir Cuba Zari],
  date: [2025-12-05],
  semester: [Ciclo 20261-1],
)
#set text(lang: "es")

// Title page
#align(center)[
  #text(size: 20pt, weight: "bold")[Proyecto de Gestión Clínica]
  #v(0.5cm)
  #text(size: 16pt)[Documento de Análisis y Diseño de Base de Datos]
  #v(1cm)
  #text(size: 14pt)[Autor: Maxwell Collazos, Renzo Vladimir Cuba Zari]
  #v(0.5cm)
  #text(size: 14pt)[Fecha: #datetime.today().display("[day]/[month]/[year]")]
]
#pagebreak()

#outline(
  title: "Índice de Contenidos", 
  indent: 1.5em 
)
#pagebreak() 

= 1. Requisitos

== 1.1. Introducción

El presente documento describe el análisis, diseño y modelado de una base de datos para un sistema de gestión clínica destinado a un centro hospitalario de mediana complejidad. La finalidad es integrar la información de los distintos servicios (consultas ambulatorias, emergencias, hospitalización y cirugía) en un único repositorio normalizado que garantice la integridad, disponibilidad y consistencia de los datos clínicos y administrativos.

El proyecto surge de la necesidad de sustituir los métodos actuales de registro, predominantemente manuales o basados en hojas de cálculo, por una solución robusta que soporte las operaciones diarias del hospital. En la actualidad, los datos se encuentran dispersos en múltiples formatos y ubicaciones, lo que dificulta la trazabilidad del paciente, la coordinación entre servicios y la generación oportuna de información para la toma de decisiones.

El diseño propuesto se inspira en las experiencias reales de implementación de sistemas de información hospitalaria en contextos similares al peruano. En el Perú, la gran mayoría de los establecimientos de salud, tanto públicos como privados, todavía utilizan formatos de historia clínica en papel, y la migración hacia sistemas electrónicos es un desafío importante. Fue en base a esto que se buscó la elaboración de un modelo de datos que pueda servir para futuras implementaciones de sistemas de gestión clínica en el país.

== 1.2. Descripción general del problema / organización / empresa

La organización objetivo  es un *hospital general de alrededor de 150 camas*, 20 consultorios externos y 4 quirófanos, que presta servicios ambulatorios programados, atención de urgencias 24 horas, internación en diversas especialidades y procedimientos quirúrgicos tanto programados como de emergencia. Dispone de un staff médico compuesto por profesionales de distintas especialidades, personal de enfermería y administrativos.

Los procesos clave que se ejecutan diariamente en el hospital incluyen:

+ *Agendamiento de consultas externas*, que atiende alrededor de 300 pacientes por día.
+ *Admisión de pacientes por tres vías diferenciadas*: ambulatoria (con o sin cita previa), emergencia (ingreso por el servicio de urgencias) y hospitalización directa (ingreso programado para internación).
+ *Triage y estabilización en emergencias*, con clasificación de pacientes según nivel de urgencia (verde, amarillo, rojo).
+ *Asignación de camas y seguimiento de la estancia hospitalaria*, con control de ocupación por piso y sector.
+ *Programación y ejecución de cirugías*, tanto de emergencia como programadas, con asignación de sala, cirujano principal y equipo quirúrgico.

Como se mencionó previamente, la información se encuentra dispersa en múltiples archivos físicos y digitales no integrados. Esta separación impacta negativamente la eficiencia operativa y la capacidad de generar indicadores de gestión confiables.

== 1.3. Necesidad / usos de la base de datos

La base de datos propuesta cubrirá las siguientes necesidades fundamentales del hospital:

+ *Registro único y centralizado de pacientes* y su historial completo de citas, admisiones, diagnósticos, procedimientos y cirugías.
+ *Control en tiempo real de la disponibilidad y ocupación de camas*, permitiendo una asignación eficiente de los recursos de internación.
+ *Gestión de la asignación de personal clínico* a consultas, triaje, estabilización y equipos quirúrgicos, con registro de roles y responsabilidades.
+ *Seguimiento del ciclo completo de una admisión*, desde el ingreso hasta el alta hospitalaria, incluyendo todas las intervenciones clínicas intermedias.
+ *Generación de reportes operativos* tales como carga de trabajo de médicos, ocupación de salas por período, lista de pacientes por servicio y tiempos de espera promedio.
+ *Trazabilidad quirúrgica completa*, permitiendo conocer qué cirugías se han realizado, quiénes participaron en cada una y su origen (emergencia u hospitalización).

Los principales usos del sistema serán: consulta de datos de pacientes (historial clínico consolidado), ingreso de nuevas citas y admisiones, actualización de estados clínicos y administrativos, y consulta de agenda médica y disponibilidad de recursos.

== 1.4. ¿Cómo resuelve el problema hoy?

=== 1.4.1. ¿Cómo se almacenan / procesan los datos hoy?

Actualmente, el hospital utiliza un conjunto de sistemas mayoritariamente no integrados:

- *Libros de registro físicos* para el agendamiento de citas y el registro de admisiones. Estos sistemas manuales requieren numerosos formularios en papel, con almacenes de datos dispersos por toda la infraestructura de gestión hospitalaria.
- *Planillas Excel independientes* para la gestión de camas y quirófanos, mantenidas por diferentes áreas sin sincronización entre sí.
- *Notas manuscritas* para el triaje y la valoración de signos vitales, que luego deben ser transcritas a las historias clínicas.
- *Historias clínicas en carpetas físicas*, almacenadas en archivos centrales, cuyo préstamo y devolución genera demoras significativas en la atención.
- *Pizarras magnéticas* para el control de ocupación de camas en el área de internación.

-- revisa max --

El personal administrativo transcribe manualmente la información entre departamentos, lo que ocasiona demoras, pérdida de datos, duplicación de registros y una gran dificultad para consolidar estadísticas confiables. Diversos estudios han demostrado que los sistemas basados en papel están lejos de ser una buena solución, especialmente cuando la información oportuna sobre el historial médico de un paciente puede marcar la diferencia entre la vida y la muerte.

=== 1.4.2. Flujo de datos

El flujo de datos actual es altamente fragmentado y dependiente de intervenciones manuales:

*Flujo ambulatorio (consulta externa):*

+ Un paciente solicita una cita telefónicamente o por ventanilla y se anota en una agenda de papel.
+ Al llegar a consulta, el administrativo busca la carpeta física de la historia clínica y registra la admisión en otro cuaderno de registro.
+ Enfermería toma los signos vitales en un formulario que luego se adjunta a la historia.
+ El médico escribe el diagnóstico y la prescripción en la hoja de evolución correspondiente.
+ La historia clínica se devuelve al archivo central, donde puede solicitarse nuevamente para un siguiente control.

*Flujo de emergencias:*

+ El triaje se anota en una pizarra visible y luego en un formulario que queda en la historia.
+ El médico de turno registra la estabilización y el diagnóstico en la historia clínica física.
+ Si requiere hospitalización o cirugía, se inicia un proceso de coordinación telefónica con las áreas correspondientes.

*Flujo de hospitalización y cirugía:*

+ Internación maneja la asignación de camas con un tablero magnético y planillas Excel.
+ Las cirugías se programan mediante correo electrónico, se confirman telefónicamente y se registran en cuadernos de quirófano.
+ El equipo quirúrgico se coordina verbalmente o mediante listas impresas.

== 1.5. Descripción detallada del sistema

=== 1.5.1. Objetos de información actuales

A partir del análisis de la situación actual, se han identificado los siguientes objetos de información que constituirán las entidades del modelo de datos:

- *Pacientes*: Personas que reciben atención en el hospital. Se requiere registrar sus datos de identificación (DNI), nombre completo y fecha de nacimiento.
- *Personal clínico*: Médicos y enfermeros que prestan servicios. Se diferencian por especialidad y función, y requieren atributos específicos como número de colegiatura para médicos y turno/área asignada para enfermeros.
- *Citas médicas*: Eventos programados de atención ambulatoria. Incluyen fecha programada, estado y referencias al paciente y al médico.
- *Admisiones*: Episodios de ingreso al hospital, clasificados en tres tipos: Ambulatorio (consulta externa), Emergencia (ingreso por urgencias) y Hospitalización (internación).
- *Registros clínicos específicos por tipo de admisión*: Signos vitales preconsulta, diagnóstico ambulatorio, triaje de emergencia, estabilización en emergencia.
- *Recursos de infraestructura*: Habitaciones y camas (con su estado de ocupación), y salas de operaciones.
- *Ingresos de hospitalización*: Registro de la estancia de un paciente en una cama, con fecha de alta nullable.
- *Operaciones quirúrgicas*: Procedimientos realizados en quirófano, con fecha, sala asignada, cirujano principal, origen (emergencia u hospitalización) y equipo participante.
- *Equipo quirúrgico*: Personal clínico que participa en cada cirugía con un rol específico.

=== 1.5.2. Características y funcionalidades esperadas

El nuevo sistema de base de datos deberá soportar las siguientes características y funcionalidades:

+ *Integración completa de los procesos clínicos*: Un único repositorio que consolide toda la información generada en consulta externa, emergencias, hospitalización y cirugía.
+ *Escalabilidad*: Capacidad para manejar el crecimiento esperado de datos (50.000 pacientes, 100.000 citas/año, 150.000 admisiones/año a más) sin degradación del rendimiento.
+ *Seguridad y control de acceso*: Diferentes niveles de permisos según el tipo de usuario (administrativos, enfermeros, médicos, jefes de servicio), restringiendo las operaciones de inserción, modificación y eliminación según el rol.
+ *Integridad referencial estricta*: Garantía de que las reglas de negocio se cumplan a nivel de base de datos, evitando inconsistencias como admisiones sin paciente o cirugías sin origen válido.
+ *Eficiencia en consultas*: Soporte para consultas complejas que involucran múltiples tablas, como la carga de trabajo de médicos, la ocupación de camas o el historial quirúrgico de un paciente.
+ *Trazabilidad completa*: Registro de todas las asociaciones relevantes: cita a admisión, admisión a ingreso hospitalario, emergencia a cirugía, hospitalización a cirugía, y la composición del equipo quirúrgico en cada operación.

=== 1.5.3. Tipos de usuarios existentes / necesarios

Se han identificado los siguientes tipos de usuarios del sistema, cada uno con capacidades diferenciadas sobre la base de datos:

+ *Administrativos*: Gestionan el registro y actualización de pacientes, el agendamiento de citas y el registro de admisiones. Pueden visualizar datos de pacientes y citas, pero no modificar información clínica.
+ *Enfermeros*: Registran signos vitales en el módulo ambulatorio y realizan evaluaciones de triaje en emergencias. Pueden actualizar los registros clínicos de su competencia, pero no modificar diagnósticos médicos.
+ *Médicos*: Realizan consultas ambulatorias (registro de diagnóstico), atienden emergencias (registro de estabilización), actúan como cirujanos principales o miembros del equipo quirúrgico. Pueden modificar los registros clínicos que generan, con restricciones según el ámbito.
+ *Jefes de servicio / administradores del sistema*: Tienen acceso total a la visualización de datos para la generación de reportes, supervisión de ocupación y rendimiento. Pueden consultar estadísticas agregadas y tienen privilegios limitados de modificación sobre datos maestros.

=== 1.5.4. Tipos de consulta, actualizaciones

Las consultas más frecuentes que deberá soportar el sistema son:

- Datos personales e historial de admisiones de un paciente (consulta de trazabilidad completa).
- Citas del día por médico (agenda médica diaria).
- Camas libres/ocupadas por piso/sector (gestión de internación en tiempo real).
- Lista de pacientes en espera en emergencias, clasificados por nivel de triaje.
- Historial quirúrgico de un paciente.
- Lista de cirugías programadas para una fecha y sala.
- Miembros del equipo de una cirugía específica (cirujano principal, anestesiólogo, instrumentista, etc.).
- Indicadores de gestión: carga de trabajo por médico, ocupación promedio de camas, tiempo de estancia promedio.

Las operaciones de actualización típicas incluyen:

- Inserción de nuevos pacientes, citas y admisiones.
- Cambio de estado de cita (Programada a Cancelada / Asistió).
- Registro de signos vitales (ambulatorio).
- Registro de diagnóstico (consulta ambulatoria).
- Registro de evaluación de triaje (emergencia).
- Registro de estabilización (emergencia).
- Asignación de cama al ingreso hospitalario.
- Registro de alta médica (fecha de alta).
- Creación de operación quirúrgica y asignación del equipo quirúrgico.

=== 1.5.5. Tamaño estimado de la base de datos

Para un hospital de 150 camas, 20 consultorios y 4 quirófanos, con un promedio de 100 admisiones diarias, se estima el siguiente volumen de datos:

- *Tablas de entidades principales* (crecimiento lento o nulo):
  - Pacientes: 50.000 registros (≈ 5 MB)
  - Personal clínico: 500 registros (≈ 0,05 MB)
  - Habitaciones: 50 registros (≈ 0,005 MB)
  - Salas de operación: 4 registros (≈ 0,0004 MB)
- *Tablas de operaciones diarias* (crecimiento continuo):
  - Citas médicas: 100.000 registros/año (≈ 10 MB/año)
  - Admisiones: 150.000 registros/año (≈ 15 MB/año)
  - Ingresos hospitalarios: 10.000 registros/año (≈ 1 MB/año)
  - Operaciones quirúrgicas: 3.000 registros/año (≈ 0,3 MB/año)
  - Detalle de equipo quirúrgico: 12.000 registros/año (≈ 1,2 MB/año)
- *Tablas de detalle clínico por tipo de admisión* (proporcionales al volumen de admisiones):
  - Signos vitales ambulatorios: 40.000 registros/año (≈ 4 MB/año)
  - Atenciones ambulatorias: 40.000 registros/año (≈ 4 MB/año)
  - Triaje de emergencia: 10.000 registros/año (≈ 1 MB/año)
  - Atenciones de emergencia: 10.000 registros/año (≈ 1 MB/año)

El *volumen total estimado* en los primeros cinco años de operación sería inferior a 150 MB, lo que no requiere particionamiento ni estrategias avanzadas de fragmentación, aunque sí se beneficiará de una indexación adecuada para mantener el rendimiento de las consultas.

== 1.6. Objetivos del proyecto

Los principales objetivos del presente proyecto son:

+ *Diseñar un modelo entidad-relación completo y formal* que refleje fielmente los procesos clínicos y administrativos descritos, incluyendo las tres vías de admisión (ambulatoria, emergencia, hospitalización), la gestión de camas y el módulo quirúrgico.
+ *Documentación completa del modelo* mediante un diccionario de datos completo, incluyendo dominios, tipos de datos, restricciones de integridad (PK, FK) y comentarios descriptivos de cada tabla y columna.
+ *Sentar las bases para la implementación física* en un sistema gestor de bases de datos relacional, identificando claramente las tablas, relaciones y restricciones que deberán ser materializadas en SQL.
+ *Asegurar la fidelidad a las reglas de negocio* mediante restricciones de integridad implementables a nivel de base de datos, como la verificación de que una cirugía tenga al menos un origen válido (emergencia u hospitalización) y que las tablas de detalle clínico correspondan exclusivamente al tipo de admisión declarado.

== 1.7. Referencias del proyecto

- Banco Mundial. (2023). Sistemas de gestión de información en salud en el Perú. Banco Mundial.https://documents1.worldbank.org/curated/en/099062123174135607/pdf/P1778220d5911f0bd081d205543f78f357d.pdf
- Anusha, W. (2013). Sistema de gestión hospitalaria. UCSC Digital Library Collection. https://dl.ucsc.cmb.ac.lk/jspui/handle/123456789/1208

- Elmasri, R., & Navathe, S. B. (2016). _Fundamentals of Database Systems_ (7th ed.). Pearson. (Referencia estándar para reglas de transformación de modelos entidad-relación a esquemas relacionales).

- Huapaya-Huertas, O., Palomino-Rojas, J., Calle-Texeira, C., Alvarez-Huiman, G., Montesinos-Segura, R., & Taype-Rondan, A. (2021). Experience of the San Pablo Hospital Complex (Peru) in the implementation of an electronic medical records system. _Anales de la Facultad de Medicina_, 82(4), 349-354. http://www.scielo.org.pe/pdf/afm/v82n4/1025-5583-afm-82-04-00349.pdf

- Superintendencia Nacional de Salud (s.f). SUSALUD Datos Abiertos. http://datos.susalud.gob.pe/

== 1.8. Eventualidades

=== 1.8.1. Problemas que pudieran encontrarse en el proyecto

Durante el desarrollo del proyecto se pueden presentar las siguientes eventualidades:

+ *Cambios en los procesos clínicos durante el diseño*: La organización podría modificar sus flujos de atención (nuevos tipos de admisión, cambios en los roles del personal quirúrgico) mientras se desarrolla el modelo, lo que requeriría adaptaciones en el esquema.
+ *Datos históricos inconsistentes*: La información proveniente de los sistemas actuales (libros de papel, planillas Excel, archivos físicos) puede contener registros incompletos, duplicados o contradictorios, lo que dificultará la carga inicial de datos.
+ *Necesidades no capturadas inicialmente*: Es posible que surjan requerimientos adicionales durante el diseño detallado, como la integración con el módulo de farmacia o de laboratorio clínico, que obligarían a ampliar el alcance del modelo.
+ *Resistencia al cambio*: El personal administrativo y clínico puede mostrar resistencia a la adopción del nuevo sistema, lo que afectaría la calidad de los datos ingresados, aunque este aspecto está fuera del alcance técnico del diseño de base de datos.

=== 1.8.2. Límites y alcances del proyecto

El alcance del proyecto incluye:

- Gestión completa de pacientes, citas y admisiones (ambulatoria, emergencia, hospitalización).
- Registro detallado de la atención en cada tipo de admisión: signos vitales y diagnóstico (ambulatorio); triaje y estabilización (emergencia); ingreso hospitalario con asignación de cama (hospitalización).
- Administración de la infraestructura clínica: habitaciones, camas (con estado de ocupación) y salas de operaciones.
- Gestión quirúrgica completa: registro de cirugías, asignación de sala, cirujano principal, origen (emergencia u hospitalización) y composición del equipo quirúrgico con roles específicos.

Quedan *fuera del alcance* de este diseño:

- *Facturación y cobros*: No se incluyen tablas para la gestión financiera, seguros de salud o cuentas por cobrar.
- *Farmacia y laboratorio*: No se modelan inventarios de medicamentos, prescripciones detalladas, estudios de laboratorio ni sus resultados.
- *Interfaz de usuario*: Este proyecto se limita al diseño lógico de la base de datos (modelo conceptual y relacional) y su documentación; no incluye el desarrollo de la capa de presentación ni de la lógica de aplicación.
- *Seguridad a nivel de aplicación*: Si bien se discuten los tipos de usuarios y sus capacidades, la implementación de los mecanismos de autenticación y autorización corresponde a la capa de aplicación (backend), no al diseño de la base de datos.

#line(length: 100%, stroke: 0.6pt)

= 2. Modelo Entidad-Relación

== 2.1. Reglas semánticas

+ *PACIENTE*: Cada paciente se identifica de manera única por un código de paciente. Todo paciente tiene un DNI (único también), un nombre completo y una fecha de nacimiento. Ninguno de estos atributos puede faltar.


+ *PERSONAL\_CLINICO*: Cada trabajador clínico se identifica de manera única por un código de personal. Todo personal tiene un nombre completo y un tipo que indica si es Médico o Enfermero. El tipo siempre está presente y solo puede ser una de esas dos opciones.
+ *MEDICO*: Es un tipo de personal clínico. Todo médico tiene una especialidad y un número de colegiatura que lo identifica de manera única dentro de los médicos.
+ *ENFERMERO*: Es un tipo de personal clínico. Todo enfermero tiene un turno (mañana, tarde o noche) y un área asignada (ejemplo: emergencias, UCI, hospitalización).



+ *CITA\_MEDICA*: Cada cita se identifica de manera única por un número de cita. Toda cita tiene una fecha y hora programada, y un estado que puede ser "Programada", "Cancelada" o "Asistió". Una cita siempre pertenece a un paciente y siempre es atendida por un médico.
+ *Relación AGENDA (Paciente - Cita)*: Un paciente puede tener ninguna, una o muchas citas. Una cita pertenece a un solo paciente.
+ *Relación ATIENDE\_CITA (Médico - Cita)*: Un médico puede atender ninguna, una o muchas citas. Una cita es atendida por un solo médico.



+ *ADMISION*: Cada admisión se identifica de manera única por un número de admisión. Toda admisión tiene un tipo de ingreso que puede ser "Ambulatorio", "Emergencia" o "Hospitalización", y una fecha de ingreso. Una admisión siempre pertenece a un paciente. Opcionalmente, una admisión puede originarse a partir de una cita (solo las ambulatorias).
+ *Relación ES\_INGRESADO (Paciente - Admisión)*: Un paciente puede tener ninguna, una o muchas admisiones a lo largo del tiempo. Una admisión pertenece a un solo paciente.
+ *Relación ORIGINA (Cita - Admisión)*: Una cita puede originar ninguna o una admisión (solo si el paciente asiste). Una admisión puede originarse a partir de ninguna o una cita. Cuando una admisión proviene de una cita, esa cita debe existir.



+ *Ruta ambulatoria*: Si una admisión es de tipo "Ambulatorio", entonces obligatoriamente existe un registro de signos vitales (con presión arterial y peso) tomado por un enfermero, y existe un diagnóstico registrado por un médico. Si la admisión no es ambulatoria, no puede tener ninguna de estas dos cosas.
+ *Ruta emergencia*: Si una admisión es de tipo "Emergencia", entonces obligatoriamente existe una evaluación de triaje (con nivel de urgencia: Verde, Amarillo o Rojo; y síntoma principal) realizada por un enfermero, y existe una atención de estabilización (con resultado) realizada por un médico de turno. Si la admisión no es de emergencia, no puede tener ninguna de estas dos cosas.
+ *Ruta hospitalización*: Si una admisión es de tipo "Hospitalización", entonces obligatoriamente existe un ingreso hospitalario que asigna una cama específica y puede tener una fecha de alta (que estará vacía mientras el paciente siga internado). Si la admisión no es de hospitalización, no puede tener este ingreso.



+ *SIGNOS\_VITALES*: Es el registro de la toma de signos antes de una consulta ambulatoria. Se identifica por la admisión a la que pertenece (cada admisión ambulatoria tiene exactamente un registro de signos). Contiene presión arterial y peso. Siempre es tomado por un enfermero.
+ *DIAGNOSTICO\_AMBULATORIO*: Es el diagnóstico emitido en una consulta ambulatoria. Se identifica por la admisión a la que pertenece (cada admisión ambulatoria tiene exactamente un diagnóstico). Contiene el diagnóstico propiamente dicho. Siempre es emitido por un médico.
+ *Relación REALIZA\_TOMA (Enfermero - Signos Vitales)*: Un enfermero puede tomar signos vitales en ninguna, una o muchas consultas ambulatorias. Un registro de signos vitales es tomado por un solo enfermero.
+ *Relación EMITE\_DIAGNOSTICO (Médico - Diagnóstico Ambulatorio)*: Un médico puede emitir diagnósticos en ninguna, una o muchas consultas ambulatorias. Un diagnóstico ambulatorio es emitido por un solo médico.


+ *TRIAJE*: Es la evaluación inicial en el servicio de emergencias. Se identifica por la admisión de emergencia a la que pertenece (cada emergencia tiene exactamente un triaje). Contiene el nivel de urgencia (Verde, Amarillo o Rojo) y el síntoma principal. Siempre es realizado por un enfermero.
+ *ESTABILIZACION*: Es la atención médica recibida en emergencias. Se identifica por la admisión de emergencia a la que pertenece (cada emergencia tiene exactamente una estabilización). Contiene el resultado o estado de estabilización. Siempre es atendida por un médico de turno.
+ *Relación REALIZA\_TRIAJE (Enfermero - Triaje)*: Un enfermero puede realizar triajes en ninguna, una o muchas emergencias. Un triaje es realizado por un solo enfermero.
+ *Relación ATIENDE\_ESTABILIZACION (Médico - Estabilización)*: Un médico de turno puede atender estabilizaciones en ninguna, una o muchas emergencias. Una estabilización es atendida por un solo médico.


+ *HABITACION*: Cada habitación se identifica de manera única por un código de habitación. Toda habitación tiene un piso y un sector (ejemplo: "Norte", "Sur", "Central").
+ *CAMA*: Cada cama se identifica por la habitación en la que se encuentra y un número de cama dentro de esa habitación (no hay dos camas con el mismo número en la misma habitación). Toda cama tiene un estado que puede ser "Libre" u "Ocupada".
+ *Relación CONTIENE (Habitación - Cama)*: Una habitación contiene una o muchas camas. Una cama pertenece a una sola habitación.


+ *INGRESO\_HOSPITALIZACION*: Es la estancia de un paciente en una cama. Se identifica por la admisión de hospitalización a la que pertenece (cada hospitalización tiene exactamente un ingreso). Tiene una fecha de alta que puede estar vacía (significa que el paciente sigue internado). Siempre asigna una cama específica (habitación y número de cama).
+ *Relación OCUPA (Cama - Ingreso Hospitalización)*: Una cama puede ser ocupada por ningún, uno o muchos ingresos a lo largo del tiempo (en momentos diferentes). Un ingreso hospitalario ocupa una sola cama.



+ *SALA\_OPERACION*: Cada sala de operaciones se identifica de manera única por un código de sala. Puede tener una descripción de equipamiento especial (opcional).
+ *CIRUGIA*: Cada cirugía se identifica de manera única por un número de cirugía. Toda cirugía tiene una fecha y hora de realización. Se realiza en una sala de operaciones y tiene un cirujano principal (que es un médico). Toda cirugía debe tener un origen: o proviene de una emergencia (cirugía de urgencia) o proviene de un ingreso hospitalario (cirugía programada). No puede tener ambos orígenes a la vez, pero debe tener al menos uno.
+ *Relación SE\_REALIZA\_EN (Sala - Cirugía)*: Una sala de operaciones puede albergar ninguna, una o muchas cirugías (en diferentes fechas). Una cirugía se realiza en una sola sala.
+ *Relación ES\_CIRUJANO\_PRINCIPAL (Médico - Cirugía)*: Un médico puede ser cirujano principal en ninguna, una o muchas cirugías. Una cirugía tiene un solo cirujano principal.
+ *Relación DERIVA\_A\_CIRUGIA (Emergencia - Cirugía)*: Una atención de emergencia puede derivar en ninguna o una cirugía. Una cirugía de origen en emergencia proviene de una sola atención de emergencia.
+ *Relación PROGRAMA\_CIRUGIA (Ingreso Hospitalario - Cirugía)*: Un ingreso hospitalario puede programar ninguna o una cirugía. Una cirugía programada proviene de un solo ingreso hospitalario.

+ *EQUIPO\_QUIRURGICO*: Representa la participación de un miembro del personal clínico en una cirugía. Se identifica por la combinación de una cirugía y un personal (la misma persona no puede participar dos veces en la misma cirugía). Tiene un rol que puede ser "Anestesiólogo", "Instrumentista", "Primer Ayudante" o "Circulante".
+ *Relación ASIGNA\_EQUIPO (Cirugía - Equipo Quirúrgico)*: Una cirugía tiene uno o muchos miembros en su equipo (excluyendo al cirujano principal, que ya está registrado aparte). Cada registro de equipo pertenece a una sola cirugía.
+ *Relación INTEGRA\_EQUIPO (Personal - Equipo Quirúrgico)*: Un miembro del personal clínico (médico o enfermero) puede participar en ninguna, una o muchas cirugías como parte del equipo. Cada registro de equipo corresponde a un solo miembro del personal.


== 2.2. Modelo Entidad-Relación

El modelo entidad-relación se presenta en notación extendida, describiendo las entidades, sus atributos, las relaciones y las cardinalidades. Debido a la extensión del diagrama gráfico, a continuación se proporciona la especificación textual completa de todas las entidades y relaciones.

=== Entidades y atributos

*PERSONAL_CLINICO* (id_personal, nombre, tipo_personal)

- _Descripción_: Personal que labora en el hospital, con atributos comunes. El atributo `tipo_personal` es un discriminador que indica si se trata de un médico o un enfermero.

*MEDICOS* (id_personal FK, especialidad, numero_colegiatura)

- _Descripción_: Médicos con especialidad registrada y número de colegiatura único.

*ENFERMEROS* (id_personal FK, turno, area_asignada)

- _Descripción_: Enfermeros con turno de trabajo y área de asignación.

*PACIENTES* (id_paciente, dni, nombre, fecha_nacimiento)

- _Descripción_: Pacientes atendidos en el hospital. El DNI es único (clave alternativa).

*CITAS_MEDICAS* (id_cita, fecha_programada, estado_cita, id_paciente FK, id_medico FK)

- _Descripción_: Citas para consulta externa programadas con antelación. El estado puede ser `Programada`, `Cancelada` o `Asistió`.

*ADMISIONES* (id_admision, tipo_ingreso, fecha_ingreso, id_paciente FK, id_cita_origen FK)

- _Descripción_: Episodios de ingreso al hospital. El tipo_ingreso puede ser `Ambulatorio`, `Emergencia` o `Hospitalización`. La FK a `CITAS_MEDICAS` es opcional (puede ser NULL).

*PRE_CONSULTA_VITALES* (id_admision FK, presion_arterial, peso, id_enfermero FK)

- _Descripción_: Signos vitales tomados antes de la consulta ambulatoria. Solo existe para admisiones de tipo Ambulatorio.

*ATENCION_AMBULATORIA* (id_admision FK, diagnostico, id_medico FK)

- _Descripción_: Diagnóstico emitido por el médico en la consulta ambulatoria. Solo existe para admisiones de tipo Ambulatorio.

*EVALUACION_TRIAJE* (id_admision FK, nivel_urgencia, sintoma_principal, id_enfermero FK)

- _Descripción_: Evaluación inicial de triaje en el servicio de emergencias. Solo existe para admisiones de tipo Emergencia.

*ATENCION_EMERGENCIAS* (id_admision FK, estado_estabilizacion, id_medico_turno FK)

- _Descripción_: Atención médica de estabilización en emergencias. Solo existe para admisiones de tipo Emergencia.

*HABITACIONES* (id_habitacion, piso, sector)

- _Descripción_: Habitaciones del hospital, ubicadas en un piso y sector determinados.

*CAMAS* (id_habitacion FK, numero_cama, estado)

- _Descripción_: Entidad débil dependiente de `HABITACIONES`. El estado puede ser `Libre` u `Ocupada`.

*INGRESOS_HOSPITALIZACION* (id_admision FK, fecha_alta, id_habitacion FK, numero_cama FK)

- _Descripción_: Estancia hospitalaria asociada a una admisión de tipo Hospitalización. La fecha_alta puede ser NULL si el paciente aún está internado.

*SALAS_OPERACION* (id_sala, equipamiento_especial)

- _Descripción_: Salas donde se realizan cirugías.

*OPERACIONES_CIRUGIAS* (id_operacion, fecha_operacion, id_sala FK, id_cirujano_principal FK, id_emergencia_origen FK, id_hospitalizacion_origen FK)

- _Descripción_: Procedimientos quirúrgicos realizados en quirófano. Las FK de origen son opcionales, pero al menos una debe ser no nula.

*EQUIPO_QUIRURGICO* (id_operacion FK, id_personal FK, rol_en_cirugia)

- _Descripción_: Participación del personal clínico en una cirugía, con un rol específico.

=== Relaciones

#table(
  columns: (1.2fr, 1.4fr, 1fr),
  align: (left, left, left),
  table.header([*Relación*], [*Entidades involucradas / Cardinal*], [*Descripción*]),
  [*AGENDA*], [PACIENTES (1) \ CITAS_MEDICAS (N)], [Un paciente puede tener muchas citas.],
  [*ATIENDE_CITA*], [MEDICOS (1) \ CITAS_MEDICAS (N)], [Un médico atiende muchas citas.],
  [*ES_INGRESADO*], [PACIENTES (1) \ ADMISIONES (N)], [Un paciente puede tener múltiples admisiones.], [*ORIGINA*], [CITAS_MEDICAS (1) \ ADMISIONES (1)], [Una cita puede originar una admisión ambulatoria.], [*SE_TOMAN_SIGNOS*], [ADMISIONES (1) \ PRE_CONSULTA_VITALES (1)], [Toda admisión ambulatoria tiene signos vitales.],
  [*RESULTA_EN_CONSULTA*], [ADMISIONES (1) \ ATENCION_AMBULATORIA (1)], [Toda admisión ambulatoria resulta en un diagnóstico.],
  [*REALIZA_TOMA*], [ENFERMEROS (1) \ PRE_CONSULTA_VITALES (N)], [Un enfermero puede tomar signos a múltiples pacientes.],
  [*CONSULTA*], [MEDICOS (1) \ ATENCION_AMBULATORIA (N)], [Un médico puede diagnosticar múltiples atenciones.],
  [*SE_CLASIFICA*], [ADMISIONES (1) \ EVALUACION_TRIAJE (1)], [Toda emergencia tiene triaje.], [*RECIBE_ESTABILIZACION*], [ADMISIONES (1) \ ATENCION_EMERGENCIAS (1)], [Toda emergencia recibe estabilización.],
  [*CLASIFICA*], [ENFERMEROS (1) \ EVALUACION_TRIAJE (N)], [Un enfermero puede clasificar múltiples emergencias.],
  [*ATIENDE_EMERGENCIA*], [MEDICOS (1) \ ATENCION_EMERGENCIAS (N)], [Un médico puede estabilizar múltiples emergencias.],
  [*CONTIENE*], [HABITACIONES (1) \ CAMAS (N)], [Una habitación contiene muchas camas.],
  [*SE_HOSPITALIZA*], [ADMISIONES (1) \ INGRESOS_HOSPITALIZACION (1)], [Toda hospitalización tiene un ingreso asociado.],
  [*OCUPADA_POR*], [CAMAS (1) \ INGRESOS_HOSPITALIZACION (N)], [Una cama puede ser ocupada por múltiples ingresos (en diferentes momentos).],
  [*SEDE_DE*], [SALAS_OPERACION (1) \ OPERACIONES_CIRUGIAS (N)], [Una sala alberga muchas cirugías.], [*CIRUJANO_PRINCIPAL*], [MEDICOS (1) \ OPERACIONES_CIRUGIAS (N)], [Un médico puede ser cirujano principal en muchas cirugías.],
  [*DERIVA_A_CIRUGIA*], [ATENCION_EMERGENCIAS (1) \ OPERACIONES_CIRUGIAS (1)], [Una emergencia puede derivar en una cirugía.],
  [*PROGRAMA_CIRUGIA*], [INGRESOS_HOSPITALIZACION (1) \ OPERACIONES_CIRUGIAS (1)], [Un ingreso hospitalario puede programar una cirugía.],
  [*ASIGNA*], [OPERACIONES_CIRUGIAS (1) \ EQUIPO_QUIRURGICO (N)], [Una cirugía tiene varios registros de equipo quirúrgico.],
  [*INTEGRA*], [PERSONAL_CLINICO (1) \ EQUIPO_QUIRURGICO (N)], [Un miembro del personal puede participar en múltiples equipos quirúrgicos.],
)

== 2.3. Especificaciones y consideraciones sobre el modelo

*Herencia (ISA)*: La especialización de `PERSONAL_CLINICO` en `MEDICOS` y `ENFERMEROS` se modela como una jerarquía completa y disjunta (cobertura total, sin solapamiento). Se utiliza un discriminador `tipo_personal` en la superclase para identificar el tipo de especialización. Esta estructura permite que cualquier miembro del personal pueda participar en relaciones genéricas (como `EQUIPO_QUIRURGICO`), mientras que las tablas de las subclases almacenan los atributos específicos de médicos y enfermeros.

*Bifurcaciones clínicas exclusivas*: El modelo refleja que una admisión no puede pertenecer simultáneamente a más de una ruta clínica. Las tablas `PRE_CONSULTA_VITALES`, `ATENCION_AMBULATORIA`, `EVALUACION_TRIAJE`, `ATENCION_EMERGENCIAS` e `INGRESOS_HOSPITALIZACION` están asociadas a `ADMISIONES` mediante relaciones 1:1. Cada una de estas tablas solo debe existir si el `tipo_ingreso` correspondiente es el declarado. Esta estructura garantiza la exclusividad de las rutas clínicas.

*Entidad débil*: La entidad `CAMAS` depende identificativamente de `HABITACIONES`. Su llave primaria es compuesta `(id_habitacion, numero_cama)`, lo que permite identificar cada cama dentro de su habitación de manera inequívoca.

*Origen de cirugías*: La relación entre `OPERACIONES_CIRUGIAS` y sus orígenes (`ATENCION_EMERGENCIAS` e `INGRESOS_HOSPITALIZACION`) es 1:1 en ambos extremos, pero con la restricción de que al menos uno de los dos orígenes debe estar presente. Esta regla se implementará a nivel de base de datos mediante una restricción `CHECK` que evalúe que `id_emergencia_origen IS NOT NULL OR id_hospitalizacion_origen IS NOT NULL`.

*Camas ocupadas*: La relación `OCUPADA_POR` entre `CAMAS` e `INGRESOS_HOSPITALIZACION` es 1:N porque una misma cama puede ser ocupada por diferentes pacientes en diferentes momentos (en distintos ingresos hospitalarios). Esto permite mantener el historial completo de ocupación de cada cama. El estado actual de la cama (`Libre` u `Ocupada`) se mantiene desnormalizado en la tabla `CAMAS` para facilitar consultas frecuentes, pero debe ser gestionado por la lógica de aplicación o mediante triggers.

*Participación N:M*: La relación `PARTICIPA` entre `OPERACIONES_CIRUGIAS` y `PERSONAL_CLINICO` es N:M, resuelta mediante la tabla asociativa `EQUIPO_QUIRURGICO`. Esta tabla incluye el atributo `rol_en_cirugia`, que permite calificar el tipo de participación de cada miembro del personal en cada cirugía. La PK compuesta `(id_operacion, id_personal)` garantiza que cada persona solo pueda participar una vez en una misma cirugía.

#line(length: 100%, stroke: 0.6pt)
#pagebreak()

#page(width: 30cm)[
  = 3. Modelo Relacional
  
  == 3.1. Modelo Relacional
  
  A continuación se presentan las tablas del esquema relacional obtenidas de la transformación del modelo entidad-relación, siguiendo las reglas de mapeo estándar. En cada tabla se indican las claves primarias (`PK` subrayada), las claves foráneas (`FK`), los dominios de los atributos y las restricciones adicionales.
  #table(
  columns: (1.13fr, 2.2fr, 1fr),
  align: (left, left, left),
  table.header([*Tabla*], [*Columnas (PK subrayada, FK indicada)*], [*Descripción*]),
  [*PERSONAL_CLINICO*], [id_personal INTEGER,\ nombre VARCHAR(100),\ tipo_personal VARCHAR(15)\ CHECK (tipo_personal IN ('Médico','Enfermero'))], [Superclase del personal clínico],
  
  [*MEDICOS*], [id_personal INTEGER FK→PERSONAL_CLINICO,\ especialidad VARCHAR(50),\ numero_colegiatura VARCHAR(20) UNIQUE], [Médicos (subclase de PERSONAL_CLINICO)],
  
  [*ENFERMEROS*], [id_personal INTEGER FK→PERSONAL_CLINICO,\ turno VARCHAR(20),\ area_asignada VARCHAR(50)], [Enfermeros (subclase de PERSONAL_CLINICO)],
  
  [*PACIENTES*], [id_paciente INTEGER,\ dni VARCHAR(20) UNIQUE,\ nombre VARCHAR(100),\ fecha_nacimiento DATE], [Datos demográficos de los pacientes],
  
  [*CITAS_MEDICAS*], [id_cita INTEGER,\ fecha_programada TIMESTAMP,\ estado_cita VARCHAR(15),\ id_paciente INTEGER FK→PACIENTES,\ id_medico INTEGER FK→MEDICOS], [Citas programadas para consulta externa], 
  
  [*ADMISIONES*], [id_admision INTEGER,\ tipo_ingreso VARCHAR(20),\ fecha_ingreso TIMESTAMP,\ id_paciente INTEGER FK→PACIENTES,\ id_cita_origen INTEGER FK→CITAS_MEDICAS NULL], [Episodios de ingreso al hospital], 
  
  [*PRE_CONSULTA_VITALES*], [id_admision INTEGER FK→ADMISIONES,\ presion_arterial VARCHAR(10),\ peso DECIMAL(5,2),\ id_enfermero INTEGER FK→ENFERMEROS], [Signos vitales tomados antes de la consulta ambulatoria],
  
  [*ATENCION_AMBULATORIA*], [id_admision INTEGER FK→ADMISIONES,\ diagnostico TEXT,\ id_medico INTEGER FK→MEDICOS],[Diagnóstico emitido en la consulta ambulatoria],
  
  [*EVALUACION_TRIAJE*], [id_admision INTEGER FK→ADMISIONES,\ nivel_urgencia VARCHAR(10),\ sintoma_principal TEXT,\ id_enfermero INTEGER FK→ENFERMEROS], [Clasificación de triaje en el servicio de emergencias], 
  
  [*ATENCION_EMERGENCIAS*], [id_admision INTEGER FK→ADMISIONES,\ estado_estabilizacion TEXT,\ id_medico_turno INTEGER FK→MEDICOS], [Atención médica de estabilización en emergencias],
  
  [*HABITACIONES*], [id_habitacion INTEGER,\ piso INTEGER,\ sector VARCHAR(20)], [Habitaciones del hospital], 
  
  [*CAMAS*], [id_habitacion INTEGER FK→HABITACIONES,\ numero_cama INTEGER,\ estado VARCHAR(10) CHECK (estado IN ('Libre','Ocupada'))], [Camas dentro de cada habitación (entidad débil)],
  
  [*INGRESOS_HOSPITALIZACION*], [id_admision INTEGER FK→ADMISIONES,\ fecha_alta TIMESTAMP NULL,\ id_habitacion INTEGER,\ numero_cama INTEGER,\ FK (id_habitacion, numero_cama) → CAMAS], [Estancia hospitalaria asociada a una admisión de Hospitalización],
  
  [*SALAS_OPERACION*], [id_sala INTEGER,\ equipamiento_especial TEXT], [Salas de operaciones],
  
  [*OPERACIONES_CIRUGIAS*], [id_operacion INTEGER,\ fecha_operacion TIMESTAMP,\ id_sala INTEGER FK→SALAS_OPERACION,\ id_cirujano_principal INTEGER FK→MEDICOS,\ id_emergencia_origen INTEGER FK→ATENCION_EMERGENCIAS NULL,\ id_hospitalizacion_origen INTEGER\ FK→INGRESOS_HOSPITALIZACION NULL,\ \ CHECK (id_emergencia_origen IS NOT NULL OR id_hospitalizacion_origen IS NOT NULL)], [Procedimientos quirúrgicos realizados],
  
  [*EQUIPO_QUIRURGICO*], [id_operacion INTEGER FK→OPERACIONES_CIRUGIAS,\  id_personal INTEGER FK→PERSONAL_CLINICO,\ rol_en_cirugia VARCHAR(20) CHECK (rol_en_cirugia IN ('Anestesiólogo','Instrumentista','Primer Ayudante','Circulante'))], [Participación del personal clínico en una cirugía]
)
]

== 3.2. Especificaciones de transformación

=== 3.2.1. Entidades

Cada entidad regular (no débil, no subclase) del modelo entidad-relación se transformó en una tabla independiente con todos sus atributos atómicos. Las siguientes entidades se mapearon directamente a tablas:

- `PACIENTES`
- `CITAS_MEDICAS`
- `ADMISIONES`
- `HABITACIONES`
- `SALAS_OPERACION`
- `OPERACIONES_CIRUGIAS`

En cada caso, la clave primaria de la tabla se corresponde con el identificador único definido en la entidad (`id_paciente`, `id_cita`, `id_admision`, `id_habitacion`, `id_sala`, `id_operacion`).

=== 3.2.2. Entidades débiles

La entidad débil `CAMAS` depende identificativamente de la entidad fuerte `HABITACIONES`. Siguiendo la regla de mapeo para entidades débiles, se generó una tabla con una clave primaria compuesta formada por la clave primaria de la entidad fuerte (`id_habitacion`) más su discriminante (`numero_cama`). Se incluyó una clave foránea hacia `HABITACIONES` que forma parte de la clave primaria.

La tabla resultante es:

`CAMAS` (id_habitacion, numero_cama, estado)

- `id_habitacion` es FK → `HABITACIONES` y también PK
- `numero_cama` es PK (parte del discriminante)
- `estado` es un atributo no clave de la entidad débil

=== 3.2.3. Superclases y subclases

La especialización de `PERSONAL_CLINICO` en `MEDICOS` y `ENFERMEROS` es una jerarquía *total y disjunta* (cobertura completa y sin solapamiento). La estrategia de mapeo elegida es la de *tablas separadas para superclase y subclases* (opción 3 del libro de Elmasri & Navathe), que ofrece un buen equilibrio entre normalización y eficiencia de consultas.

- *Tabla para la superclase*: `PERSONAL_CLINICO` contiene los atributos comunes (`id_personal`, `nombre`, `tipo_personal`). El atributo `tipo_personal` actúa como discriminador.
- *Tabla para cada subclase*: `MEDICOS` y `ENFERMEROS` contienen los atributos específicos de cada tipo. La clave primaria de cada subclase (`id_personal`) es a la vez una clave foránea que referencia a `PERSONAL_CLINICO`.

Esta aproximación permite que la superclase sea referenciada desde relaciones genéricas (como `EQUIPO_QUIRURGICO`), mientras que las subclases conservan los atributos específicos de cada rol clínico.

=== 3.2.4. Relaciones binarias

==== 3.2.4.1. Relaciones 1:N

- `AGENDA```
- `ATIENDE_CITA`
- `ES INGRESADO`
- `REALIZA_TOMA`
- `CONSULTA`
- `CLASIFICA`
- `ATIENDE_EMERGENCIA`
- `SEDE_DE`
- `CIRUJANO_PRINCIPAL`
- `OCUPADA_POR`

Se implementaron agregando la clave primaria de la entidad del lado "1" como clave foránea en la tabla del lado "N". Ejemplos:

- `CITAS_MEDICAS.id_paciente` FK → `PACIENTES.id_paciente`
- `CITAS_MEDICAS.id_medico` FK → `MEDICOS.id_personal`
- `PRE_CONSULTA_VITALES.id_enfermero` FK → `ENFERMEROS.id_personal`
- `ATENCION_AMBULATORIA.id_medico` FK → `MEDICOS.id_personal`
- `INGRESOS_HOSPITALIZACION` incluye FK compuesta `(id_habitacion, numero_cama)` → `CAMAS`
- `OPERACIONES_CIRUGIAS.id_cirujano_principal` FK → `MEDICOS.id_personal`
- `OPERACIONES_CIRUGIAS.id_sala` FK → `SALAS_OPERACION.id_sala`

==== 3.2.4.2. Relaciones 1:1 con participación total de una de las entidades

- `SE_TOMAN_SIGNOS`
- `RESULTA_EN_CONSULTA`
- `SE_CLASIFICA`
- `RECIBE_ESTABILIZACION`
- `SE_HOSPITALIZA`

Se optó por *fusionar la clave foránea como clave primaria* en la tabla correspondiente a la "entidad hija" de cada bifurcación. Ejemplos:

- `PRE_CONSULTA_VITALES.id_admision` es PK y FK → `ADMISIONES.id_admision`
- `ATENCION_AMBULATORIA.id_admision` es PK y FK → `ADMISIONES.id_admision`
- `EVALUACION_TRIAJE.id_admision` es PK y FK → `ADMISIONES.id_admision`
- `ATENCION_EMERGENCIAS.id_admision` es PK y FK → `ADMISIONES.id_admision`
- `INGRESOS_HOSPITALIZACION.id_admision` es PK y FK → `ADMISIONES.id_admision`

==== 3.2.4.3. Relación 1:1 opcional
Se colocó una clave foránea opcional en `ADMISIONES` que referencia a `CITAS_MEDICAS`, permitiendo valores `NULL`.

- `ADMISIONES.id_cita_origen` FK → `CITAS_MEDICAS.id_cita` (NULLABLE)

==== 3.2.4.4. Relación N:M:
Participa entre `OPERACIONES_CIRUGIAS` y `PERSONAL_CLINICO`. Se creó la tabla asociativa `EQUIPO_QUIRURGICO` con clave primaria compuesta por las claves de las dos entidades participantes.

`EQUIPO_QUIRURGICO` (id_operacion, id_personal, rol_en_cirugia)

- `id_operacion` FK → `OPERACIONES_CIRUGIAS.id_operacion`
- `id_personal` FK → `PERSONAL_CLINICO.id_personal`

Esta tabla incluye además el atributo `rol_en_cirugia`, propio de la relación.

==== 3.2.4.5 Relaciones 1:1 opcionales de origen quirúrgico

En `DERIVA_A_CIRUGIA` y `PROGRAMA_CIRUGIA`. Se agregaron claves foráneas opcionales en `OPERACIONES_CIRUGIAS` hacia `ATENCION_EMERGENCIAS` e `INGRESOS_HOSPITALIZACION`. Se añadió una restricción `CHECK` a nivel de tabla para garantizar que al menos uno de los dos orígenes esté presente.

- `OPERACIONES_CIRUGIAS.id_emergencia_origen` FK → `ATENCION_EMERGENCIAS.id_admision` (NULLABLE)
- `OPERACIONES_CIRUGIAS.id_hospitalizacion_origen` FK → `INGRESOS_HOSPITALIZACION.id_admision` (NULLABLE)
- `CHECK (id_emergencia_origen IS NOT NULL OR id_hospitalizacion_origen IS NOT NULL)`

=== 3.2.5. Relaciones ternarias

No existen relaciones ternarias en el modelo. La participación múltiple del personal clínico en cirugías ya ha sido resuelta mediante la relación binaria N:M `PARTICIPA`, con la tabla asociativa `EQUIPO_QUIRURGICO` que incluye el atributo de rol.

#page(width: 30cm)[
  == 3.3. Diccionario de datos
  
  A continuación se detalla cada tabla con su descripción, columnas, tipos de datos, dominios y restricciones adicionales.
  
  #heading(level: 3, outlined: false)[PERSONAL_CLINICO]
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_personal], [INTEGER], [PK, Autoincremental], [Identificador único del personal clínico], [nombre], [VARCHAR(100)], [NOT NULL], [Nombre completo del trabajador], [tipo_personal], [VARCHAR(15)], [CHECK (tipo_personal IN ('Médico','Enfermero'))], [Discriminador de especialización]
  )
  
  #heading(level: 3, outlined: false)[MEDICOS]
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_personal], [INTEGER], [PK, FK→PERSONAL_CLINICO], [Identificador (hereda de la superclase)], [especialidad], [VARCHAR(50)], [NOT NULL], [Especialidad médica (Cardiología, Cirugía, etc.)], [numero_colegiatura], [VARCHAR(20)], [UNIQUE, NOT NULL], [Número de colegiatura ante el Colegio Médico]
  )
  
  #heading(level: 3, outlined: false)[ENFERMEROS]  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_personal], [INTEGER], [PK, FK→PERSONAL_CLINICO], [Identificador (hereda de la superclase)], [turno], [VARCHAR(20)], [NOT NULL], [Turno de trabajo (Mañana, Tarde, Noche)], [area_asignada], [VARCHAR(50)], [NOT NULL], [Área o servicio asignado (Emergencias, UCI, etc.)]
  )

  #heading(level: 3, outlined: false)[PACIENTES]  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_paciente], [INTEGER], [PK, Autoincremental], [Identificador único del paciente], [dni], [VARCHAR(20)], [UNIQUE, NOT NULL], [Documento Nacional de Identidad], [nombre], [VARCHAR(100)], [NOT NULL], [Nombre completo del paciente], [fecha_nacimiento], [DATE], [NOT NULL], [Fecha de nacimiento]
  )

  #heading(level: 3, outlined: false)[CITAS_MEDICAS]
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_cita], [INTEGER], [PK, Autoincremental], [Identificador único de la cita], [fecha_programada], [TIMESTAMP], [NOT NULL], [Fecha y hora programada para la cita], [estado_cita], [VARCHAR(15)], [CHECK (estado_cita IN ('Programada','Cancelada','Asistió'))], [Estado actual de la cita], [id_paciente], [INTEGER], [FK→PACIENTES, NOT NULL], [Paciente que solicita la cita], [id_medico], [INTEGER], [FK→MEDICOS, NOT NULL], [Médico que atiende la cita]
  )


  #heading(level: 3, outlined: false)[ADMISIONES]
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, Autoincremental], [Identificador único de la admisión], [tipo_ingreso], [VARCHAR(20)], [CHECK (tipo_ingreso IN ('Ambulatorio','Emergencia','Hospitalización'))], [Vía de ingreso al hospital], [fecha_ingreso], [TIMESTAMP], [NOT NULL], [Momento del ingreso al hospital], [id_paciente], [INTEGER], [FK→PACIENTES, NOT NULL], [Paciente admitido], [id_cita_origen], [INTEGER], [FK→CITAS_MEDICAS, NULL], [Cita que originó la admisión (si aplica)]
  )

  #heading(level: 3, outlined: false)[PRE_CONSULTA_VITALES]  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, FK→ADMISIONES], [Admisión ambulatoria asociada (FK y PK)], [presion_arterial], [VARCHAR(10)], [NOT NULL], [Lectura de presión arterial (ej., "120/80")], [peso], [DECIMAL(5,2)], [NOT NULL], [Peso del paciente en kilogramos], [id_enfermero], [INTEGER], [FK→ENFERMEROS, NOT NULL], [Enfermero que tomó los signos vitales]
  )

  #heading(level: 3, outlined: false)[ATENCION_AMBULATORIA]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, FK→ADMISIONES], [Admisión ambulatoria asociada (FK y PK)], [diagnostico], [TEXT], [NOT NULL], [Diagnóstico emitido por el médico], [id_medico], [INTEGER], [FK→MEDICOS, NOT NULL], [Médico que realizó la consulta]
  )

  #heading(level: 3, outlined: false)[EVALUACION_TRIAJE]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, FK→ADMISIONES], [Admisión de emergencia asociada (FK y PK)], [nivel_urgencia], [VARCHAR(10)], [CHECK (nivel_urgencia IN ('Verde','Amarillo','Rojo'))], [Clasificación de urgencia del paciente], [sintoma_principal], [TEXT], [NOT NULL], [Síntoma principal referido por el paciente], [id_enfermero], [INTEGER], [FK→ENFERMEROS, NOT NULL], [Enfermero que realizó la evaluación de triaje]
  )

  #heading(level: 3, outlined: false)[ATENCION_EMERGENCIAS]  
    
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, FK→ADMISIONES], [Admisión de emergencia asociada (FK y PK)], [estado_estabilizacion], [TEXT], [NOT NULL], [Resultado de la estabilización y tratamiento inicial], [id_medico_turno], [INTEGER], [FK→MEDICOS, NOT NULL], [Médico de turno que atendió la emergencia]
  )

  #heading(level: 3, outlined: false)[HABITACIONES]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_habitacion], [INTEGER], [PK, Autoincremental], [Identificador único de la habitación], [piso], [INTEGER], [NOT NULL], [Número de piso donde se ubica la habitación], [sector], [VARCHAR(20)], [NOT NULL], [Sector o área dentro del hospital]
  )

  #heading(level: 3, outlined: false)[CAMAS]  
 
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_habitacion], [INTEGER], [PK, FK→HABITACIONES], [Habitación a la que pertenece la cama], [numero_cama], [INTEGER], [PK], [Número identificador de la cama dentro de la habitación], [estado], [VARCHAR(10)], [CHECK (estado IN ('Libre','Ocupada'))], [Estado actual de ocupación], [_PK_], table.cell(colspan: 2)[`(id_habitacion, numero_cama)`], [Clave primaria compuesta]
  )

  #heading(level: 3, outlined: false)[INGRESOS_HOSPITALIZACION]  

  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_admision], [INTEGER], [PK, FK→ADMISIONES], [Admisión de hospitalización asociada], [fecha_alta], [TIMESTAMP], [NULL], [Fecha de alta (nulo si el paciente sigue internado)], [id_habitacion], [INTEGER], [FK componente], [Referencia a la habitación de la cama asignada], [numero_cama], [INTEGER], [FK componente], [Referencia al número de cama asignada], [_FK_], table.cell(colspan: 2)[`(id_habitacion, numero_cama)` → `CAMAS`], [Clave foránea compuesta a la cama asignada]
  )

  #heading(level: 3, outlined: false)[SALAS_OPERACION]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_sala], [INTEGER], [PK, Autoincremental], [Identificador único de la sala de operaciones], [equipamiento_especial], [TEXT], [NULL], [Descripción del equipamiento especial disponible]
  )

  #heading(level: 3, outlined: false)[OPERACIONES_CIRUGIAS]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_operacion], [INTEGER], [PK, Autoincremental], [Identificador único de la cirugía], [fecha_operacion], [TIMESTAMP], [NOT NULL], [Fecha y hora en que se realizó la operación], [id_sala], [INTEGER], [FK→SALAS_OPERACION, NOT NULL], [Sala de operaciones donde se realizó la cirugía], [id_cirujano_principal], [INTEGER], [FK→MEDICOS, NOT NULL], [Médico que actuó como cirujano principal], [id_emergencia_origen], [INTEGER], [FK→ATENCION_EMERGENCIAS, NULL], [Emergencia que originó la cirugía (si aplica)], [id_hospitalizacion_origen], [INTEGER], [FK→INGRESOS_HOSPITALIZACION, NULL], [Ingreso hospitalario que originó la cirugía (si aplica)], [_CHECK_], table.cell(colspan: 2)[`id_emergencia_origen IS NOT NULL OR id_hospitalizacion_origen IS NOT NULL`], [Garantiza que la cirugía tenga al menos un origen]
  )
  #heading(level: 3, outlined: false)[EQUIPO_QUIRURGICO]  
  
  #table(
    columns: (0.9fr, 0.6fr, 2fr, 1.1fr),
    align: (left, left, left, left),
    table.header([*Columna*], [*Tipo*], [*Restricción*], [*Descripción*]),
    [id_operacion], [INTEGER], [PK, FK→OPERACIONES_CIRUGIAS], [Cirugía en la que participa el personal], [id_personal], [INTEGER], [PK, FK→PERSONAL_CLINICO], [Personal clínico que participa en la cirugía], [rol_en_cirugia], [VARCHAR(20)], [CHECK (rol_en_cirugia IN ('Anestesiólogo','Instrumentista','Primer Ayudante','Circulante'))], [Rol desempeñado por el personal en la cirugía], [_PK_], table.cell(colspan: 2)[`(id_operacion, id_personal)`], [Clave primaria compuesta]
  )

  == Modelo Entidad Relacion

#image("ER_Proyecto.drawio (1).png")
]
Se adjunta el #link("https://drive.google.com/drive/folders/1R9ORWCOr1o3s6nTGhIMgjTrIakkyOBK3?usp=sharing")[archivo de draw.io] para una mejor visualización


= Referencias

+ Banco Mundial. (2023). Sistemas de gestión de información en salud en el Perú. Banco Mundial.https://documents1.worldbank.org/curated/en/099062123174135607/pdf/P1778220d5911f0bd081d205543f78f357d.pdf
+ Anusha, W. (2013). Sistema de gestión hospitalaria. UCSC Digital Library Collection. https://dl.ucsc.cmb.ac.lk/jspui/handle/123456789/1208

+ Elmasri, R., & Navathe, S. B. (2016). _Fundamentals of Database Systems_ (7th ed.). Pearson. (Referencia estándar para reglas de transformación de modelos entidad-relación a esquemas relacionales).

+ Huapaya-Huertas, O., Palomino-Rojas, J., Calle-Texeira, C., Alvarez-Huiman, G., Montesinos-Segura, R., & Taype-Rondan, A. (2021). Experience of the San Pablo Hospital Complex (Peru) in the implementation of an electronic medical records system. _Anales de la Facultad de Medicina_, 82(4), 349-354. http://www.scielo.org.pe/pdf/afm/v82n4/1025-5583-afm-82-04-00349.pdf

+ Superintendencia Nacional de Salud (s.f). SUSALUD Datos Abiertos. http://datos.susalud.gob.pe/