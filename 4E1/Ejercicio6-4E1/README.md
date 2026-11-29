Ejercicio 6: Panel de Cotizaciones Bursátiles en Tiempo Real

Contexto del problema: Una plataforma financiera procesa el valor cambiante de acciones en el mercado de valores y debe alimentar en tiempo real a diferentes paneles de visualización de los inversores (gráficos de líneas, tablas de resumen y alertas de volatilidad).

Objetivo de aprendizaje: Manejar la propagación eficiente de datos numéricos frecuentes mediante un punto centralizado de notificación basada en eventos.

Requisitos funcionales:

Actualizar el precio de un activo financiero y calcular su variación porcentual respecto al valor anterior.

Enviar el nuevo valor de cotización a todos los paneles de inversores suscritos de manera inmediata.

Restricciones técnicas:

Los paneles observadores deben recibir el objeto de cotización actualizado o los datos primitivos necesarios para redibujar sus componentes sin sobrecargar la memoria.

La gestión de la lista de suscriptores debe ser segura ante modificaciones concurrentes durante el envío de datos.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer permite establecer una relación de suscripción entre un objeto principal y múltiples objetos observadores.

En este proyecto, MercadoBursatil funciona como sujeto concreto y mantiene una lista de paneles registrados.

Cuando se actualiza el precio de un activo, el mercado calcula la variación porcentual, genera un objeto Cotizacion y lo distribuye a todos los observadores suscritos.

Cada panel recibe la información y realiza su propia actualización sin que el mercado tenga que conocer los detalles internos de su funcionamiento.

Código Clave

SISTEMA FUNCIONANDO:

<img width="578" height="490" alt="image" src="https://github.com/user-attachments/assets/a66904bd-0f06-4c5b-81be-83ee8f57d9b7" />
<img width="511" height="465" alt="image" src="https://github.com/user-attachments/assets/e03b17a8-b3bb-4652-a6ff-e76a649d8c39" />
<img width="515" height="497" alt="image" src="https://github.com/user-attachments/assets/6e3bf5fe-fb00-48f3-ada9-a89b90ba6d97" />
<img width="700" height="392" alt="image" src="https://github.com/user-attachments/assets/564787ac-12c2-43f4-bc6d-7dd49c5ecd1d" />

DIAGRAMAUML:

<img width="1622" height="807" alt="PanelCotizacionesBursatiles-Panel_de_Cotizaciones_Bursátiles___Patrón_Observer" src="https://github.com/user-attachments/assets/d6322413-6833-45bb-8c48-ac983a238a0b" />

MAIN:

<img width="745" height="614" alt="image" src="https://github.com/user-attachments/assets/a7efb26e-249f-45e1-ac15-c85d5eccac51" />
<img width="713" height="540" alt="image" src="https://github.com/user-attachments/assets/ac5aa140-6275-4c56-8ec5-227cce5e4654" />
<img width="713" height="395" alt="image" src="https://github.com/user-attachments/assets/23e122c5-1715-43aa-aa9a-faf4b325b0f0" />
