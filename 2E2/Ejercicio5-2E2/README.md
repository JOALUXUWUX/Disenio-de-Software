Ejercicio 5: Gestor Concurrente de Reservas de una Sala de Lectura

Contexto del problema: Una biblioteca tiene una sala de lectura con diez lugares. Varios puestos de atención, simulados mediante hilos, reciben solicitudes al mismo tiempo. Si cada puesto controla su propia disponibilidad, se aceptan más reservas que lugares existentes.

Objetivo de aprendizaje: Implementar un Singleton seguro ante concurrencia y proteger las operaciones sobre cupos compartidos.

Requisitos funcionales:

Administrar diez lugares para una misma franja horaria.

Registrar reservas mediante un identificador de socio.

Rechazar reservas duplicadas o solicitudes cuando no queden lugares.

Cancelar reservas y recuperar el lugar correspondiente.

Consultar las reservas activas y los lugares disponibles.

Restricciones técnicas:

La creación de la instancia Singleton debe ser segura ante solicitudes concurrentes.

La comprobación de disponibilidad y el registro de la reserva deben constituir una operación atómica.

Se deben simular al menos treinta solicitudes concurrentes de socios diferentes.

Las reservas activas nunca deben superar diez y la disponibilidad nunca debe ser negativa.

Cancelar una reserva inexistente no debe aumentar los lugares disponibles.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton utilizando la técnica Initialization-on-demand holder, que permite inicializar la instancia de manera diferida y segura ante concurrencia.

Además, se utilizaron métodos sincronizados mediante synchronized para proteger las operaciones que modifican o consultan las reservas.

Código Clave

Sistema Funcionando:

<img width="580" height="462" alt="image" src="https://github.com/user-attachments/assets/d1a21378-312e-4709-9c51-2302c6f3c4b8" />
<img width="666" height="442" alt="image" src="https://github.com/user-attachments/assets/82101c7b-5899-42ac-b9de-c6ec89110d61" />
<img width="466" height="439" alt="image" src="https://github.com/user-attachments/assets/99c2964f-105d-4794-8dbd-f0371008e3a0" />
<img width="505" height="534" alt="image" src="https://github.com/user-attachments/assets/f3ff7c21-d816-4d69-902b-72000ca75825" />

DiagramaUML:

<img width="944" height="941" alt="diagrama-uml" src="https://github.com/user-attachments/assets/b66c5b23-c8a7-4d3a-a4b9-007f884c40f8" />

MAIN:

<img width="703" height="489" alt="image" src="https://github.com/user-attachments/assets/b30636f7-e51f-4943-8e80-ed725d833fe9" />
<img width="748" height="572" alt="image" src="https://github.com/user-attachments/assets/8c3f8f87-3cd2-47b0-81cf-61b76d0bdfcc" />
<img width="671" height="569" alt="image" src="https://github.com/user-attachments/assets/debb7da3-5866-4f15-a129-d98b0bfa9174" />

GestorReservas:

<img width="772" height="610" alt="image" src="https://github.com/user-attachments/assets/a88abab4-a2f3-4971-8c01-51f5aee3b14c" />
<img width="789" height="573" alt="image" src="https://github.com/user-attachments/assets/de32bc03-b7ed-4f23-8bba-45bb51109274" />
<img width="775" height="574" alt="image" src="https://github.com/user-attachments/assets/0a73e165-7ff9-41a2-bc1d-5c6400c5a293" />
<img width="777" height="207" alt="image" src="https://github.com/user-attachments/assets/730f7554-512a-451b-be6d-a8f212300f4e" />

PuestoAtencion:

<img width="642" height="584" alt="image" src="https://github.com/user-attachments/assets/a46ffd92-588f-4897-aea3-d865bac64b15" />

Reservas:

<img width="756" height="602" alt="image" src="https://github.com/user-attachments/assets/05f44242-7231-437a-b0b4-59bf56b12252" />
