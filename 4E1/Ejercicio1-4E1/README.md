Ejercicio 1: Notificador de Cambio de Temperatura

Contexto del problema: Una estación meteorológica digital necesita actualizar simultáneamente múltiples pantallas informativas distribuidas en el edificio cada vez que la temperatura ambiente experimenta una variación significativa.

Objetivo de aprendizaje: Comprender la estructura básica y el propósito fundamental del patrón Observer mediante la relación de uno a muchos entre un sujeto observable y sus observadores dependientes.

Requisitos funcionales:

Permitir registrar y desvincular pantallas u otros dispositivos interesados en recibir los cambios meteorológicos.

Notificar automáticamente a todos los dispositivos suscritos cada vez que se actualice el valor de la temperatura en el sensor principal.

Restricciones técnicas:

El sujeto observable debe mantener una colección interna genérica de observadores sin conocer los detalles de implementación de cada dispositivo visual.

Los observadores deben implementar una interfaz común que declare el método de recepción de la actualización.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer establece una relación de uno a muchos entre un sujeto y sus observadores.

Cuando el sujeto modifica su estado, notifica automáticamente a todos los observadores registrados, sin necesitar conocer los detalles internos de cada uno.

Código Clave

SISTEMA FUNCIONANDO:

<img width="493" height="537" alt="image" src="https://github.com/user-attachments/assets/4fa9076a-8d2d-492f-8b32-b08106829abc" />

DIAGRAMAUML:

<img width="676" height="809" alt="notificador_temperatura_ejercicio1-Ejercicio_1___Notificador_de_Cambio_de_Temperatura" src="https://github.com/user-attachments/assets/3f793f9d-a54f-4d6e-9f0c-3c19b3321626" />

MAIN:

<img width="920" height="594" alt="image" src="https://github.com/user-attachments/assets/c2e9d948-becd-485a-9daf-39cf1da09a40" />
<img width="733" height="384" alt="image" src="https://github.com/user-attachments/assets/fe011242-c22a-4d72-9bfa-9ab5134ae5c6" />
