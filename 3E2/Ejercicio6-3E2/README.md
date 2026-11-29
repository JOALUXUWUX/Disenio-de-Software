Ejercicio 6: Factoría de Métodos de Envío Logístico

Contexto del problema: Una plataforma de comercio electrónico calcula los costos de envío de los pedidos utilizando diferentes transportistas (como Correo Postal Tradicional, Envío Expreso Privado y Retiro en Sucursal), cada uno con sus propias reglas de tarificación y plazos de entrega.

Objetivo de aprendizaje: Manejar la propagación y creación dinámica de servicios de cálculo logístico mediante un punto centralizado y polimórfico.

Requisitos funcionales:

Calcular tarifas de envío aplicando las reglas de peso, distancia y recargo particulares de cada transportista seleccionado.

Permitir que el sistema elija y construya el servicio de transporte adecuado basándose en los datos geográficos de la orden.

Restricciones técnicas:

Los servicios de transporte concretos deben implementar una interfaz común que devuelva el costo total y el tiempo estimado.

La factoría encargada de instanciar el método de envío debe validar que los datos de destino cumplan con los requisitos del transportista seleccionado.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Factory Method, separando la creación de los servicios de transporte de su utilización.

La interfaz ServicioTransporte define el método calcularEnvio(), que recibe los datos del pedido y devuelve un objeto ResultadoEnvio.

Los productos concretos son:

CorreoPostal: calcula el costo utilizando una tarifa base, el peso y la distancia.

EnvioExpreso: aplica una tarifa base superior, costos adicionales por peso y distancia, y un recargo.

RetiroSucursal: ofrece el retiro del pedido sin costo de traslado.

La clase abstracta CreadorEnvio establece los métodos crearServicio() y validarDestino(). También contiene procesarEnvio(), que realiza la validación, crea el servicio correspondiente y ejecuta el cálculo.

Los creadores concretos CreadorCorreo, CreadorExpreso y CreadorRetiro implementan las reglas de validación y creación de cada servicio.

Además, se incorporaron dos clases auxiliares:

DatosEnvio: almacena el peso, la distancia, la zona de destino y la disponibilidad de una sucursal.

ResultadoEnvio: almacena el costo total y el tiempo estimado de entrega.

Finalmente, Main permite ingresar los datos del pedido, seleccionar el método de transporte y visualizar el resultado.

Código Clave

SISTEMA FUNCIONANDO:

<img width="354" height="508" alt="image" src="https://github.com/user-attachments/assets/6680574e-d1cf-4e66-b2ea-b6a146ac9d4d" />

DiagramaUML:

<img width="1631" height="721" alt="gestor_envios_ejercicio6-Ejercicio_6___Factoría_de_Métodos_de_Envío_Logístico" src="https://github.com/user-attachments/assets/9e6cf141-8047-4419-8000-ec232ee87fdf" />

Main:

<img width="717" height="602" alt="image" src="https://github.com/user-attachments/assets/1a074087-5d9d-4e34-a827-2f973068d6d5" />
<img width="883" height="504" alt="image" src="https://github.com/user-attachments/assets/a98f550f-b2b0-4c1f-8a16-6ac1849c5676" />
<img width="886" height="578" alt="image" src="https://github.com/user-attachments/assets/89deb5fb-ee77-4970-acfd-3bd8c0c9c5f0" />
