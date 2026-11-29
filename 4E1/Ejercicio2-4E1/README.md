Ejercicio 2: Sincronizador de Interfaz para Reproductor Multimedia

Contexto del problema: Una aplicación de música muestra el estado de reproducción actual en tres vistas distintas: una barra inferior de control, una ventana flotante de miniatura y un widget en la pantalla principal. Al cambiar de canción o pausar el audio, todas las vistas deben reflejar el cambio al instante.

Objetivo de aprendizaje: Aplicar el patrón Observer para desacoplar el estado central de un componente multimedia de sus múltiples representaciones visuales en pantalla.

Requisitos funcionales:

Permitir cambiar el estado de reproducción (reproduciendo, pausado, detenido) y el título de la canción actual.

Actualizar de manera automática y simultánea a todos los componentes de la interfaz suscritos cuando el estado del reproductor cambie.

Restricciones técnicas:

Las vistas visuales no deben realizar consultas periódicas (polling) al reproductor, sino reaccionar pasivamente a las notificaciones emitidas.

El motor de reproducción debe encapsular la lógica de gestión de la lista de observadores de forma segura.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer permite que un objeto notifique automáticamente a otros objetos cuando ocurre un cambio en su estado.

En este proyecto, el MotorReproduccion funciona como sujeto concreto y mantiene una colección de observadores. Las tres vistas implementan la interfaz ObservadorReproductor y reciben las actualizaciones mediante el método actualizar().

De esta manera, el motor no necesita conocer los detalles internos de cada vista.

Código Clave

SISTEMA FUNCIONANDO:

<img width="329" height="510" alt="image" src="https://github.com/user-attachments/assets/164ae1ad-b1f7-4d08-a0fc-e8ff7e6e9fba" />
<img width="349" height="530" alt="image" src="https://github.com/user-attachments/assets/3eeaba7f-27c4-4620-a6ee-e9af18d13471" />
<img width="424" height="477" alt="image" src="https://github.com/user-attachments/assets/683287fa-af12-439c-b5d6-b3dce9b38e2c" />

DIAGRAMAUML:

<img width="1444" height="774" alt="diagrama-uml-Ejercicio_2___Sincronizador_de_Interfaz_para_Reproductor_Multimedia" src="https://github.com/user-attachments/assets/1c3bc0b7-a4a2-424d-81f3-64d44f84831d" />

MAIN:

<img width="724" height="590" alt="image" src="https://github.com/user-attachments/assets/873fd0dc-289d-4b03-8915-b7d0d0e749bd" />
<img width="714" height="428" alt="image" src="https://github.com/user-attachments/assets/e543c9c2-d325-4d96-8962-17cc6e11b6f5" />
