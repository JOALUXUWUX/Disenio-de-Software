Ejercicio 4: Servicio de Caché en Memoria

Contexto del problema: Una plataforma web necesita almacenar perfiles de usuario consultados frecuentemente en una estructura de caché en memoria para evitar consultas repetitivas al servidor principal. La memoria disponible es limitada, por lo que toda la aplicación debe compartir un único repositorio de caché sincronizado.

Objetivo de aprendizaje: Diseñar un Singleton funcional que gestione un estado interno dinámico accesible de forma transversal.

Requisitos funcionales:

Permitir almacenar, recuperar y eliminar elementos de la caché en memoria mediante claves únicas.

Incluir un mecanismo interno de validación para verificar la existencia de claves y actualizar datos almacenados.

Restricciones técnicas:

La estructura de datos interna que almacena la caché debe estar encapsulada dentro de la clase Singleton y protegida contra modificaciones externas no autorizadas.

La implementación debe asegurar que la inicialización de la caché ocurra de forma diferida solo cuando se solicite por primera vez.

RESOLUCION
Patrón de diseño: Singleton
Lenguaje de Programación: Java
Explicación de la aplicacion:
Se desarrolló la aplicación CacheUsuarios, que permite administrar perfiles de usuarios almacenados temporalmente en memoria.

Para almacenar los datos se utilizó una estructura HashMap, que relaciona una clave única con los datos correspondientes a cada usuario.

La clase CacheUsuarios posee un constructor privado que impide crear instancias desde otras clases. También utiliza una clase interna estática llamada Instancia, que permite implementar la inicialización diferida mediante el patrón Singleton.

El método getInstance() proporciona acceso a la única instancia de la caché. Esta se crea recién cuando se solicita por primera vez.

Además, los métodos que trabajan con la caché utilizan synchronized para evitar conflictos cuando varias operaciones intentan acceder simultáneamente a los datos.

Código Clave:

Sistema Funcionando:

<img width="478" height="469" alt="image" src="https://github.com/user-attachments/assets/30dbcfc6-1b0c-41fa-ab95-e8ba27da7b12" />
<img width="378" height="260" alt="image" src="https://github.com/user-attachments/assets/f0ad3a09-586b-4b19-8197-38b5c675f72e" />

Diagrama UML:

<img width="623" height="525" alt="diagrama-uml" src="https://github.com/user-attachments/assets/4e12cee0-4503-4512-b205-00e1ef86281b" />

CacheUsuarios:

<img width="817" height="544" alt="image" src="https://github.com/user-attachments/assets/e69e0a55-ce0c-4072-a48a-66216176a755" /><img width="819" height="514" alt="image" src="https://github.com/user-attachments/assets/bd4e3da9-84eb-4720-ad9b-eee82796223b" /><img width="822" height="479" alt="image" src="https://github.com/user-attachments/assets/d88c89e2-ec90-438c-ab7a-658b0b80cb13" /><img width="830" height="392" alt="image" src="https://github.com/user-attachments/assets/b0b99c16-e97f-4af8-820d-258d731862d2" />

Main:

<img width="747" height="511" alt="image" src="https://github.com/user-attachments/assets/84e1810f-260d-4e5b-aee5-79e1fa04975d" />
<img width="774" height="470" alt="image" src="https://github.com/user-attachments/assets/656bdb44-451a-46ee-a4e1-a869abc18a8b" />



