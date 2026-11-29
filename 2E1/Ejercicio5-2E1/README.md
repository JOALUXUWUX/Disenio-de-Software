Ejercicio 5: Administrador de Dispositivos de Hardware Únicos

Contexto del problema: En un sistema de automatización industrial, el software interactúa con un puerto serial físico único conectado a un dispositivo robótico. Dos componentes enviando comandos simultáneos al mismo puerto provocarían fallas críticas de hardware.

Objetivo de aprendizaje: Controlar el acceso seguro a recursos físicos exclusivos de un sistema mediante restricciones arquitectónicas estrictas.

Requisitos funcionales:

Simular el envío de comandos de control al dispositivo físico y la lectura de su estado operacional actual.

Permitir validar si el dispositivo se encuentra disponible antes de procesar una nueva instrucción.

Restricciones técnicas:

La clase que representa al controlador de hardware debe impedir estrictamente cualquier intento de duplicación de su instancia en memoria.

Debe garantizarse que cualquier módulo del sistema obtenga exactamente la misma referencia operativa del controlador.

RESOLUCION:
Patron de diseño: Singleton
Lenguaje de Programacion:
Explicacion de la apliacacion:
Se desarrolló la aplicación ControladorDispositivo, que simula la administración de un dispositivo robótico conectado a un puerto serial.

La clase utiliza un constructor privado para impedir que otras clases creen instancias directamente.

También implementa una clase interna estática llamada Instancia, que se encarga de crear y mantener la única instancia del controlador.

El método getInstance() permite que cualquier componente de la aplicación obtenga la misma referencia del controlador.

Para administrar el dispositivo se implementaron métodos que permiten enviar comandos, consultar el estado operacional y verificar su disponibilidad.

Los métodos utilizan synchronized para coordinar el acceso concurrente al controlador y evitar que varias operaciones modifiquen su estado simultáneamente.

Codigo Clave

Sistema Funcionando:

<img width="450" height="493" alt="image" src="https://github.com/user-attachments/assets/735ab243-4730-4248-bd23-53784caae474" /><img width="319" height="165" alt="image" src="https://github.com/user-attachments/assets/30dcfae3-de63-481c-b820-e8dd5a34c89a" />

Diagrama UML:

<img width="645" height="507" alt="diagrama-uml" src="https://github.com/user-attachments/assets/16341b0d-1f75-4bc5-979f-53f7acfb462d" />

ControladorDispositivo:

<img width="884" height="478" alt="image" src="https://github.com/user-attachments/assets/4a8e942c-a664-4ef1-a0ea-7ca26bd0a0f0" /><img width="712" height="473" alt="image" src="https://github.com/user-attachments/assets/43c8b6c7-aeb4-4e2d-9520-ffaff71aaf2a" /><img width="784" height="444" alt="image" src="https://github.com/user-attachments/assets/aeaf979a-9482-4ef2-b0c6-2c0e443bbfcd" />

Main:

<img width="791" height="489" alt="image" src="https://github.com/user-attachments/assets/84e45908-1fc1-476c-b159-02198d009e3a" />
<img width="726" height="457" alt="image" src="https://github.com/user-attachments/assets/ccbc029a-a069-40d7-9405-3b62ee3bfdb8" />


