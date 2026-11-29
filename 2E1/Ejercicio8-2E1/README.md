Ejercicio 8: Refactorización hacia Inyección de Dependencias

Contexto del problema: Una aplicación heredada utiliza llamadas estáticas directas a un Singleton de pasarela de pago dispersas por todo el código fuente. Esto hace que el código sea complejo de probar de forma aislada mediante pruebas unitarias con dobles de prueba o simulaciones.

Objetivo de aprendizaje: Refactorizar un diseño rígido basado en Singleton acoplado hacia un patrón donde la única instancia sea gestionada y provista mediante principios de inversión de dependencias.

Requisitos funcionales:

Mantener la restricción de que exista una única instancia de la pasarela de pago en todo el ciclo de vida del proceso.

Permitir que los componentes que consumen el servicio reciban la instancia a través de constructores en lugar de invocar llamadas estáticas rígidas dentro de su lógica interna.

Restricciones técnicas:

La clase de la pasarela de pago debe conservar su control interno de instancia única, pero debe diseñarse para interoperar correctamente con esquemas de diseño limpios.

Ninguna clase consumidora debe instanciar directamente la pasarela ni depender de llamadas globales acopladas en su interior.

RESOLUCION:

Patrón de Diseño:Singleton
Lenguaje de Programación: JAVA
Explicación de la Aplicación:
Se creó la clase PasarelaPago, que implementa el patrón Singleton utilizando el idioma Holder. Su constructor es privado y la instancia se obtiene mediante el método estático getInstance().

Las clases ServicioCompra y ProcesadorPedido reciben la pasarela de pagos como parámetro en sus respectivos constructores. De esta manera, no necesitan obtenerla directamente ni crear una instancia propia.

Finalmente, la clase Main obtiene la instancia única y la inyecta en ambos componentes, asegurando que trabajen con el mismo objeto.

Código Clave

Sistema funcionando:

<img width="486" height="529" alt="image" src="https://github.com/user-attachments/assets/5c586b19-a112-4281-b6a9-747cc3ba201f" />
<img width="399" height="386" alt="image" src="https://github.com/user-attachments/assets/dadbeb60-2dc2-4c0d-8439-39192536073a" />

Main:

<img width="769" height="578" alt="image" src="https://github.com/user-attachments/assets/a0821595-2abc-4ed6-bd85-da7d7413ada1" />
<img width="678" height="304" alt="image" src="https://github.com/user-attachments/assets/f0eb5fe5-c5e4-4c9c-952b-077ab48356e4" />

PasarelaPago:

<img width="785" height="593" alt="image" src="https://github.com/user-attachments/assets/8bae2a34-6ccb-4fb4-acf6-b513151e99a3" />

ProcesarPedido:

<img width="723" height="616" alt="image" src="https://github.com/user-attachments/assets/d3ed966a-9a21-490c-ba6a-7b1d738444ab" />

ServicioCompra:

<img width="732" height="426" alt="image" src="https://github.com/user-attachments/assets/e209803d-bab5-4665-b940-e66b1746d13c" />
