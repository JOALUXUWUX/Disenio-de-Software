Ejercicio 2: Creador de Conexiones a Motores de Base de Datos

Contexto del problema: Un software de administración de bases de datos debe conectarse opcionalmente a diferentes motores (como SQLite o PostgreSQL) dependiendo de los parámetros configurados por el usuario, requiriendo un punto de creación unificado.

Objetivo de aprendizaje: Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.

Requisitos funcionales:

Proveer una interfaz de conexión genérica que declare métodos para ejecutar consultas de prueba.

Implementar creadores específicos para cada motor de base de datos que devuelvan su respectivo conector configurado.

Restricciones técnicas:

La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que utiliza la conexión.

Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar la conexión adecuada.

RESOLUCION
Patrón de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó Factory Method para separar la creación de las conexiones de la lógica que las utiliza.

La interfaz ConexionBD establece una operación común para ejecutar una consulta de prueba. Las clases ConexionSQLite y ConexionPostgreSQL implementan esa interfaz y representan los distintos motores.

La clase abstracta CreadorConexion define el método de fábrica crearConexion(). Sus clases concretas, CreadorSQLite y CreadorPostgreSQL, sobrescriben ese método para devolver el tipo de conexión correspondiente.

Por último, GestorBaseDatos utiliza cualquier objeto que implemente ConexionBD, sin necesitar conocer qué motor se seleccionó.

Código Clave

Sistema Funcionando:

<img width="493" height="292" alt="image" src="https://github.com/user-attachments/assets/6911352e-ccd1-4655-b604-10f84f5a2ea2" />

Main:

<img width="817" height="604" alt="image" src="https://github.com/user-attachments/assets/cd2f4d2b-cb45-4ea3-845a-989c396fbaa8" />
<img width="699" height="560" alt="image" src="https://github.com/user-attachments/assets/eed4faf0-6c7d-45b1-9953-23d0636325c7" />

ConexionBD:

<img width="544" height="124" alt="image" src="https://github.com/user-attachments/assets/b2ff518b-f0d1-4126-8dbb-37750a423a4a" />

ConexionPostgreSQL:

<img width="695" height="460" alt="image" src="https://github.com/user-attachments/assets/8e09f352-07bd-4cf0-b5dd-d8e26b220a36" />

ConexionSQLite:

<img width="665" height="404" alt="image" src="https://github.com/user-attachments/assets/df3da42e-e810-4a9f-b262-f374ccd0f37f" />

CreadorConexion:

<img width="662" height="131" alt="image" src="https://github.com/user-attachments/assets/7103915c-dbf4-407e-b0b6-8e8a01998add" />

CreadorPostgreSQL:

<img width="743" height="368" alt="image" src="https://github.com/user-attachments/assets/9bf54b6b-8942-4294-a702-242cb8eb50e3" />

CreadorSQLITE:

<img width="663" height="329" alt="image" src="https://github.com/user-attachments/assets/1f607ea6-c3dc-4089-96f9-1d4219c0f87f" />

GestorBaseDatos:

<img width="600" height="296" alt="image" src="https://github.com/user-attachments/assets/1c9ff674-6d33-4dad-a7ba-e28219659f56" />

