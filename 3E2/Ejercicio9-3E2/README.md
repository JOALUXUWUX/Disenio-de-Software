Ejercicio 9: Fábrica Avanzada de Sensores Ambientales para IoT

Contexto del problema: Una plataforma industrial de telemetría recopila datos de hardware utilizando diversos protocolos de comunicación de bajo nivel (como ModBus, I2C y SPI), requiriendo un sistema desacoplado que gestione la inicialización y lectura de los dispositivos conectados.

Objetivo de aprendizaje: Diseñar un reto avanzado que combine el Factory Method con principios SOLID, gestión de estado de conexiones y manejo eficiente de recursos bajo alta concurrencia.

Requisitos funcionales:

Inicializar y configurar canales de lectura de sensores específicos validando parámetros de hardware y direcciones de memoria.

Proveer un mecanismo centralizado que cree el conector adecuado y registre métricas de estado operativo inicial para cada protocolo.

Restricciones técnicas:

Las factorías concretas deben implementar manejo de excepciones robusto ante fallos en la inicialización de los puertos de hardware.

La arquitectura debe permitir registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Factory Method permite delegar la creación de objetos en clases creadoras especializadas, evitando que el gestor principal dependa de implementaciones concretas.

En este proyecto se utiliza una interfaz ConectorProtocolo, que establece las operaciones comunes para los diferentes conectores.

La clase abstracta CreadorConector define el método de fábrica crearConector(), mientras que los creadores concretos implementan la creación de cada protocolo.

Código Clave

Sistema FUNCIONANDO:

<img width="934" height="372" alt="image" src="https://github.com/user-attachments/assets/4ce77735-dc37-44db-a899-e31766b6b761" />
<img width="471" height="395" alt="image" src="https://github.com/user-attachments/assets/549ac6a1-4077-4699-b716-ae8460856ca9" />
<img width="406" height="283" alt="image" src="https://github.com/user-attachments/assets/7b9ccd12-693d-4ee2-ab72-2c6268e91693" />
<img width="362" height="278" alt="image" src="https://github.com/user-attachments/assets/4a299749-a5a6-4408-b71b-d359bb171cc4" />
<img width="369" height="370" alt="image" src="https://github.com/user-attachments/assets/e4d8dd1c-9713-445e-9aed-feb2e6638b3f" />
<img width="396" height="519" alt="image" src="https://github.com/user-attachments/assets/d54effc4-6edf-440b-bebe-5a59725cf1a7" />
<img width="378" height="538" alt="image" src="https://github.com/user-attachments/assets/deede233-73aa-4a37-b811-108690708858" />

DiagramaUML:

<img width="1917" height="1320" alt="Diagrama-uml-Ejercicio_9___Gestor_Avanzado_de_Sensores_IoT" src="https://github.com/user-attachments/assets/e1f6399c-a465-49b6-84f2-93d0a894559f" />

Main:

<img width="690" height="620" alt="image" src="https://github.com/user-attachments/assets/09bdbf52-38e2-4cad-a7cd-5df561ed7a23" />
<img width="775" height="549" alt="image" src="https://github.com/user-attachments/assets/5690dafc-bf70-4c61-b090-391f33849937" />
<img width="819" height="521" alt="image" src="https://github.com/user-attachments/assets/167ee040-6995-42a1-84ea-97ed0bf094c8" />
<img width="800" height="528" alt="image" src="https://github.com/user-attachments/assets/7501bd68-c5d0-414b-a1b8-282b4bb8d304" />
<img width="756" height="521" alt="image" src="https://github.com/user-attachments/assets/190c7c72-a2a7-43e5-a845-2a948fef7fe7" />
<img width="796" height="470" alt="image" src="https://github.com/user-attachments/assets/15bc45b5-5f85-4705-ad28-b7c983214c31" />
