Ejercicio 10: Contenedor de Estado Global y Auditoría de Seguridad

Contexto del problema: En una aplicación de alta seguridad, todas las acciones críticas realizadas por operadores (como transferencias o modificaciones de privilegios) deben pasar por un auditor central de seguridad que registre la traza inmutable de auditoría con identificadores de sesión y marcas temporales.

Objetivo de aprendizaje: Diseñar un Singleton robusto de grado empresarial que combine seguridad contra alteraciones, consistencia de estado y trazabilidad estricta.

Requisitos funcionales:

Registrar eventos de auditoría asegurando que guarden un orden cronológico estricto e inalterable.

Permitir la validación de la cantidad total de registros almacenados y la consulta de la traza completa de eventos.

Restricciones técnicas:

La implementación del Singleton debe ser resistente a intentos de duplicación mediante mecanismos avanzados de protección de instancias.

La gestión interna del estado de auditoría debe ser totalmente segura ante entornos de ejecución multihilo avanzados.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la aplicación:
La aplicación implementa un auditor centralizado que recibe y almacena los eventos generados por diferentes operadores.

La clase AuditorSeguridad concentra todas las operaciones de auditoría. Para garantizar la consistencia de los registros cuando varios hilos trabajan simultáneamente, utiliza un ReentrantLock, que permite controlar el acceso a la lista de eventos.

Cada evento recibe un identificador secuencial mediante AtomicLong y una marca temporal obtenida con Instant.now().

Los eventos se representan mediante la clase EventoAuditoria, cuyos atributos son privados y finales, evitando que sus datos puedan modificarse después de su creación.

La consulta de la traza completa devuelve una copia inmutable mediante List.copyOf(), evitando que otras partes del programa puedan modificar directamente los registros almacenados.

Finalmente, la clase Operador implementa Runnable y permite simular diferentes usuarios realizando acciones en paralelo.

Código Clave:

Sistema Funcionando:

<img width="528" height="482" alt="image" src="https://github.com/user-attachments/assets/7179ae2f-5c59-48b7-9553-d0180bb54279" />
<img width="1124" height="495" alt="image" src="https://github.com/user-attachments/assets/647674e9-56fa-4733-985c-864e51da8906" />

DiagramaUML:

<img width="896" height="1018" alt="diagrama-uml" src="https://github.com/user-attachments/assets/04cc366e-302e-43ee-856c-de31d631fca4" />

Main:

<img width="729" height="626" alt="image" src="https://github.com/user-attachments/assets/826de479-4f1f-499c-a5e7-ce2c04303599" />
<img width="627" height="505" alt="image" src="https://github.com/user-attachments/assets/b6317bd3-e515-4676-825d-6e4dbe6737ac" />
<img width="668" height="283" alt="image" src="https://github.com/user-attachments/assets/96bdc53e-6c0a-4036-88c2-802bf84dcb9b" />

AuditorSeguridad:

<img width="807" height="536" alt="image" src="https://github.com/user-attachments/assets/b26a467f-d7ab-4e54-b735-795c0ad6fd96" />
<img width="836" height="445" alt="image" src="https://github.com/user-attachments/assets/a0c709ed-05db-424f-8f7b-556269ad7128" />
<img width="820" height="581" alt="image" src="https://github.com/user-attachments/assets/ba198995-178f-41d6-8722-032c67450d14" />
<img width="740" height="403" alt="image" src="https://github.com/user-attachments/assets/4504adfa-769e-4e3c-8f58-9ccd14ce67e3" />

EventoAuditoria:

<img width="795" height="589" alt="image" src="https://github.com/user-attachments/assets/50ad96dc-259d-4fe6-bcb6-eb887cc10b13" />
<img width="766" height="587" alt="image" src="https://github.com/user-attachments/assets/ead330c0-b8f3-4f08-b3ef-fb6d49f66ae2" />

Operador:

<img width="610" height="604" alt="image" src="https://github.com/user-attachments/assets/7cfe0c65-21f6-43a0-9ca9-fd9d24abee5f" />
<img width="733" height="458" alt="image" src="https://github.com/user-attachments/assets/fc8c9a0c-3284-44d2-9346-2b7db150c5c5" />
