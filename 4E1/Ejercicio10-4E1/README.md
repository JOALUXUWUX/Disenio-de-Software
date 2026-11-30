Ejercicio 10: Sistema Empresarial de Notificación de Riesgos y Cumplimiento Legal

Contexto del problema: En una plataforma bancaria internacional, cualquier modificación en los perfiles de riesgo de los clientes debe activar de manera concurrente y auditada los subsistemas de cumplimiento legal, prevención de lavado de dinero y generación de reportes regulatorios obligatorios.

Objetivo de aprendizaje: Desarrollar un Observer robusto de grado empresarial que combine seguridad estricta, trazabilidad de eventos críticos y protección contra fallos en cascada durante la notificación.

Requisitos funcionales:

Registrar y disparar cambios en el perfil de riesgo de un cliente asegurando la ejecución secuencial y controlada de todos los observadores regulatorios obligatorios.

Generar un registro inmutable de qué observadores fueron notificados exitosamente y cuáles reportaron incidencias de procesamiento.

Restricciones técnicas:

La arquitectura del sujeto observable debe implementar un mecanismo de aislamiento de errores (try-catch por observador) para asegurar que la falla de un sistema regulatorio no bloquee la ejecución de los demás.

La gestión interna de la lista de observadores debe ser completamente segura ante entornos de ejecución multihilo complejos.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El programa realiza una simulación de cambios en los perfiles de riesgo:

Se crea el sistema de auditoría y el gestor de riesgos.

Se registra un cliente con nivel de riesgo MEDIO.

Se registran los tres subsistemas regulatorios como observadores.

Se modifica el perfil del cliente a nivel ALTO.

El gestor genera un evento y comienza a notificar secuencialmente a los observadores.

El sistema de prevención de lavado simula una incidencia.

El gestor captura el error, registra la incidencia y continúa con el sistema de reportes regulatorios.

Se consulta la auditoría para verificar los resultados.

Se reemplaza el observador que provocaba la incidencia por uno que procesa correctamente.

Se modifica nuevamente el perfil a nivel CRITICO y se comprueba que los tres observadores finalizan correctamente.

Código Clave

SISTEMA FUNCIONANDO:

<img width="1235" height="415" alt="image" src="https://github.com/user-attachments/assets/aaa777fc-ec8e-4d0d-aa71-6e0e93ef8995" />
<img width="1222" height="439" alt="image" src="https://github.com/user-attachments/assets/71b8054e-76e8-40ba-ac9a-d9318fd62962" />
<img width="539" height="467" alt="image" src="https://github.com/user-attachments/assets/369b2058-6d42-41d2-9e77-a3f38f2dd01e" />
<img width="1206" height="370" alt="image" src="https://github.com/user-attachments/assets/30b54e61-c5f7-4aca-b5cf-44a9207c7061" />

DIAGRAMAUML:

<img width="1482" height="1161" alt="SistemaRiesgosCumplimiento-Sistema_Empresarial_de_Notificación_de_Riesgos_y_Cumplimiento_Legal" src="https://github.com/user-attachments/assets/c9a02995-d7f1-49c3-b28c-0a37a6beacf3" />

MAIN:

<img width="705" height="579" alt="image" src="https://github.com/user-attachments/assets/e72700cb-b175-4e7e-87d6-14a978049558" />
<img width="755" height="491" alt="image" src="https://github.com/user-attachments/assets/719e8c1e-e41c-4afb-b0d9-d487547c7a56" />
<img width="744" height="216" alt="image" src="https://github.com/user-attachments/assets/3534eece-9d9a-49c9-bfec-da8ec4232cec" />
