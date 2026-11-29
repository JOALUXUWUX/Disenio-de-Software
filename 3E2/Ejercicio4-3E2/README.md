Ejercicio 4: Fábrica de Generadores de Facturas Comerciales

Contexto del problema: Un sistema de ventas en línea emite comprobantes de pago en distintos formatos estructurados (como Factura Estándar PDF y Ticket Simplificado de Caja) aplicando reglas de formato y cálculo de impuestos específicas para cada estructura.

Objetivo de aprendizaje: Diseñar un Factory Method que gestione la creación de componentes generadores de documentos aplicando reglas de negocio específicas por formato.

Requisitos funcionales:

Permitir la generación de comprobantes detallando importes y subtotales en formato PDF y formato de Ticket.

Asegurar que cada generador implemente una validación previa de los datos monetarios antes de emitir el comprobante.

Restricciones técnicas:

El sistema creador base debe definir un método de fábrica que combine la validación interna con la creación del objeto generador concreto.

Las clases de generación concreta deben encapsular por completo la lógica de formato correspondiente.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en clases creadoras especializadas, evitando que el cliente dependa directamente de las implementaciones concretas.

En este ejercicio se utiliza una clase abstracta CreadorComprobante, que declara el método de fábrica crearGenerador().

Las factorías concretas implementan este método para crear el generador de factura PDF o el generador de ticket simplificado.

La clase base también contiene el método generarComprobante(), que primero valida los datos recibidos y posteriormente crea y utiliza el generador correspondiente.

Código Clave

Sistema Funcionando:

<img width="536" height="282" alt="image" src="https://github.com/user-attachments/assets/516a1ee0-44fe-41f4-b174-adff39dbe30a" />
<img width="436" height="459" alt="image" src="https://github.com/user-attachments/assets/b64c8ec4-a292-4d96-8083-107c3b9f3a63" />
<img width="369" height="429" alt="image" src="https://github.com/user-attachments/assets/906995d3-1ad3-421e-b6b9-afeca15b023b" />

DiagramaUML:

<img width="1163" height="765" alt="diagrama-uml-Generador_de_Facturas_Comerciales___Factory_Method" src="https://github.com/user-attachments/assets/502bb1c0-67bf-4ea4-8541-fca8b2075ef6" />

Main:

<img width="726" height="545" alt="image" src="https://github.com/user-attachments/assets/a7796a6d-0794-4354-9335-6864ef4d8222" />
<img width="803" height="503" alt="image" src="https://github.com/user-attachments/assets/6ecd94e6-3f64-46eb-80ce-e185675e14b7" />
<img width="800" height="569" alt="image" src="https://github.com/user-attachments/assets/5abff531-3b6f-479d-b20d-372b8d30239e" />
<img width="751" height="297" alt="image" src="https://github.com/user-attachments/assets/a5482db9-bcaf-4b08-86e2-ec6e038f4ffd" />
