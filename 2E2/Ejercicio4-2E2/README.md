Ejercicio 4: Administrador Único de Préstamos

Contexto del problema: Dos mostradores de una biblioteca registran préstamos desde una misma aplicación. Al utilizar administradores independientes, ambos pueden prestar el mismo ejemplar físico a socios diferentes. Se necesita centralizar el estado de los préstamos.

Objetivo de aprendizaje: Utilizar Singleton para mantener un estado compartido y aplicar reglas de negocio sobre un recurso identificado individualmente.

Requisitos funcionales:

Registrar préstamos indicando el identificador del ejemplar, el socio y la fecha.

Impedir el préstamo de un ejemplar que ya se encuentre prestado.

Registrar devoluciones para habilitar nuevamente el ejemplar.

Consultar los préstamos activos de un socio.

Restricciones técnicas:

Ambos mostradores deben utilizar la misma instancia del administrador.

Cada ejemplar físico debe tener un identificador único, aunque pertenezca al mismo título.

Las solicitudes se realizarán de forma secuencial dentro del mismo proceso.

Una devolución de un ejemplar sin préstamo activo debe rechazarse sin modificar el estado.

Se debe demostrar que un préstamo registrado desde un mostrador impide prestar el mismo ejemplar desde el otro.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
El patrón Singleton permite centralizar la administración de los préstamos mediante una única instancia compartida. Esta instancia se crea cuando se solicita por primera vez mediante el método getInstancia().

Código Clave

Sistema Funcionando:

<img width="540" height="490" alt="image" src="https://github.com/user-attachments/assets/562c5383-b188-4e8a-b70d-ee13cd2eef89" />
<img width="597" height="543" alt="image" src="https://github.com/user-attachments/assets/9f012590-86a5-4525-b9e9-15116085af01" />

DiagramaUML:

<img width="656" height="957" alt="diagrama-uml" src="https://github.com/user-attachments/assets/1c0bdf7f-f57c-4879-af3b-df14a00dcb89" />

Main:

<img width="733" height="609" alt="image" src="https://github.com/user-attachments/assets/4bcfeda0-ac7f-4520-a023-95d372ae5eb9" />
<img width="815" height="561" alt="image" src="https://github.com/user-attachments/assets/990d5261-c372-4dcb-b841-9acc323184a2" />

AdministradorPrestamos:

<img width="857" height="639" alt="image" src="https://github.com/user-attachments/assets/545f3ae7-ea2c-45b7-862c-122ab6f03751" />
<img width="892" height="556" alt="image" src="https://github.com/user-attachments/assets/5cc7fc31-dd06-452b-8f67-9ec756528bd7" />
<img width="855" height="557" alt="image" src="https://github.com/user-attachments/assets/2358222a-8285-4766-b093-9740c068d894" />

Mostrador:

<img width="837" height="605" alt="image" src="https://github.com/user-attachments/assets/c20563b7-4e0c-4863-a2ff-0c3a021cb95f" />
<img width="754" height="591" alt="image" src="https://github.com/user-attachments/assets/e02e4a83-e82c-4d8a-baf9-1c6267f38d26" />

Prestamo:
<img width="873" height="602" alt="image" src="https://github.com/user-attachments/assets/b40b84dd-98bb-4a81-998f-09ff46b546b0" />
<img width="829" height="530" alt="image" src="https://github.com/user-attachments/assets/3a3aaa2f-aef7-4180-bdd7-fe5d466c822b" />
