Aquí tienes el **Mapeo de Actores** completo para tu proyecto, con clasificación jerárquica, matriz cartesiana Interés/Influencia y estrategias de gestión diferenciadas. Está diseñado para ser insertado directamente en tu informe o presentación de proyecto interdisciplinario.

---

## MAPEO DE ACTORES - PROYECTO DE OPTIMIZACIÓN DE SALUD PÚBLICA

### Clasificación Jerárquica de Actores

| Actor                                                     | Clasificación | Rol en el Proyecto                                            | Impacto Directo/Indirecto                                    |
| --------------------------------------------------------- | ------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| **Pacientes usuarios de MINSA/EsSalud (18-65 años)**      | 🔴 Primario   | Beneficiario final, usuario de la plataforma                  | Directo: reduce tiempo de espera y trámites                  |
| **Trabajadores con CITT/recetas crónicas**                | 🔴 Primario   | Usuario prioritario del módulo de trámites digitales          | Directo: valida descansos/recetas sin desplazamiento         |
| **Familiares/cuidadores de pacientes**                    | 🔴 Primario   | Facilitador de acceso para adultos mayores o con discapacidad | Directo: reduce carga logística familiar                     |
| **Médicos especialistas y personal asistencial**          | 🔴 Primario   | Operador del sistema de citas; afectado por carga laboral     | Directo: optimiza agenda, reduce tiempos muertos             |
| **Administradores de establecimientos de salud**          | 🔴 Primario   | Gestor operativo de la implementación piloto                  | Directo: mejora indicadores de eficiencia institucional      |
| **Empleadores/empresas formales**                         | 🟡 Secundario | Se benefician de menor ausentismo laboral                     | Indirecto: recuperación de horas-productivo                  |
| **SUNAFIL**                                               | 🟡 Secundario | Supervisa validez de CITT digitales en inspecciones           | Indirecto: requiere interoperabilidad normativa              |
| **MTPE (Ministerio de Trabajo)**                          | 🟡 Secundario | Define marco de validez laboral de trámites digitales         | Indirecto: puede escalar solución a nivel nacional           |
| **Colegios Profesionales (CMP, enfermería)**              | 🟡 Secundario | Validan aspectos éticos y de práctica clínica                 | Indirecto: influencia en adopción por pares                  |
| **Proveedores tecnológicos y de infraestructura digital** | 🟡 Secundario | Posibles socios en implementación técnica                     | Indirecto: oportunidad de mercado B2G                        |
| **ONGs y sociedad civil en salud**                        | 🟡 Secundario | Vigilancia ciudadana y retroalimentación social               | Indirecto: legitimidad social del proyecto                   |
| **MINSA (Ministerio de Salud)**                           | 🔵 Clave      | Rector del sector; aprueba políticas y pilotos                | Decisor: habilita o bloquea escalamiento                     |
| **EsSalud (Seguro Social de Salud)**                      | 🔵 Clave      | Operador principal; gestiona infraestructura y datos          | Decisor: define viabilidad operativa                         |
| **Secretaría de Gobierno Digital (SGD/PCM)**              | 🔵 Clave      | Estándares de interoperabilidad y plataforma Estado.pe        | Decisor: habilita integración con ecosistema digital público |
| **MPDP (Autoridad de Protección de Datos Personales)**    | 🔵 Clave      | Garantiza cumplimiento de Ley N° 29733                        | Decisor: puede vetar por riesgos de privacidad               |
| **MEF (Ministerio de Economía y Finanzas)**               | 🔵 Clave      | Asigna presupuesto para escalamiento                          | Decisor: viabilidad financiera                               |
| **Direcciones Regionales de Salud (DIRESAs)**             | 🔵 Clave      | Implementación territorial del piloto                         | Decisor: éxito en descentralización                          |
| **Sindicatos de trabajadores de salud (FENASE, etc.)**    | 🔵 Clave      | Representan al personal operativo                             | Decisor: pueden facilitar o resistir adopción                |
| **Congreso (Comisión de Salud)**                          | 🔵 Clave      | Marco normativo para CITT digital y telemedicina              | Decisor: habilita cambios legales necesarios                 |

