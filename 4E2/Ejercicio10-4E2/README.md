Ejercicio 10: Sistema Empresarial de Cumplimiento Normativo y Auditoría de Riesgos

Contexto del problema: En una institución bancaria global, cualquier alteración en el perfil de riesgo de una cuenta corporativa debe activar de manera concurrente y auditada los subsistemas de prevención de lavado de dinero, análisis legal y notificación a organismos regulatorios internacionales.

Objetivo de aprendizaje: Desarrollar un Observer robusto de grado empresarial que combine seguridad estricta, trazabilidad de eventos críticos y protección contra fallos en cascada durante la notificación.

Requisitos funcionales:

Registrar y disparar modificaciones en el nivel de riesgo de una cuenta asegurando la ejecución secuencial y controlada de todos los observadores regulatorios obligatorios.

Generar un registro inmutable de qué entidades fueron notificadas exitosamente y cuáles reportaron incidencias de procesamiento durante la auditoría.

Restricciones técnicas:

La arquitectura del sujeto observable debe implementar un mecanismo de aislamiento de errores por cada observador para asegurar que la falla de un sistema regulatorio no bloquee la ejecución de los demás.

La gestión interna de la lista de observadores debe ser completamente segura ante entornos de ejecución multihilo complejos.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Al iniciar la aplicación se crea una cuenta corporativa con nivel de riesgo MEDIO.

Luego se registran los tres sistemas regulatorios como observadores del GestorRiesgos.

Se realizan tres modificaciones:

Modificación

Prevención de lavado

Análisis legal

Reportes regulatorios

MEDIO → ALTO

Exitoso

Exitoso

Exitoso

ALTO → CRITICO

Exitoso

Incidencia simulada

Exitoso

CRITICO → BAJO

Exitoso

No suscripto

Exitoso

Durante la segunda modificación, el sistema de análisis legal genera una excepción simulada.

El gestor captura la excepción y continúa con el siguiente observador, por lo que los reportes regulatorios también reciben y procesan el evento.

Posteriormente, se elimina la suscripción del sistema de análisis legal y se realiza una nueva modificación. De esta manera se demuestra que el sistema permite administrar dinámicamente los observadores.

Finalmente, se muestra el historial de auditoría con los resultados individuales de cada intento de notificación.

CÓDIGO CLAVE:

SISTEMA FUNCIONANDO:

<img width="1126" height="429" alt="image" src="https://github.com/user-attachments/assets/6f7fcfb6-67d5-410e-9576-1d45c594e74c" />
<img width="1126" height="356" alt="image" src="https://github.com/user-attachments/assets/2f953288-44a9-48ca-823b-521b3a30c029" />
<img width="1190" height="444" alt="image" src="https://github.com/user-attachments/assets/90331695-d2ba-4503-b93d-b48ef87736ef" />
<img width="1148" height="310" alt="image" src="https://github.com/user-attachments/assets/35ddd72f-b6d1-4da8-8229-af001a476079" />
<img width="1193" height="540" alt="image" src="https://github.com/user-attachments/assets/81bc3a89-d03c-484b-864b-74006158411a" />

DIAGRAMAUML:

<img width="1585" height="960" alt="diagrama-uml-Ejercicio_10___Sistema_Empresarial_de_Cumplimiento_Normativo_y_Auditoría_de_Riesgos" src="https://github.com/user-attachments/assets/f5bb04a7-bd83-42aa-82d1-40e136689b07" />

MAIN:

<img width="764" height="588" alt="image" src="https://github.com/user-attachments/assets/0c71b2be-7fd5-445f-ae7f-57b5b118934b" />
<img width="753" height="545" alt="image" src="https://github.com/user-attachments/assets/750e98e6-6a6c-4ddd-89fd-26c06e21eae7" />
