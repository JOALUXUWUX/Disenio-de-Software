Ejercicio 7: Generador Central de Números de Atención

Contexto del problema: La recepción de un hospital dispone de tres terminales que entregan números para trámites administrativos. Cada terminal utiliza un contador independiente, por lo que se generan números repetidos y se producen confusiones en la atención.

Objetivo de aprendizaje: Mantener un contador único mediante Singleton y compartirlo entre diferentes componentes.

Requisitos funcionales:

Generar números de atención consecutivos a partir de uno.

Registrar desde qué terminal se solicitó cada número.

Consultar el último número emitido sin incrementar el contador.

Mostrar el historial de números entregados.

Restricciones técnicas:

El contador debe pertenecer a una única instancia Singleton.

Las terminales no deben poder modificar directamente el contador.

Las tres terminales deben ejecutarse en el mismo proceso y solicitar números de forma secuencial.

Se deben simular al menos veinte solicitudes alternadas sin generar números repetidos.

RESOLUCION:
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton Lazy, que garantiza que exista una única instancia de GeneradorNumeros, creada cuando se solicita por primera vez.

Las tres terminales utilizan esa instancia para solicitar nuevos números, evitando que cada una mantenga un contador independiente.

Código Clave

Sistema Funcionando:

<img width="372" height="571" alt="image" src="https://github.com/user-attachments/assets/50910c3b-a6a2-497b-842c-17aa08ba55e8" />
<img width="444" height="534" alt="image" src="https://github.com/user-attachments/assets/72798baf-89af-4c31-a867-1cc44e360746" />
<img width="405" height="132" alt="image" src="https://github.com/user-attachments/assets/e996dfc4-7436-4020-a366-e04d22dd443f" />

Main:

<img width="708" height="610" alt="image" src="https://github.com/user-attachments/assets/fd3825b6-35c2-4036-9bbb-d45a3fe14ba2" />

GeneradorNumeros:

<img width="687" height="633" alt="image" src="https://github.com/user-attachments/assets/9398f4e1-e7e8-43c2-94e1-678c88feade6" />
<img width="699" height="528" alt="image" src="https://github.com/user-attachments/assets/98fd4010-d3dd-4de4-a7c7-a1173e18c25b" />

RegistroAtencion:

<img width="592" height="614" alt="image" src="https://github.com/user-attachments/assets/b3d6c942-bf94-41db-b524-1121597030bf" />
<img width="695" height="247" alt="image" src="https://github.com/user-attachments/assets/8df35899-cfe4-4743-a064-6fa7cf302d65" />

TerminalAtencion:

<img width="668" height="482" alt="image" src="https://github.com/user-attachments/assets/07c06f52-a23b-4c92-8582-f2451e8b69c6" />