🔴 Primario | 🟡 Secundario | 🔵 Clave

---

## MATRIZ INTERÉS / INFLUENCIA (Mapa Cartesiano)

```
                    ALTO INTERÉS
                          │
     ┌────────────────────┼────────────────────┐
     │                    │                    │
     │  🟢 KEEP INFORMED  │  🔴 MANAGE CLOSELY │
     │  (Alto interés,    │  (Alto interés,    │
     │   baja influencia) │   alta influencia) │
     │                    │                    │
     │  • Pacientes       │  • MINSA           │
     │  • Trabajadores    │  • EsSalud         │
     │  • Familiares      │  • Directores de   │
     │  • ONGs salud      │    hospitales      │
     │  • Colegios base   │  • SGD (Gobierno   │
     │                    │    Digital)        │
     │                    │                    │
     ├────────────────────┼────────────────────┤
     │                    │                    │
     │  ⚪ MONITOR        │  🟡 KEEP SATISFIED │
     │  (Bajo interés,    │  (Bajo interés,    │
     │   baja influencia) │   alta influencia) │
     │                    │                    │
     │  • Clínicas        │  • Congreso        │
     │    privadas        │  • MPDP (Datos)    │
     │  • Proveedores     │  • MEF             │
     │    genéricos       │  • SUNAFIL/MTPE    │
     │  • Medios (salvo   │  • Sindicatos de   │
     │    coyuntura)      │    salud           │
     │  • Academia        │  • DIRESAs (no     │
     │                    │    piloto)         │
     │                    │                    │
     └────────────────────┼────────────────────┘
                          │
                    BAJO INTERÉS
                          ▼
              BAJA INFLUENCIA ←──────→ ALTA INFLUENCIA
```

---

## ESTRATEGIAS DE GESTIÓN POR CUADRANTE

### MANAGE CLOSELY (Alto Interés / Alta Influencia)
*Actores críticos: involucrar desde el diseño y mantener alineación constante.*

| Actor | Estrategia de Gestión | Frecuencia | Canal Recomendado |
|-------|----------------------|------------|------------------|
| **MINSA** | Mesa técnica de co-diseño; validación de KPIs operativos | Quincenal | Reuniones ejecutivas + reportes de avance |
| **EsSalud** | Comité de implementación piloto; pruebas de interoperabilidad | Semanal | Talleres operativos + dashboard compartido |
| **Directores de hospitales** | Empoderamiento como "campeones del cambio"; incentivos por eficiencia | Mensual | Visitas in situ + reconocimiento institucional |
| **SGD (Gobierno Digital)** | Alineación con estándares Estado.pe y API Gateway | Según hitos técnicos | Grupo de trabajo técnico interoperabilidad |

✅ **Clave**: Co-creación, transparencia en métricas, reconocimiento de liderazgo institucional.

---

### KEEP INFORMED (Alto Interés / Baja Influencia)
*Beneficiarios directos: mantener comunicación clara y canales de retroalimentación.*

| Actor | Estrategia de Gestión | Frecuencia | Canal Recomendado |
|-------|----------------------|------------|------------------|
| **Pacientes/Trabajadores** | Programas de alfabetización digital; embajadores de usuario | Continua | WhatsApp Business, quioscos en hospitales, SMS |
| **Familiares/Cuidadores** | Guías visuales de uso; soporte telefónico dedicado | Según necesidad | Línea gratuita, tutoriales en video corto |
| **ONGs de salud** | Espacios de veeduría ciudadana; publicación de resultados | Trimestral | Foros participativos + informes públicos |
| **Colegios profesionales (base)** | Capacitación en beneficios clínicos; certificación de buenas prácticas | Semestral | Webinars + materiales descargables |

✅ **Clave**: Empatía, lenguaje claro, mecanismos de escucha activa, inclusión digital.

---

