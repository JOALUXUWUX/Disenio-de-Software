Ejercicio 3: Registro de Eventos (Logger) Básico

Contexto del problema: Toda aplicación requiere registrar eventos, advertencias y errores en un archivo de texto centralizado. Si cada clase abriera su propio flujo de escritura hacia el mismo archivo de forma independiente, se producirían bloqueos de concurrencia y corrupción de datos.

Objetivo de aprendizaje: Utilizar el patrón Singleton para canalizar la escritura concurrente hacia un recurso de salida compartido de manera ordenada.

Requisitos funcionales:

Ofrecer métodos públicos para registrar mensajes indicando su nivel de severidad (INFO, WARNING, ERROR).

Consignar cada mensaje añadiendo una marca de tiempo automática antes de volcarlo al almacenamiento o consola.

Restricciones técnicas:

El mecanismo de escritura debe ser gestionado exclusivamente por una clase con control estricto de su ciclo de vida único.

El cliente debe invocar la función de registro mediante una interfaz estática o referencia única sin instanciar la clase de manera directa.

RESOLCION:
Patrón de diseño: Singleton
Lenguaje de programación: JAVA
Explicación de la aplicacion:
Se desarrolló la aplicación RegistroEventos, que permite almacenar eventos, advertencias y errores en un archivo llamado eventos.log.

La clase RegistroEventos utiliza un constructor privado para impedir que otras clases creen instancias directamente. Además, implementa una clase interna estática llamada Instancia, que se encarga de crear y mantener la única instancia del registrador.

El método getInstance() permite acceder a esa instancia desde cualquier parte de la aplicación.

Para registrar los mensajes se utiliza el método registrar(), que recibe el nivel de severidad y el contenido del mensaje. Antes de guardarlo, agrega automáticamente la fecha y hora.

Las escrituras se realizan mediante el método synchronized, evitando que varias operaciones modifiquen el archivo simultáneamente.

Código Clave:

Sistema Funcionando:

<img width="635" height="214" alt="image" src="https://github.com/user-attachments/assets/8fa15954-bfc4-4348-bbdc-7236f2655572" />

Diagrama UML:

<img width="549" height="507" alt="diagrama-uml" src="https://github.com/user-attachments/assets/c61959b3-e658-466f-bc9e-177c5ace34cb" />

Main:

<img width="788" height="445" alt="image" src="https://github.com/user-attachments/assets/d60d2c23-299a-4178-9e10-f86269dfabc2" />

RegistroEventos:

<img width="828" height="503" alt="image" src="https://github.com/user-attachments/assets/94a2dc8e-57a1-497e-8172-3e101b84b0fa" />
<img width="838" height="456" alt="image" src="https://github.com/user-attachments/assets/339e6bbf-e638-48de-86d3-b9c9579d6f29" />
<img width="834" height="376" alt="image" src="https://github.com/user-attachments/assets/b7ab8a79-b698-4789-b951-3662d38ff1a5" />
