Ejercicio 9: Sistema de Monitoreo de Métricas de Rendimiento

Contexto del problema: Una plataforma requiere un colector de métricas de rendimiento (uso de recursos y contadores de operaciones) que opere de manera transversal. Este colector debe recopilar datos de diferentes interceptores de red y componentes distribuidos en la arquitectura de software.

Objetivo de aprendizaje: Combinar el patrón Singleton con estructuras de agregación de datos y manejo eficiente de memoria bajo alta carga operativa.

Requisitos funcionales:

Registrar incrementos de contadores de rendimiento y tiempos de latencia desde cualquier punto de la aplicación.

Proveer un método de exportación que devuelva un resumen consolidado de todas las métricas acumuladas hasta el momento.

Restricciones técnicas:

El Singleton debe gestionar la sincronización de hilos de forma optimizada, evitando bloqueos excesivos globales.

La clase debe prevenir la pérdida de datos o desbordamiento de memoria mediante una estrategia interna de control de capacidad o limpieza de métricas cuando alcancen un umbral determinado.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la aplicación:
e creó la clase ColectorMetricas, responsable de administrar todas las métricas del sistema.

Esta clase implementa Singleton mediante el idioma Holder, utilizando un constructor privado y una clase interna estática que inicializa la instancia única.

Para almacenar los datos se utilizan estructuras concurrentes. Los contadores y las latencias acumuladas se administran mediante mapas que contienen objetos LongAdder.

Por otro lado, las mediciones individuales de latencia se almacenan en una cola con una capacidad máxima de 1000 registros. Cuando se supera ese límite, se eliminan las mediciones más antiguas para conservar las más recientes.

Finalmente, el método exportarResumen() genera un resumen con los contadores registrados, los promedios de latencia y la cantidad de mediciones conservadas.

Código Clave

Sistema Funcionando:

<img width="580" height="567" alt="image" src="https://github.com/user-attachments/assets/08341ee2-0c2a-416f-9867-1eabe381871e" />
<img width="533" height="528" alt="image" src="https://github.com/user-attachments/assets/a1da83da-6e53-450b-a65a-84a9186adedb" />
<img width="443" height="398" alt="image" src="https://github.com/user-attachments/assets/e4f9da19-b4c0-4c3c-b34e-13a0ee6ffb35" />

DiagramaUML:

<img width="914" height="753" alt="diagrama-uml" src="https://github.com/user-attachments/assets/3542ded8-bd7c-4776-ba59-e84031b521c0" />

Main:

<img width="711" height="597" alt="image" src="https://github.com/user-attachments/assets/0f3295f6-dbb5-4581-a3b1-3be5ffa23542" />
<img width="607" height="560" alt="image" src="https://github.com/user-attachments/assets/edac3190-4512-4ead-9318-37c53ecc6440" />

ColectorMetricas:

<img width="790" height="608" alt="image" src="https://github.com/user-attachments/assets/6180bef1-c8a7-4bb7-a774-ded194a79c64" />
<img width="791" height="588" alt="image" src="https://github.com/user-attachments/assets/ef791e73-806b-47fd-92c8-c14ba3aa2abe" />
<img width="794" height="526" alt="image" src="https://github.com/user-attachments/assets/19a9bd1e-b7d1-404f-9e94-851bcd46faa3" />
<img width="798" height="488" alt="image" src="https://github.com/user-attachments/assets/ca0e62a2-554e-467e-9bc3-6df1d01d932e" />
<img width="751" height="522" alt="image" src="https://github.com/user-attachments/assets/3ebb3fb0-f7cf-47d3-ada3-4854046a7584" />
<img width="802" height="493" alt="image" src="https://github.com/user-attachments/assets/178230d5-34b1-4d28-b97e-89831222800c" />

InterceptorRed:

<img width="761" height="589" alt="image" src="https://github.com/user-attachments/assets/394570e0-d0f4-4549-bb01-b9db940ccc20" />
<img width="773" height="392" alt="image" src="https://github.com/user-attachments/assets/33f0dabc-72c3-4306-bf1b-d3bec7b0bd5e" />

MonitoreoOperaciones:

<img width="691" height="656" alt="image" src="https://github.com/user-attachments/assets/4442eb3a-61e2-4008-b15b-1188db534576" />
