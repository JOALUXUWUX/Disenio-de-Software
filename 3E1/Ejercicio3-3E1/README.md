Ejercicio 3: Sistema de Notificaciones Multiplataforma Básico

Contexto del problema: Una plataforma de servicios requiere enviar alertas a sus usuarios a través de diferentes canales (como Correo Electrónico y Mensajes de Texto SMS) utilizando una interfaz unificada de envío.

Objetivo de aprendizaje: Utilizar el patrón Factory Method para estandarizar la creación de objetos que comparten un contrato común de comportamiento.

Requisitos funcionales:

Definir un contrato de notificación que reciba un mensaje de texto y ejecute su envío simulado.

Crear factorías concretas encargadas de producir notificadores por correo y por SMS de forma independiente.

Restricciones técnicas:

Las clases consumidoras de las notificaciones deben interactuar exclusivamente con la interfaz abstracta del canal de envío.

La creación de los objetos de notificación debe resolverse exclusivamente a través de los métodos de fábrica correspondientes.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Factory Method para separar la creación de los objetos de notificación de la lógica encargada de utilizarlos.

La interfaz Notificacion define el método enviar(String mensaje), que establece el comportamiento común de todos los canales.

Las clases NotificacionEmail y NotificacionSMS implementan dicha interfaz y representan los distintos medios de comunicación.

La clase abstracta CreadorNotificacion declara el método de fábrica crearNotificacion(). Sus clases concretas, CreadorEmail y CreadorSMS, sobrescriben ese método para crear el notificador correspondiente.

Por último, ServicioNotificaciones recibe un objeto de tipo Notificacion y se encarga de utilizarlo para enviar el mensaje, sin conocer su implementación concreta.

Código Clave

Sistema Funcionando:

<img width="308" height="299" alt="image" src="https://github.com/user-attachments/assets/27ea4e47-c658-4ab7-8c5e-21a9aeb91ae0" />

DiagramaUML:

<img width="766" height="584" alt="diagrama-uml-Ejercicio_3___Sistema_de_Notificaciones" src="https://github.com/user-attachments/assets/a203653b-ce0c-432f-820f-03756b0ac5d9" />

MAIN:

<img width="643" height="601" alt="image" src="https://github.com/user-attachments/assets/b2d6cdd0-d84b-43c4-a855-fe58b17ada09" />
<img width="791" height="507" alt="image" src="https://github.com/user-attachments/assets/4f20b4a2-b762-4c89-a269-e26c460bc11e" />

CreadorEmail:

<img width="677" height="205" alt="image" src="https://github.com/user-attachments/assets/a51ca146-f955-4c99-8fd1-eaf814c5a390" />

CreadorNotificacion:

<img width="716" height="138" alt="image" src="https://github.com/user-attachments/assets/f23411e2-039a-43a1-b144-522c3e3cf22a" />

CreadorSMS:

<img width="591" height="188" alt="image" src="https://github.com/user-attachments/assets/a7a8b66f-62ee-4528-afff-ff8f03908a5a" />

Notificacion:

<img width="548" height="144" alt="image" src="https://github.com/user-attachments/assets/1e414c7c-7d64-48c8-8f05-04ccc386c589" />

NotificacionEmail:

<img width="634" height="235" alt="image" src="https://github.com/user-attachments/assets/d6068c58-b155-43d3-a703-a94bcf87fb6d" />

NotificacionSMS:

<img width="623" height="240" alt="image" src="https://github.com/user-attachments/assets/b3a56208-5b97-42b4-b40b-f3cc0bf5fd19" />

ServicioNotificaciones:

<img width="672" height="311" alt="image" src="https://github.com/user-attachments/assets/c493e33e-98d0-4632-a6ed-60e9e860a7cd" />
