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

Codigo Clave:

Sistema Funcionando:

<img width="373" height="282" alt="image" src="https://github.com/user-attachments/assets/58271b03-4097-49a8-bbde-197d5384c910" />


Diagramas UML:

<img width="467" height="422" alt="ejercicio1-2e1" src="https://github.com/user-attachments/assets/dd361ed9-e2c9-47f0-8124-b6839053e2d0" />


main:

<img width="853" height="495" alt="image" src="https://github.com/user-attachments/assets/8299acb3-ab10-4ed6-b7cd-5b5974c450a4" />

configuracion:

<img width="843" height="519" alt="image" src="https://github.com/user-attachments/assets/8d57afb4-022e-4ade-8830-5b4e76514a37" />
<img width="841" height="390" alt="image" src="https://github.com/user-attachments/assets/6d25c6eb-2751-4438-aa1e-5725b08f8150" />

propiedades:

<img width="461" height="153" alt="image" src="https://github.com/user-attachments/assets/7b4a5c6e-123a-47c2-bb8a-de84853616e0" />
