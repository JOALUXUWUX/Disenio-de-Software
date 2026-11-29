Ejercicio 9: Motor Avanzado de Eventos para Arquitectura de Microservicios Simulada

Contexto del problema: Una plataforma distribuida simulada requiere un bus de eventos centralizado donde diferentes servicios independientes se registran para escuchar cambios de estado globales (como "UsuarioRegistrado" o "PagoAprobado") y ejecutar acciones asíncronas de manera desacoplada.

Objetivo de aprendizaje: Diseñar un reto avanzado que combine el patrón Observer con un bus de eventos centralizado, gestión de tipos de mensajes y control eficiente de suscripciones bajo alta concurrencia.

Requisitos funcionales:

Permitir que los servicios publiquen eventos estructurados conteniendo un identificador de tipo y un payload de datos.

Despachar el evento publicado exclusivamente a los observadores que se hayan registrado para escuchar esa categoría específica de mensaje.

Restricciones técnicas:

El bus de eventos debe gestionar diccionarios o listas indexadas por tipo de evento para optimizar la velocidad de enrutamiento.

La implementación debe ser robusta ante excepciones lanzadas por observadores individuales para evitar que un fallo en un oyente interrumpa la notificación a los demás.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El programa realiza una simulación de comunicación entre servicios:

Se crea el bus central de eventos.

Se registran los servicios de notificaciones y auditoría para escuchar los eventos UsuarioRegistrado y PagoAprobado.

Se registra temporalmente un observador que genera una excepción al recibir un evento.

El servicio de usuarios publica un evento de registro.

El servicio de pagos publica un evento de aprobación.

El bus distribuye cada evento a sus observadores correspondientes.

Si un observador genera una excepción, el bus captura el error y continúa con los demás.

Se cancela la suscripción del observador que genera errores.

Se publica otro evento para comprobar que las suscripciones pueden modificarse durante la ejecución.

Las notificaciones se ejecutan mediante un grupo fijo de cuatro hilos, por lo que los observadores pueden procesar eventos de manera asíncrona.

Código Clave

SISTEMA FUNCIONANDO:

<img width="529" height="533" alt="image" src="https://github.com/user-attachments/assets/a92ab276-09b2-45eb-9feb-6cfa1ef58c79" />
<img width="424" height="473" alt="image" src="https://github.com/user-attachments/assets/c8d2e30e-ca0b-4a46-a0f7-d960d21f1668" />
<img width="688" height="489" alt="image" src="https://github.com/user-attachments/assets/c418037c-0a00-4f57-9d13-f4cdb3f4108f" />

DIAGRAMAUML:

<img width="1086" height="1108" alt="diagrama-uml-Ejercicio_9___Motor_Avanzado_de_Eventos__Observer_" src="https://github.com/user-attachments/assets/9a7ca6d1-939a-410b-ac77-d35a606b1e54" />

MAIN:

<img width="767" height="581" alt="image" src="https://github.com/user-attachments/assets/b37d25e0-6bd8-4017-8d91-fd2863f2f14f" />
<img width="785" height="550" alt="image" src="https://github.com/user-attachments/assets/c0e895a8-f56d-44ef-a57a-245bccbcbd27" />
<img width="854" height="433" alt="image" src="https://github.com/user-attachments/assets/0a46e912-0f3e-4d46-a53f-e77a83a62d3b" />
