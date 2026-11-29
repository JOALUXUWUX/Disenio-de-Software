Ejercicio 3: Sistema de Alertas por Canal de Texto

Contexto del problema: Un software de monitoreo de servidores requiere enviar mensajes de alerta a los administradores a través de diferentes canales (como Consola del Sistema o Archivo de Registro) utilizando una interfaz unificada de salida.

Objetivo de aprendizaje: Utilizar el patrón Factory Method para estandarizar la creación de objetos que comparten un contrato común de comportamiento.

Requisitos funcionales:

Definir un contrato de alerta que reciba un mensaje de texto y ejecute su impresión o almacenamiento.

Crear factorías concretas encargadas de producir alertadores por consola y por archivo de forma independiente.

Restricciones técnicas:

Las clases consumidoras de las alertas deben interactuar exclusivamente con la interfaz abstracta del canal de salida.

La creación de los objetos de alerta debe resolverse exclusivamente a través de los métodos de fábrica correspondientes.

Resolucion
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en clases creadoras especializadas.

En este ejercicio se utiliza una clase abstracta CreadorAlerta, que declara el método de fábrica crearCanal(). Las factorías concretas implementan este método para producir el canal de salida correspondiente.

De esta manera, el sistema puede trabajar con diferentes canales sin depender directamente de sus implementaciones.

SISTEMA FUNCIONANDO:

<img width="524" height="258" alt="image" src="https://github.com/user-attachments/assets/1e42519c-39bb-460e-b2b9-10ce1d4dbb54" />
<img width="747" height="335" alt="image" src="https://github.com/user-attachments/assets/84c0a3b7-d8f2-4c91-99ea-21f8cde1bfa2" />

DiagramaUML:

<img width="787" height="425" alt="diagrama-uml-Sistema_de_Alertas___Factory_Method" src="https://github.com/user-attachments/assets/40024197-f87a-454e-b1bc-4642e5ce2f4a" />

Main:
<img width="677" height="608" alt="image" src="https://github.com/user-attachments/assets/c2ee4579-6d1c-431f-a3c1-2695099ae661" />
<img width="739" height="298" alt="image" src="https://github.com/user-attachments/assets/4e2e12f7-448f-4578-99da-ce13df059b05" />
<img width="784" height="564" alt="image" src="https://github.com/user-attachments/assets/2b411190-ce41-4e3b-a629-e47d12c60c3c" />
