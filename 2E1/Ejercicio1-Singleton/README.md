Ejercicio 1: Configuración Inicial de la Aplicación

Contexto del problema: Una aplicación modular necesita cargar propiedades de configuración desde un archivo maestro al inicio de su ejecución. Si diferentes componentes crearan sus propias instancias del lector de configuración, se desperdiciarían recursos de E/S y se podrían generar valores inconsistentes en memoria.

Objetivo de aprendizaje: Comprender cómo restringir la instanciación de una clase a una única copia global accesible para toda la aplicación.

Requisitos funcionales:
Permitir cargar parámetros de configuración clave-valor una sola vez al arrancar el sistema.
Proveer un mecanismo de consulta global para que cualquier parte de la aplicación pueda leer un parámetro a partir de su clave.

Restricciones técnicas:
La clase debe poseer un constructor privado para impedir la creación de objetos mediante el operador de instanciación estándar.
Debe incluir un método estático de acceso público que devuelva siempre la misma referencia única al objeto de configuración.

Resolucion:

Patron de diseño: Singleton
Lenguaje de Programacion: Java
Resolucion de la aplicacion:
Se desarrolló una solución en Java utilizando el patrón Singleton mediante la clase Configuracion.

La clase se encarga de cargar los parámetros almacenados en el archivo config.properties y permitir su consulta desde otras clases.

Para implementar el patrón se utilizaron los siguientes elementos:

Atributo estático privado: almacena la única instancia de la clase.
Constructor privado: impide crear objetos directamente desde otras clases.
Método getInstance(): permite obtener la instancia única.
Método obtenerParametro(): permite consultar los valores almacenados utilizando una clave.

La clase Main realiza las consultas y comprueba que dos variables obtengan la misma instancia.

Sistema Funcionando:<img width="373" height="282" alt="image" src="https://github.com/user-attachments/assets/4bd56899-2413-46ae-ad8d-84ef9fb8318f" />


Diagramas UML:<img width="430" height="581" alt="image" src="https://github.com/user-attachments/assets/60ebb38b-2022-4fc1-8127-35b10fb9dac4" />
<img width="467" height="422" alt="ejercicio1-2e1" src="https://github.com/user-attachments/assets/8fe7d5d8-9b63-41e1-a78b-0558bcff29c4" />


Codigo Clave:
main:<img width="853" height="495" alt="image" src="https://github.com/user-attachments/assets/4d852390-7215-4a41-b3a9-616613b9f65c" />
configuracion:<img width="843" height="519" alt="image" src="https://github.com/user-attachments/assets/6f9d9f98-bf2a-4115-a2f0-429109d7a5f9" />
<img width="841" height="390" alt="image" src="https://github.com/user-attachments/assets/31963088-79a2-4990-8613-e2da0337c75a" />

propiedades:<img width="461" height="153" alt="image" src="https://github.com/user-attachments/assets/8f42425f-e4c3-46fe-b7bc-38e87e8ed08a" />

