## 2. Descripción del Proyecto

#### Variables

| N° | Nombre de la variable | Tipo de variable | Descripción |
| :---: | :--- | :--- | :--- |
| 1 | Cod_Cliente | Cualitativa | Código único que identifica al cliente dentro del sistema de la empresa |
| 2 | Cliente | Cualitativa | Nombre completo del cliente o empresa que adquirió el camión |
| 3 | N_Documento | Cualitativa | Número identificador único de la letra o documento de cobro |
| 4 | Tipo_Cliente | Cualitativa | Clasifica el perfil del cliente (C de cliente regular o V perteneciente al mismo grupo empresarial) |
| 5 | Fecha_emision | Fecha | Día, mes y año en que se emitió oficialmente la letra |
| 6 | Fecha_Vencimiento | Fecha | Fecha límite pactada para el pago de la letra |
| 7 | Ano_vencimiento | Discreta | Año extraído de la fecha de vencimiento |
| 8 | Ejercicio | Discreta | Año contable al que pertenece la deuda |
| 9 | Fecha_creacion | Fecha | Fecha en la que el documento fue registrado en el sistema |
| 10 | Moneda | Cualitativa | Divisa en la que se emitió la letra |
| 11 | Importe | Continua | Monto total original por el cual se emitió la letra |
| 12 | Saldo | Continua | Monto que falta pagar |
| 13 | Estado | Categórica | Condición actual de la letra (por vencer, vencida, cancelada) |
| 14 | Situacion | Categórica | Ubicación física o condición legal (cartera, protestada, judicial) |
| 15 | Dias_vencido | Continua | Cantidad de días de atraso desde la fecha de vencimiento |
