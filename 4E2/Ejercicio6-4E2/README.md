Ejercicio 6: Panel Financiero de Variación de Divisas

Contexto del problema: Una plataforma de cambio de moneda procesa la cotización fluctuante del dólar y el euro en tiempo real, alimentando simultáneamente a diferentes herramientas de visualización para los operadores (gráficos de tendencia, tablas de conversión y alarmas de límite).

Objetivo de aprendizaje: Manejar la propagación eficiente de datos numéricos frecuentes mediante un punto centralizado de notificación basada en eventos.

Requisitos funcionales:

Actualizar el valor de cotización de una divisa específica y calcular su diferencia porcentual respecto al ciclo anterior.

Enviar la nueva estructura de datos de cotización a todos los paneles de inversores suscritos de manera inmediata.

Restricciones técnicas:

Los paneles observadores deben recibir el objeto de cotización actualizado o los parámetros necesarios para redibujar sus interfaces sin sobrecargar los recursos del sistema.

La gestión de la lista de suscriptores debe prevenir errores ante modificaciones simultáneas durante el proceso de notificación.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer permite que un objeto notifique automáticamente a múltiples observadores cuando se produce un cambio en su estado.

En este proyecto, MercadoDivisas funciona como sujeto observable y los diferentes paneles financieros implementan la interfaz ObservadorCotizacion.

Cuando se actualiza el precio de una divisa, el mercado genera un objeto Cotizacion con la información correspondiente y lo distribuye a todos los observadores registrados.

CÓDIGO CLAVE

SISTEMA FUNCIONANDO:

<img width="742" height="549" alt="image" src="https://github.com/user-attachments/assets/ecb7ec36-ecfe-4de1-b701-992f9622a2a0" />
<img width="813" height="487" alt="image" src="https://github.com/user-attachments/assets/eaf48662-b120-4bf5-bfa4-aca4c3a1481e" />
<img width="818" height="457" alt="image" src="https://github.com/user-attachments/assets/539b8dba-837b-43ff-be10-146aedb3d11e" />

DIAGRAMAUML:

<img width="1388" height="1188" alt="panel_financiero_divisas_ejercicio6-Ejercicio_6___Panel_Financiero_de_Variación_de_Divisas" src="https://github.com/user-attachments/assets/edc6ac61-8556-40da-b2be-5291254a3834" />

MAIN:

<img width="719" height="593" alt="image" src="https://github.com/user-attachments/assets/0fca3c78-2d4a-461e-a24d-791c8f260a91" />
<img width="782" height="475" alt="image" src="https://github.com/user-attachments/assets/0813dc14-594d-46c1-ac9c-d8b5e1e11488" />
<img width="808" height="457" alt="image" src="https://github.com/user-attachments/assets/a5f8dba5-bec1-4ab6-972d-116332489731" />
