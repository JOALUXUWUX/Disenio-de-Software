Ejercicio 1: Notificador de Clic en Botón de Interfaz

Contexto del problema: Una librería gráfica minimalista necesita que un botón interactivo informe de manera automática a una función de la ventana principal cuando el usuario hace clic sobre él, sin que el botón deba conocer los detalles internos de la ventana.

Objetivo de aprendizaje: Comprender la estructura básica y el propósito fundamental del patrón Observer mediante la relación de uno a muchos entre un sujeto observable y sus observadores dependientes.

Requisitos funcionales:

Permitir registrar funciones o manejadores de eventos interesados en las acciones de pulsación del botón.

Notificar de forma automática a todos los oyentes suscritos cada vez que se simule un evento de clic sobre el componente gráfico.
Restricciones técnicas:

El sujeto observable (Botón) debe mantener una colección interna genérica de observadores sin acoplarse a implementaciones concretas de ventanas.

Los observadores deben implementar una interfaz o contrato común que declare el método de recepción del evento de clic.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Observer mediante una interfaz que define el comportamiento de los oyentes y una clase que representa el botón observable.

Código Clave

SISTEMA FUNCIONANDO:

<img width="485" height="348" alt="image" src="https://github.com/user-attachments/assets/486ea443-8680-444d-b9cd-e329acdc4cdf" />

DIAGRAMAUML:

<img width="1191" height="494" alt="diagrama-uml-Ejercicio_1___Notificador_de_Clic_en_Botón_de_Interfaz" src="https://github.com/user-attachments/assets/e12ac5b3-cc40-4fd8-a193-4a8931bcc624" />

MAIN

<img width="756" height="599" alt="image" src="https://github.com/user-attachments/assets/84b33e4c-38c7-4dec-8274-a89d1705bc43" />
