Ejercicio 3: Registro Automático de Auditoría por Consola

Contexto del problema: Un sistema de gestión empresarial requiere que cualquier operación crítica realizada sobre los registros de empleados (como alta, baja o modificación de datos) sea informada de manera automática a un módulo de auditoría en consola y a un sistema de bitácora en archivo sin acoplar la lógica de negocio principal.

Objetivo de aprendizaje: Utilizar el patrón Observer para canalizar eventos de negocio hacia múltiples receptores independientes de manera ordenada.

Requisitos funcionales:

Disparar un evento de auditoría cada vez que un empleado sea modificado en el sistema central.

Enviar el mensaje de auditoría de manera simultánea al módulo de consola y al módulo de archivos registrados como oyentes.

Restricciones técnicas:

La lógica de negocio del empleado no debe contener llamadas directas a las clases de escritura en archivo o consola.

La suscripción y desuscripción de los auditores debe poder realizarse dinámicamente durante la ejecución del programa.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Observer mediante una interfaz de sujeto y una interfaz de observador. El sistema de empleados actúa como sujeto concreto, mientras que los auditores de consola y archivo funcionan como observadores concretos.

Cuando se realiza una operación sobre un empleado, SistemaEmpleados genera un objeto EventoAuditoria con la información de la operación y su fecha y hora. Luego notifica a los observadores registrados.

De esta manera, el sistema de empleados no necesita conocer cómo se muestran o almacenan los eventos.

Código Clave

Sistema Funcionando:

<img width="1184" height="515" alt="image" src="https://github.com/user-attachments/assets/33fa7e51-d030-4038-867d-6d572d2cffe3" />
<img width="1031" height="331" alt="image" src="https://github.com/user-attachments/assets/acbe0bfa-b2bc-45dc-97c1-95ad97d8e812" />

DIAGRAMAUML:

<img width="998" height="1190" alt="diagrama-uml-Ejercicio_3___Registro_Automático_de_Auditoría" src="https://github.com/user-attachments/assets/a7cd6ee3-df60-42cb-a8a8-2f26c49fde79" />

MAIN:

<img width="823" height="599" alt="image" src="https://github.com/user-attachments/assets/03e78ab9-eca3-489c-8101-cee1232c88af" />
<img width="790" height="547" alt="image" src="https://github.com/user-attachments/assets/67300c1b-25c0-4a88-bdde-e4bcad3ca8c8" />
