Ejercicio 1: Configuración General de una Biblioteca

Contexto del problema: Una biblioteca utiliza una aplicación de escritorio para gestionar sus operaciones. Los módulos de préstamos y consultas necesitan conocer el nombre de la institución, la cantidad máxima de libros por socio y el plazo de devolución. Actualmente, cada módulo crea su propia configuración y los valores pueden quedar desactualizados.

Objetivo de aprendizaje: Implementar un Singleton básico que centralice la configuración y permita compartir una única instancia entre diferentes módulos.

Requisitos funcionales:

Consultar y modificar el nombre de la biblioteca, el máximo de libros por socio y el plazo de devolución.

Acceder a la configuración desde los módulos de préstamos y consultas.

Reflejar en ambos módulos las modificaciones realizadas.

Restricciones técnicas:

La clase de configuración debe impedir su instanciación directa desde el código cliente.

Debe proporcionar un método de acceso que retorne siempre la misma instancia.

Los atributos deben ser privados y rechazar nombres vacíos o valores numéricos menores o iguales a cero.

Se debe comprobar mediante una comparación de identidad que ambos módulos utilizan el mismo objeto.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la aplicación:
La aplicación centraliza los datos generales de la biblioteca en la clase ConfiguracionBiblioteca.

Esta clase contiene tres atributos: nombre de la biblioteca, máximo de libros por socio y plazo de devolución. Cada atributo dispone de sus respectivos métodos de consulta y modificación, incluyendo validaciones para evitar valores incorrectos.

Los módulos ModuloPrestamos y ModuloConsultas obtienen la configuración mediante getInstancia(). De esta manera, ambos trabajan sobre el mismo objeto y cualquier modificación realizada desde uno de ellos se refleja automáticamente en el otro.

La clase Main se encarga de ejecutar las pruebas y verificar que se comparte la misma instancia mediante el operador ==.

Código Clave

Sistema Funcionando:

<img width="510" height="476" alt="image" src="https://github.com/user-attachments/assets/997a3052-fb72-4f05-b84a-c7662d0aa556" />
<img width="466" height="515" alt="image" src="https://github.com/user-attachments/assets/8ddb87c7-d0d8-4f4c-a7e9-5f40e609797b" />

Main:

<img width="802" height="633" alt="image" src="https://github.com/user-attachments/assets/658b1322-4180-4f7d-b881-3708ef0fdcd1" />
<img width="608" height="214" alt="image" src="https://github.com/user-attachments/assets/bbbf6445-6662-45f7-8f08-e00c99f1a5d6" />

ConfiguracionBiblioteca:

<img width="853" height="525" alt="image" src="https://github.com/user-attachments/assets/6f0b9d9d-d92f-494d-bfa2-492a5577f7be" />
<img width="839" height="499" alt="image" src="https://github.com/user-attachments/assets/d4087405-85e4-4040-b52c-74073f702efa" />
<img width="809" height="445" alt="image" src="https://github.com/user-attachments/assets/7eaea445-e549-4131-8c32-7c322027bd72" />

ModuloConsultas:

<img width="793" height="458" alt="image" src="https://github.com/user-attachments/assets/eb0d4e35-498d-47d3-b4f7-425581cbf017" />

ModuloPrestamo:

<img width="752" height="451" alt="image" src="https://github.com/user-attachments/assets/a9dfdca8-2b8c-4125-a945-d95d12de9076" />
