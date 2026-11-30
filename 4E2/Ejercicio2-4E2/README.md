Ejercicio 2: Indicador de Estado de Conexión de Red

Contexto del problema: Una aplicación de escritorio supervisa el estado de la red informática local y requiere actualizar un icono visual en la barra de herramientas y un mensaje de texto en la barra de estado cada vez que la conexión pasa de activa a inactiva.

Objetivo de aprendizaje: Aplicar el patrón Observer para desacoplar la fuente de estado de red de sus múltiples representaciones visuales independientes.

Requisitos funcionales:

Permitir cambiar el estado de la conexión de red (Conectado, Desconectado, Intermitente) mediante un método del monitor.

Actualizar de manera automática y simultánea al icono visual y al texto de estado cuando la condición de la red cambie.

Restricciones técnicas:

Los componentes visuales no deben realizar consultas periódicas al monitor de red, sino reaccionar pasivamente a las notificaciones emitidas.

El monitor observable debe encapsular la gestión de su lista de suscriptores de forma segura.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón permite separar la fuente de información de los componentes que necesitan representarla.

En este ejercicio:

Sujeto observable: MonitorRed.

Interfaz de observadores: ObservadorConexion.

Observadores concretos: IconoConexion y BarraEstado.

Estados posibles: EstadoConexion.

Registro y ejecución: Main.

El monitor trabaja únicamente con la interfaz ObservadorConexion, por lo que no necesita conocer las implementaciones concretas de los componentes visuales.

Además, utiliza CopyOnWriteArrayList para administrar las suscripciones de manera segura durante el recorrido de la colección. Las notificaciones se realizan secuencialmente cuando cambia el estado.

Código Clave

SISTEMA FUNCIONANDO:

<img width="410" height="380" alt="image" src="https://github.com/user-attachments/assets/2f771124-133d-49d0-b4d8-9bd978be6884" />

DIAGRAMAUML:

<img width="1505" height="687" alt="diagrama-uml-Ejercicio_2___Indicador_de_Estado_de_Conexión_de_Red" src="https://github.com/user-attachments/assets/67fefc32-c920-4b89-b73c-31f3dfb24a4d" />

MAIN:

<img width="657" height="543" alt="image" src="https://github.com/user-attachments/assets/e1c45fd2-1c36-4f79-81ef-077dead77d20" />
<img width="641" height="199" alt="image" src="https://github.com/user-attachments/assets/1804c521-fbf8-4d74-a3c6-41f2d431a61d" />
