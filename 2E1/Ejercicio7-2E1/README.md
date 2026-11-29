Ejercicio 7: Cola de Impresión Centralizada

Contexto del problema: Una oficina comparte una impresora de red de alto volumen. Múltiples terminales de usuario envían documentos a imprimir de manera concurrente. El sistema operativo de la central de impresión debe procesar los trabajos en orden estricto de llegada sin perder documentos ni duplicar tareas.

Objetivo de aprendizaje: Implementar un Singleton que coordine una estructura de datos tipo cola bajo un entorno de múltiples peticiones concurrentes.

Requisitos funcionales:

Permitir encolar nuevos documentos con metadatos asociados (nombre del archivo y autor).

Procesar secuencialmente los documentos de la cola simulando la impresión física y eliminándolos conforme se completan.

Restricciones técnicas:

La estructura de la cola y los métodos de encolado y desencolado deben residir exclusivamente dentro de la instancia Singleton.

La implementación debe contemplar mecanismos de seguridad ante concurrencia para evitar condiciones de carrera al manipular la estructura de datos.

RESOLUCION:
Patrón de diseño:Singleton
Lenguaje de Programación: JAVA
Explicación de la Aplicación:
La aplicación está compuesta por tres clases principales.

La clase Documento representa cada trabajo de impresión y almacena el nombre del archivo y el autor.

La clase ColaImpresion administra la cola centralizada mediante una estructura Queue. Los documentos se agregan utilizando el método encolarDocumento() y se procesan mediante procesarDocumentos().

Para garantizar la seguridad ante concurrencia, los métodos que manipulan la cola utilizan synchronized. Esto impide que varias terminales modifiquen la estructura simultáneamente.

Por último, la clase Main simula tres terminales que envían documentos mediante distintos hilos. Una vez finalizados los envíos, la impresora procesa todos los documentos secuencialmente.

Código Clave:

Sistema Funcionando:

<img width="643" height="551" alt="image" src="https://github.com/user-attachments/assets/5befca25-8560-483e-931f-6dccd227111e" /><img width="395" height="537" alt="image" src="https://github.com/user-attachments/assets/f3b758ca-0056-4397-a600-3eadaa1d9cea" />

Diagrama UML:

<img width="738" height="558" alt="diagrama-uml" src="https://github.com/user-attachments/assets/1ab42911-d748-422e-8135-6c3fc3139aa2" />

ColaImpresion:

<img width="733" height="606" alt="image" src="https://github.com/user-attachments/assets/46ae68f9-98e4-45ac-9910-3c0e54852d17" /><img width="662" height="543" alt="image" src="https://github.com/user-attachments/assets/66b12c6a-03c1-4df7-96d7-26f67fc95506" /><img width="642" height="268" alt="image" src="https://github.com/user-attachments/assets/7c1ac029-6c44-4eb7-9451-b3ab31410248" />

Documento:

<img width="630" height="616" alt="image" src="https://github.com/user-attachments/assets/392761a4-b14f-42b8-9db4-2df8552ed98d" />

Main:

<img width="780" height="616" alt="image" src="https://github.com/user-attachments/assets/eed2c295-4266-4542-a11b-ac8f88161759" />

<img width="730" height="471" alt="image" src="https://github.com/user-attachments/assets/a9bf2b4c-ae54-49dd-a264-69bbcd01d0a3" />

<img width="714" height="529" alt="image" src="https://github.com/user-attachments/assets/b489cf56-3d21-4c08-a3b0-8e24aded2042" />

