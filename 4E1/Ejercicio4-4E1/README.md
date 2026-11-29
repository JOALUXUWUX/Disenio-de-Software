Ejercicio 4: Sistema de Alertas de Stock Bajo para Comercio Electrónico

Contexto del problema: Una tienda en línea necesita notificar automáticamente al departamento de compras y al sistema de marketing cuando el inventario de un producto desciende por debajo de un umbral mínimo preestablecido, permitiendo activar órdenes de reabastecimiento o campañas de liquidación.

Objetivo de aprendizaje: Diseñar un Observer funcional que gestione un estado interno dinámico con reglas de negocio condicionales y notificaciones selectivas.

Requisitos funcionales:

Permitir disminuir la cantidad en stock de un producto a través de operaciones de venta simuladas.

Evaluar el umbral crítico tras cada modificación y notificar exclusivamente a los departamentos interesados cuando se cumpla la condición de stock bajo.

Restricciones técnicas:

El producto sujeto debe encapsular los datos de inventario y protegerlos contra modificaciones externas no autorizadas.

La implementación debe permitir que los observadores decidan qué acción tomar basándose en los datos recibidos durante la notificación.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Observer mediante una interfaz de sujeto y una interfaz de observador.

La clase SistemaInventario funciona como sujeto concreto y administra las operaciones de venta. Después de cada modificación del stock, evalúa si la cantidad disponible se encuentra por debajo del umbral mínimo.

Cuando se detecta por primera vez una situación de stock bajo, se notifica a los observadores registrados. Cada uno recibe el nombre del producto, el stock actual y el umbral mínimo.

Los observadores concretos son:

DepartamentoCompras: recibe la alerta y simula una solicitud de reabastecimiento.

SistemaMarketing: recibe la alerta y evalúa si corresponde preparar una campaña de liquidación.

Código Clave

SISTEMA FUNCIONANDO:

<img width="468" height="536" alt="image" src="https://github.com/user-attachments/assets/1d528f60-032e-4d9d-a2e9-8d97f87b839d" />
<img width="586" height="502" alt="image" src="https://github.com/user-attachments/assets/8fee5aad-5e28-4064-8e09-ea13fa1751ab" />
<img width="405" height="197" alt="image" src="https://github.com/user-attachments/assets/59c7516e-73d8-4ad1-b98c-786a739b3ce5" />

DIAGRAMAUML:

<img width="1428" height="860" alt="AlertasStock-Sistema_de_Alertas_de_Stock_Bajo___Observer" src="https://github.com/user-attachments/assets/0adaa5f6-fb94-4dc8-ae30-31f02f5113ba" />

MAIN:

<img width="909" height="605" alt="image" src="https://github.com/user-attachments/assets/e52e8d34-9719-41e2-8b39-fdade42cfa53" />
<img width="808" height="365" alt="image" src="https://github.com/user-attachments/assets/3d6999c3-5efd-4dd3-90c6-31692552cf04" />
