Ejercicio 8: Refactorización de Código Acoplado hacia Bus de Eventos

Contexto del problema: Una aplicación heredada de gestión de inventarios contiene llamadas directas y rígidas desde la clase de productos hacia el módulo de facturación y el módulo de estadísticas, haciendo que cualquier cambio en los receptores rompa el código principal.

Objetivo de aprendizaje: Refactorizar un diseño acoplado basado en dependencias directas hacia un patrón Observer basado en interfaces abstractas e inversión de control.

Requisitos funcionales:

Eliminar las referencias directas y llamadas fijas a servicios específicos dentro de la lógica de modificación del inventario.

Proveer una estructura basada en eventos donde el producto actúe como sujeto observable y los módulos externos actúen como observadores independientes.

Restricciones técnicas:

La clase de inventario debe conservar únicamente la responsabilidad de gestionar su propio stock y notificar a su lista abstracta de oyentes.

Ninguna clase consumidora o de negocio debe conocer los detalles concretos de los módulos que reciben las actualizaciones de stock.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
La aplicación comienza creando un inventario de un producto llamado "Teclado Mecánico", con un stock inicial de 50 unidades.

Luego se registran los módulos de facturación y estadísticas como observadores.

Se realizan las siguientes operaciones:

Operación

Cantidad

Stock resultante

Retiro

10

40

Ingreso

25

65

Retiro

5

60

Ingreso

15

75

Durante los primeros tres movimientos, ambos módulos reciben las notificaciones correspondientes.

Antes del cuarto movimiento, se elimina el observador de facturación. Por lo tanto, solamente el módulo de estadísticas recibe la última actualización.

Al finalizar, se muestra un resumen de los movimientos registrados y el stock final.

CÓDIGO CLAVE

SISTEMA FUNCIONANDO:

<img width="479" height="510" alt="image" src="https://github.com/user-attachments/assets/d25dbfce-5b9b-453e-b55e-825385086290" />
<img width="498" height="388" alt="image" src="https://github.com/user-attachments/assets/96aa41cd-c590-4ae0-bce4-47cded04cdc2" />
<img width="506" height="454" alt="image" src="https://github.com/user-attachments/assets/5d7adb47-c3dd-4592-a8cb-6e875b4187cc" />
<img width="476" height="519" alt="image" src="https://github.com/user-attachments/assets/f076b7eb-8844-4e02-8934-9e3f30ced935" />

DIAGRAMAUML:

<img width="1060" height="808" alt="diagrama-uml-Refactorización_de_Inventario___Patrón_Observer" src="https://github.com/user-attachments/assets/cfe9ab06-2f8e-49ba-83d2-1c1dbb42b7ce" />

MAIN:

<img width="831" height="454" alt="image" src="https://github.com/user-attachments/assets/f5457668-51af-4863-953f-eb1dc7343772" />
<img width="805" height="429" alt="image" src="https://github.com/user-attachments/assets/c71d519c-b65f-4a3e-805d-604912e59843" />
