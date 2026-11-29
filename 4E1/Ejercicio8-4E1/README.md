Ejercicio 8: Refactorización de Código Acoplado hacia el Patrón Observer

Contexto del problema: Una aplicación heredada de gestión de proyectos contiene llamadas directas y rígidas desde la clase de tareas hacia el módulo de notificaciones por correo y el módulo de estadísticas, haciendo que cualquier cambio en los receptores rompa el código principal.

Objetivo de aprendizaje: Refactorizar un diseño acoplado basado en dependencias directas hacia un patrón Observer basado en interfaces abstractas e inversión de control.

Requisitos funcionales:

Eliminar las referencias directas y llamadas fijas a servicios específicos dentro de la lógica de cambio de estado de la tarea.

Proveer una estructura basada en eventos donde la tarea actúe como sujeto observable y los módulos externos actúen como observadores independientes.

Restricciones técnicas:

La clase tarea debe conservar únicamente la responsabilidad de gestionar su propio estado y notificar a su lista abstracta de oyentes.

Ninguna clase consumidora o de negocio debe conocer los detalles concretos de los módulos que reciben las actualizaciones.

Resolucion
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Observer, que permite establecer una relación de suscripción entre un sujeto y varios observadores.

Cuando una tarea cambia de estado, se genera un objeto EventoTarea que contiene información sobre el cambio realizado. Posteriormente, la clase Tarea notifica a todos los observadores registrados.

Código Clave

SISTEMA FUNCIONANDO:

<img width="609" height="464" alt="image" src="https://github.com/user-attachments/assets/ea553c91-fdbc-4604-986c-62fcb0758747" />
<img width="630" height="404" alt="image" src="https://github.com/user-attachments/assets/74e4f082-85cf-45ad-bd41-8c7bf7fa68bc" />
<img width="658" height="514" alt="image" src="https://github.com/user-attachments/assets/4ff98ee2-2d61-4a69-8e5e-db6da082bc60" />

DIAGRAMAUML:

<img width="1143" height="979" alt="diagrama-uml-Ejercicio_8___Gestor_de_Proyectos__Patrón_Observer_" src="https://github.com/user-attachments/assets/36f2403c-fc52-46d3-91bc-f45b38acb003" />

MAIN:

<img width="863" height="531" alt="image" src="https://github.com/user-attachments/assets/d01cac3c-7fe1-46d9-a0c6-da09db449f7e" />
<img width="800" height="323" alt="image" src="https://github.com/user-attachments/assets/1bc1c0d4-3559-4f93-b0ae-0fdc2015b41e" />
