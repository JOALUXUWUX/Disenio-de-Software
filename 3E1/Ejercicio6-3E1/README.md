Ejercicio 6: Factoría de Métodos de Pago para Comercio Electrónico

Contexto del problema: Una plataforma de comercio electrónico procesa transacciones monetarias mediante diferentes pasarelas de pago (como Tarjeta de Crédito, Transferencia Bancaria y Monedero Digital), cada una con sus propias reglas de validación y comisiones.

Objetivo de aprendizaje: Manejar la propagación y creación dinámica de servicios de procesamiento financiero mediante un punto centralizado y polimórfico.

Requisitos funcionales:

Procesar pagos aplicando las reglas de recargo o validación particulares de cada medio seleccionado por el cliente.

Permitir que el sistema elija y construya la pasarela de pago adecuada basándose en los datos de la orden de compra.

Restricciones técnicas:

Las pasarelas de pago concretas deben implementar una interfaz común de cobro que devuelva un comprobante de transacción.

La factoría encargada de instanciar el método de pago debe validar que el monto cumpla con los requisitos mínimos de la pasarela seleccionada.

Resolucion
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se utilizó el patrón Factory Method para separar la creación de las pasarelas de pago de su utilización.

La interfaz PasarelaPago define el método común para procesar un cobro. Las clases PagoTarjeta, PagoTransferencia y PagoMonedero implementan ese comportamiento con sus respectivas comisiones.

La clase abstracta CreadorPasarela define el método de fábrica crearPasarela(), mientras que CreadorTarjeta, CreadorTransferencia y CreadorMonedero implementan la creación de cada pasarela.

La clase FabricaPagos analiza la orden de compra, valida el monto mínimo y selecciona el creador correspondiente.

Código Clave

SISTEMA FUNCIONANDO:

<img width="342" height="449" alt="image" src="https://github.com/user-attachments/assets/b6806317-04f6-4887-97ef-a38890388f7f" />

DiagramaUML:

<img width="1114" height="1040" alt="diagrama-uml-Ejercicio_6___Factoría_de_Métodos_de_Pago" src="https://github.com/user-attachments/assets/498b4f66-b40a-4cf7-a600-69a8b9614578" />


Main:

<img width="704" height="620" alt="image" src="https://github.com/user-attachments/assets/aaa500a9-9e39-4dcc-88b8-6d7d8daa16b0" />
<img width="692" height="496" alt="image" src="https://github.com/user-attachments/assets/9a7b9b13-9f12-4266-8e6f-2e21d423db02" />

Comprobante:

<img width="803" height="428" alt="image" src="https://github.com/user-attachments/assets/493ca599-da39-47dc-977c-ad07a6495dbe" />
<img width="866" height="429" alt="image" src="https://github.com/user-attachments/assets/f4fdba1d-cfd7-4513-927a-5151a2f60924" />

CreadorMonedero:

<img width="607" height="177" alt="image" src="https://github.com/user-attachments/assets/fdf39e8f-2d7f-41c7-a500-e0f88d0d51e7" />

CreadorPasarela:

<img width="660" height="110" alt="image" src="https://github.com/user-attachments/assets/ec369fd9-1ea3-4763-bbbf-f6a396ae5f08" />

CreadorTarjeta:

<img width="627" height="163" alt="image" src="https://github.com/user-attachments/assets/a1952060-8f35-43e6-8ce8-8ec74e857ee6" />

CreadorTransferencia:

<img width="649" height="164" alt="image" src="https://github.com/user-attachments/assets/8be5e6d5-ca82-4b55-af85-da01f9019b84" />

FabricaPagos:

<img width="982" height="478" alt="image" src="https://github.com/user-attachments/assets/b419ca52-bf9f-4f6c-a44a-ef256e1ec70d" />
<img width="1000" height="379" alt="image" src="https://github.com/user-attachments/assets/b0110a2a-da9e-473b-9918-dd6c76813247" />

OrdenCompra:

<img width="621" height="300" alt="image" src="https://github.com/user-attachments/assets/648fcb27-1244-472d-90a0-c3a8bd3e6418" />

PagoMonedero:

<img width="745" height="245" alt="image" src="https://github.com/user-attachments/assets/b5d7b36d-dbc5-456c-981b-bd5e99c7479f" />

PagoTarjeta:

<img width="730" height="253" alt="image" src="https://github.com/user-attachments/assets/9653eed3-33bd-4c50-904b-8f00290dde3f" />

PagoTransferencia:

<img width="798" height="188" alt="image" src="https://github.com/user-attachments/assets/1a36e3ec-155c-4ffe-a7e2-3969fd6b5311" />

PasarelaPago:

<img width="580" height="115" alt="image" src="https://github.com/user-attachments/assets/e2123063-b287-4558-aca4-30a332887dc2" />
