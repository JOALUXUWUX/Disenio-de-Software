Ejercicio 5: Monitor de Sensores de Humos en Edificio Inteligente

Contexto del problema: En un sistema de automatización de seguridad contra incendios, múltiples sensores inalámbricos ubicados en distintas plantas del edificio actúan como fuentes de eventos que deben alertar simultáneamente a la central de alarmas, al sistema de rociadores automáticos y al servicio de conserjería.

Objetivo de aprendizaje: Controlar la interacción segura en escenarios complejos de múltiples sujetos observables y observadores mediante una arquitectura desacoplada.

Requisitos funcionales:

Simular la detección de humo en un sensor específico, enviando una señal de emergencia con la ubicación exacta.

Activar de forma coordinada las respuestas físicas de los sistemas receptores vinculados a dicha zona.

Restricciones técnicas:

La clase del sensor debe implementar el patrón Observer de manera que múltiples sistemas de respuesta puedan escuchar una o varias fuentes de peligro simultáneamente.

Debe garantizarse que la adición de un nuevo tipo de dispositivo de respuesta no requiera modificaciones en el código de los sensores.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer establece una relación de suscripción entre un objeto principal y varios objetos observadores.

En este proyecto, cada sensor de humo funciona como un sujeto que mantiene una lista de observadores registrados.

Cuando detecta humo, genera un evento de emergencia y notifica a todos los sistemas suscritos.

Los observadores reciben la información y ejecutan sus propias acciones sin que el sensor tenga que conocer los detalles de cada implementación.

Código Clave

SISTEMA FUNCIONANDO:

<img width="899" height="403" alt="image" src="https://github.com/user-attachments/assets/2a53c026-0d9e-48c4-8286-2818e00fa033" />
<img width="915" height="402" alt="image" src="https://github.com/user-attachments/assets/24aa3d1e-c822-4f1c-a719-309837ba7db7" />
<img width="904" height="509" alt="image" src="https://github.com/user-attachments/assets/628e19e5-1853-4bd0-ab7c-0f9cdadc0a17" />
<img width="1094" height="202" alt="image" src="https://github.com/user-attachments/assets/3fd6f48b-f9e9-4d3e-8d09-2cb437305e0a" />

DIAGRAMAUML:

<img width="1510" height="893" alt="MonitorSensoresHumo-Monitor_de_Sensores_de_Humo___Patrón_Observer" src="https://github.com/user-attachments/assets/086b16e9-ba04-4eb9-9551-7f158f611a14" />

MAIN:

<img width="782" height="530" alt="image" src="https://github.com/user-attachments/assets/8fb4a5a1-109c-4752-a579-4fdbd6f0047f" />
<img width="837" height="523" alt="image" src="https://github.com/user-attachments/assets/900904ef-3824-4d42-a43f-6f735c400403" />
<img width="857" height="458" alt="image" src="https://github.com/user-attachments/assets/adf32cf9-f3de-433c-b278-9746151cf914" />
