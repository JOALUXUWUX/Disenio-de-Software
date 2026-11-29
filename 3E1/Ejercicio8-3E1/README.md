Ejercicio 8: Refactorización de Código Acoplado hacia Factory Method

Contexto del problema: Una aplicación heredada contiene múltiples bloques condicionales anidados distribuidos en todo el código fuente para instanciar manualmente diferentes tipos de comprensores de archivos (ZIP, TAR, GZ), haciendo el sistema rígido y difícil de mantener.

Objetivo de aprendizaje: Refactorizar un diseño acoplado basado en estructuras condicionales rígidas hacia un patrón Factory Method basado en polimorfismo e inversión de control.

Requisitos funcionales:

Eliminar las estructuras condicionales de instanciación directa en la lógica de negocio principal.

Proveer una jerarquía de clases creadoras que resuelvan la selección y construcción del comprensor adecuado de forma transparente.

Restricciones técnicas:

Las clases consumidoras de los servicios de compresión deben recibir las factorías o los productos mediante interfaces limpias, sin conocer los nombres de las clases concretas.

La solución debe cumplir estrictamente con el principio de responsabilidad única separando la lógica de selección de la lógica de compresión.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Factory Method, que permite delegar la creación de objetos en clases creadoras especializadas.

La solución utiliza una interfaz común para los compresores y una clase creadora abstracta que define el método de fabricación. Cada formato cuenta con su propia clase creadora y su correspondiente implementación de compresión.

Código Clave

SISTEMA FUNCIONANDO:

<img width="369" height="332" alt="image" src="https://github.com/user-attachments/assets/8a047839-b3f0-4715-8f23-ac57783e59f3" />

DiagramaUML:

<img width="986" height="743" alt="DIAGRAMA-UML-Ejercicio_8___Gestor_de_Compresión_de_Archivos" src="https://github.com/user-attachments/assets/248c9ce7-8c8f-406b-9366-467dbb62862a" />

Main:

<img width="698" height="566" alt="image" src="https://github.com/user-attachments/assets/3bd7fb78-cad8-400e-b98f-de3b02719385" />
<img width="757" height="562" alt="image" src="https://github.com/user-attachments/assets/165db120-cb2e-42d1-aa04-e93f7247c546" />

Compresor:

<img width="636" height="128" alt="image" src="https://github.com/user-attachments/assets/701168d3-24b3-4cd5-89c4-0757adb8b00f" />

CompresorGZ:

<img width="713" height="235" alt="image" src="https://github.com/user-attachments/assets/d4497b9a-397d-4bcb-b49f-8a38d778b783" />

CompresorTAR:

<img width="726" height="224" alt="image" src="https://github.com/user-attachments/assets/08c652e0-71f6-491d-8ab6-0cd4599d99d5" />

CompresorZIP:

<img width="666" height="225" alt="image" src="https://github.com/user-attachments/assets/2c019037-0d84-4dca-baf5-bf6b41346a38" />

CreadorCompresor:

<img width="715" height="238" alt="image" src="https://github.com/user-attachments/assets/d5a986a2-1234-4d44-8d1e-7a0bad5f70d1" />

CreadorGZ:

<img width="607" height="183" alt="image" src="https://github.com/user-attachments/assets/7b94afa2-4e65-4d5e-ae2d-8cd9fcf0f673" />

CreadorTAR:

<img width="582" height="186" alt="image" src="https://github.com/user-attachments/assets/cd69f45f-2cec-4696-b454-3a6284a09ce8" />

CreadorZIP:

<img width="645" height="190" alt="image" src="https://github.com/user-attachments/assets/c242ecea-f756-4394-a96e-65072ec23713" />

SelectorCompresor:

<img width="807" height="357" alt="image" src="https://github.com/user-attachments/assets/c93f6cdd-5bf6-46ac-a13d-bc8e8543da21" />

ServicioCompresor:

<img width="636" height="293" alt="image" src="https://github.com/user-attachments/assets/3ff5f049-f4c3-46ae-908d-29362b7d327a" />