### KEEP SATISFIED (Bajo Interés / Alta Influencia)
*Decisores reguladores: alinear tempranamente para evitar vetos o frenos normativos.*

| Actor | Estrategia de Gestión | Frecuencia | Canal Recomendado |
|-------|----------------------|------------|------------------|
| **Congreso (Comisión de Salud)** | Briefings sobre impacto en productividad y ahorro fiscal; propuesta de proyecto de ley habilitante | Semestral o según agenda legislativa | Audiencias técnicas + documentos de posición |
| **MPDP (Protección de Datos)** | Auditoría preventiva de privacidad; diseño "privacy by default" | En hitos de desarrollo | Informes técnicos de cumplimiento + consultas formales |
| **MEF** | Modelo de costo-beneficio con ROI público; alineación con prioridades presupuestales | Anual o según ciclo presupuestal | Notas técnicas + presentaciones ejecutivas |
| **Sindicatos de salud** | Diálogo social temprano; garantías de no precarización laboral; capacitación como beneficio | Trimestral | Mesas de diálogo + acuerdos escritos |

✅ **Clave**: Anticipación regulatoria, lenguaje de valor público, construcción de confianza.

---

### MONITOR (Bajo Interés / Baja Influencia)
*Actores periféricos: observar pasivamente y activar solo si cambian de cuadrante.*

| Actor | Estrategia de Gestión | Señal de Activación | Acción si se activa |
|-------|----------------------|---------------------|-------------------|
| **Clínicas privadas** | Monitoreo de opinión en redes y gremios | Si emiten pronunciamiento público o buscan alianzas | Invitar a mesa de innovación público-privada |
| **Proveedores tecnológicos genéricos** | Mapeo de capacidades para posible licitación futura | Si expresan interés formal en RFP | Incluir en proceso competitivo transparente |
| **Medios de comunicación** | Monitoreo de cobertura; preparación de Q&A para coyunturas | Si hay nota crítica o oportunidad de difusión | Comunicado proactivo + entrevista con vocero técnico |
| **Academia/investigadores** | Documentación abierta de metodología para replicabilidad | Si solicitan datos para investigación | Firmar acuerdo de acceso a datos anonimizados |

✅ **Clave**: Eficiencia en atención, no sobrecargar con gestiones innecesarias, pero estar preparado para escalar engagement si cambian de postura.

---

## DINÁMICA DE LA MATRIZ (Consideración estratégica)

> ⚠️ **Importante**: La posición de los actores no es estática. Un actor puede migrar de cuadrante según:
> - **Coyunturas políticas** (ej. cambio de ministro → Congreso pasa a "Manage Closely")
> - **Resultados del piloto** (ej. si hay rechazo sindical → sindicatos migran a "Manage Closely")
> - **Cobertura mediática** (ej. si hay nota crítica → medios pasan a "Keep Satisfied")

**Recomendación**: Revisar y actualizar esta matriz cada 2 meses durante la fase piloto, con un semáforo de riesgos por actor.

---

## Cómo integrar esto en tu proyecto

1. **En el Marco de Gobernanza**: Usa esta matriz para definir el Comité de Pilotaje (quién decide, quién consulta, quién informa).
2. **En el Plan de Comunicaciones**: Asigna responsables por cuadrante y cronograma de engagement.
3. **En la Gestión de Riesgos**: Cada actor en "Keep Satisfied" o "Manage Closely" debe tener un plan de mitigación de bloqueo.
4. **En la Sostenibilidad**: Los actores en "Manage Closely" son tus aliados naturales para escalamiento post-piloto.

---

### Siguiente paso lógico
Con actores mapeados y estrategias definidas, el siguiente bloque es el **Marco Lógico / Matriz de Consistencia** (Fin → Propósito → Componentes → Actividades → Indicadores → Medios de Verificación → Supuestos), alineado con esta gobernanza.

¿Quieres que te genere la **Matriz de Consistencia Interdisciplinaria** lista para el sílabo, o prefieres primero el **Árbol de Objetivos** (transformación positiva del árbol de problemas)? Dime y te lo entrego en formato profesional.