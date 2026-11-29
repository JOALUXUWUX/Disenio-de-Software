Ejercicio 2: Gestor de Conexiones a Base de Datos Simple

Contexto del problema: En un sistema de software tradicional, abrir y cerrar constantemente conexiones físicas a una base de datos local reduce drásticamente el rendimiento operativo. Se requiere un canal centralizado que controle el acceso al repositorio de datos.

Objetivo de aprendizaje: Aplicar el patrón Singleton para encapsular un recurso costoso y garantizar un punto único de control de acceso.

Requisitos funcionales:

Simular la apertura y el establecimiento de una única conexión física a la base de datos.
Proveer métodos para ejecutar operaciones genéricas de consulta y actualización utilizando siempre la misma conexión activa.

Restricciones técnicas:

El objeto gestor de conexiones no debe poder duplicarse ni instanciarse libremente desde diferentes módulos del código cliente.
El estado actual de la conexión debe mantenerse sincronizado a través de la única instancia existente en todo momento.

Resolucion:
Patrón de diseño: Singleton
Lenguaje de programación: Java
Resolucion de la aplicacion:
Se desarrolló una solución en Java utilizando el patrón Singleton mediante la clase GestorConexion.
La clase se encarga de administrar una conexión simulada a una base de datos, permitiendo abrirla, consultar información, realizar actualizaciones y cerrarla.

Código Clave

Sistema funcionando:

<img width="507" height="441" alt="image" src="https://github.com/user-attachments/assets/5805d584-2db9-413f-ab51-53604cdabb33" />

Diagrama UML:

<img width="528" height="490" alt="diagrama-uml" src="https://github.com/user-attachments/assets/d529159d-e20a-4d52-9bf3-4c2d87570638" />

Main:

<img width="650" height="536" alt="image" src="https://github.com/user-attachments/assets/8686a412-a261-40c3-b63b-5c0d22cc0779" />

GestorConexion:

<img width="818" height="537" alt="image" src="https://github.com/user-attachments/assets/807df17e-1bbd-4a75-9896-a093ebce30ee" />
<img width="785" height="495" alt="image" src="https://github.com/user-attachments/assets/e7d92828-6fa4-4ebb-a8f0-38465bfa3345" />
<img width="709" height="512" alt="image" src="https://github.com/user-attachments/assets/3a82ae28-be86-4b54-a8ad-02a69b43fc06" />


