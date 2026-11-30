Ejercicio 5: Automatización de Persianas según Sensor de Luz Solar

Contexto del problema: En un sistema domótico inteligente, un sensor fotoeléctrico mide la intensidad de la luz solar exterior y debe ordenar de manera coordinada el cierre automático de las persianas motorizadas y la atenuación de las luces interiores de la vivienda.

Objetivo de aprendizaje: Controlar la interacción segura en escenarios complejos de múltiples sujetos observables y dispositivos actuadores mediante una arquitectura desacoplada.

Requisitos funcionales:

Simular la variación de los niveles de luminosidad exterior reportados por el sensor fotoeléctrico.

Activar de forma simultánea las respuestas mecánicas y eléctricas de los sistemas receptores vinculados al cambio lumínico.

Restricciones técnicas:

La clase del sensor debe implementar el patrón Observer de manera que múltiples dispositivos actuadores puedan escuchar las variaciones de luz sin acoplamiento rígido.

La adición de un nuevo dispositivo automatizado no debe requerir modificaciones en el código fuente del sensor.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
l patrón Observer permite establecer una relación entre un sujeto observable y múltiples observadores.

Cuando el sujeto modifica su estado, notifica automáticamente a todos los observadores registrados. Cada uno recibe la información y ejecuta su propia lógica de actualización.

En este proyecto, el sensor fotoeléctrico funciona como sujeto observable, mientras que las persianas, el sistema de iluminación y el panel domótico funcionan como observadores.

CÓDIGO CLAVE

SISTEMA FUNCIONANDO:

<img width="453" height="430" alt="image" src="https://github.com/user-attachments/assets/0fb17498-702f-483c-b28f-bd6079025f0a" />
<img width="441" height="398" alt="image" src="https://github.com/user-attachments/assets/0f313457-ba29-4167-9181-4a6137850a0f" />

DIAGRAMAUML:

<img width="1367" height="899" alt="automatizacion_domotica_ejercicio5-Ejercicio_5___Automatización_de_Persianas_según_Sensor_de_Luz_Solar" src="https://github.com/user-attachments/assets/bf910621-b1e5-4b84-b2f7-2a8fb5360d1f" />

MAIN:

<img width="763" height="472" alt="image" src="https://github.com/user-attachments/assets/3e923273-e8cd-4418-998d-11a58730e045" />
<img width="762" height="495" alt="image" src="https://github.com/user-attachments/assets/1b51a71f-bdaf-4f21-9ec6-882dcc1355bd" />
