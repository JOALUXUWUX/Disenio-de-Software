Ejercicio 9: Motor Asíncrono de Eventos para Monitoreo de Servidores

Contexto del problema: Una infraestructura distribuida simulada requiere un bus de eventos centralizado donde diferentes microservicios se registran para escuchar alertas críticas de sistema (como "CPU al 90%", "Memoria Insuficiente" o "Fallo de Disco") y ejecutar acciones de contingencia de forma desacoplada.

Objetivo de aprendizaje: Diseñar un reto avanzado que combine el patrón Observer con un bus de eventos centralizado, gestión de tipos de mensajes y control eficiente de suscripciones bajo alta concurrencia.

Requisitos funcionales:

Permitir que los nodos del sistema publiquen eventos estructurados conteniendo un código de severidad y un cuerpo de datos descriptivo.

Despachar el evento publicado exclusivamente a los observadores que se hayan registrado para escuchar esa categoría específica de incidencia.

Restricciones técnicas:

El bus de eventos debe gestionar estructuras de datos indexadas por tipo de alerta para optimizar el enrutamiento de los mensajes.

La implementación debe ser robusta ante excepciones lanzadas por observadores individuales para evitar que un fallo en un oyente interrumpa la notificación a los demás componentes.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Durante la ejecución se crea un bus de eventos con cuatro hilos disponibles y dos nodos de monitoreo.

Se registran dos servicios principales:

Servicio de contingencia.

Servicio de registro.

Ambos se suscriben a las categorías CPU, MEMORIA y DISCO.

Luego se simulan diferentes incidencias:

Nodo

Categoría

Severidad

Descripción

Servidor-01

CPU

4

Uso de CPU al 90%.

Servidor-02

MEMORIA

5

Memoria disponible insuficiente.

Servidor-01

DISCO

3

Errores en una unidad de almacenamiento.

También se registra un observador defectuoso únicamente para la categoría CPU. Cuando recibe una notificación, genera una excepción simulada.

El bus captura ese error sin interrumpir el procesamiento de los demás observadores.

Finalmente, se cancela la suscripción del observador defectuoso y se publica una nueva alerta de CPU.

Al terminar la ejecución, el bus espera la finalización de las tareas pendientes y cierra el grupo de hilos.

CÓDIGO CLAVE

SISTEMA FUNCIONANDO:

<img width="518" height="488" alt="image" src="https://github.com/user-attachments/assets/4da799c4-016c-48a8-8845-f4ab17c089db" />
<img width="439" height="539" alt="image" src="https://github.com/user-attachments/assets/aa532860-a286-4383-b55b-281f7b02aa79" />
<img width="1231" height="545" alt="image" src="https://github.com/user-attachments/assets/79dc18f1-54dd-40fc-b04f-d9d82e780b80" />

DIAGRAMAUML:

<img width="1266" height="1041" alt="diagrama-uml-Motor_Asincrono_de_Eventos_para_Monitoreo_de_Servidores" src="https://github.com/user-attachments/assets/15728188-d0b4-4388-9760-f2d2f2a6a3ee" />


MAIN:

<img width="748" height="520" alt="image" src="https://github.com/user-attachments/assets/17279d43-8003-4a9d-8be2-01fa6b5ac038" />
<img width="701" height="497" alt="image" src="https://github.com/user-attachments/assets/351ee1db-cb99-48b5-8939-729a880f3c8e" />
<img width="807" height="526" alt="image" src="https://github.com/user-attachments/assets/6d92a9c9-9376-4469-a43d-134f26c13e85" />
