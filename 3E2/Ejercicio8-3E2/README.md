Ejercicio 8: Refactorización de Código Condicional hacia Factory Method

Contexto del problema: Una aplicación heredada contiene múltiples estructuras condicionales anidadas distribuidas en todo el código fuente para instanciar manualmente diferentes tipos de importadores de datos (CSV, XML, JSON), haciendo el sistema rígido y difícil de mantener.

Objetivo de aprendizaje: Refactorizar un diseño acoplado basado en estructuras condicionales rígidas hacia un patrón Factory Method basado en polimorfismo e inversión de control.

Requisitos funcionales:

Eliminar las estructuras condicionales de instanciación directa en la lógica de procesamiento principal.

Proveer una jerarquía de clases creadoras que resuelvan la selección y construcción del importador adecuado de forma transparente.

Restricciones técnicas:

Las clases consumidoras de los servicios de importación deben recibir las factorías o los productos mediante interfaces limpias, sin conocer los nombres de las clases concretas.

La solución debe cumplir estrictamente con el principio de responsabilidad única separando la lógica de selección de la lógica de lectura de datos.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Factory Method permite delegar la creación de objetos en clases creadoras especializadas, evitando que el código principal dependa directamente de las implementaciones concretas.

En este proyecto se utiliza una interfaz Importador, que define el comportamiento común de todos los importadores.

Los creadores concretos implementan el método de fábrica y devuelven el importador correspondiente al formato seleccionado.

Código Clave

SISTEMA FUNCIONANDO:

<img width="742" height="534" alt="image" src="https://github.com/user-attachments/assets/23987cbe-38d4-4246-8f57-068ada8b4350" />

DiagramaUML:

<img width="1261" height="710" alt="DIAGRAMA-uml-Ejercicio_8___Sistema_de_Importacion_de_Datos" src="https://github.com/user-attachments/assets/af438d8e-8b8e-4402-bbdc-6937c8849c37" />

Main:

<img width="747" height="543" alt="image" src="https://github.com/user-attachments/assets/09121576-6b83-4389-8c12-c1f95f189d66" />
<img width="727" height="523" alt="image" src="https://github.com/user-attachments/assets/1851c9c8-eb87-4909-b0ad-61098fda0aa2" />
<img width="730" height="474" alt="image" src="https://github.com/user-attachments/assets/303b2945-ed69-470a-bcb3-5a4d4dfe5cfd" />
