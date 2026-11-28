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

Sistema Funcionando:
<img width="373" height="282" alt="image" src="https://github.com/user-attachments/assets/1db0e5a2-a2f9-40c0-9557-1b1acf079e7f" />

Diagramas UML:
<img width="467" height="422" alt="ejercicio1-2e1" src="https://github.com/user-attachments/assets/f44cf881-1445-4a36-8370-68169c9d5d0f" />

Codigo Clave:
main:<img width="853" height="495" alt="image" src="https://github.com/user-attachments/assets/696c4604-495f-475c-977e-02949875e6da" />
configuracion:<img width="843" height="519" alt="image" src="https://github.com/user-attachments/assets/c36b263d-bab1-4f12-a173-5aaf6bae731e" />
<img width="841" height="390" alt="image" src="https://github.com/user-attachments/assets/816fca43-93ef-4b36-8ea9-ef7440e214bc" />
propiedades:<img width="461" height="153" alt="image" src="https://github.com/user-attachments/assets/aa77fbfa-4f23-4a8b-ae2f-df5b18a41879" />
