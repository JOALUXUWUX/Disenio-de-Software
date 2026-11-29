Ejercicio 3: Catálogo Compartido de Libros

Contexto del problema: Una biblioteca dispone de dos pantallas: una para el personal y otra para consultar el catálogo. Cada pantalla mantiene su propia lista de libros, por lo que los títulos incorporados por el personal no aparecen inmediatamente en la consulta.

Objetivo de aprendizaje: Administrar una colección compartida mediante una instancia Singleton con operaciones controladas.

Requisitos funcionales:

Incorporar libros con código único, título, autor y cantidad de ejemplares.

Buscar libros por título o autor.

Actualizar la cantidad de ejemplares de un libro.

Consultar desde ambas pantallas el mismo catálogo actualizado.

Restricciones técnicas:

El catálogo debe administrarse mediante una única instancia Singleton.

No se deben aceptar códigos duplicados, títulos vacíos ni cantidades negativas.

RESOLUCION

Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:

Se implementó el patrón Singleton mediante la clase CatalogoLibros, que posee un constructor privado y un método estático getInstancia() encargado de crear y devolver la única instancia del catálogo.

La colección de libros se mantiene privada y las operaciones de consulta devuelven listas no modificables, evitando que las pantallas puedan alterar directamente la colección interna.

Además, los métodos del catálogo están sincronizados para proteger las operaciones de acceso y modificación.

Código Clave

Sistema Funcionando:

<img width="744" height="475" alt="image" src="https://github.com/user-attachments/assets/b16f0316-c834-493d-b9af-62b6bbbdbd3e" />
<img width="760" height="537" alt="image" src="https://github.com/user-attachments/assets/5c72d1c9-8102-4803-973c-5a4fa6d00fce" />

DiagramaUML:

<img width="962" height="992" alt="diagrama-uml" src="https://github.com/user-attachments/assets/1d121e4d-99c2-49b6-934d-f478d55e2078" />

Main:

<img width="1032" height="634" alt="image" src="https://github.com/user-attachments/assets/31fe5c80-aa08-4ccb-8faa-b20f9ee4d043" />
<img width="827" height="557" alt="image" src="https://github.com/user-attachments/assets/b4f13797-25c0-46ef-97b2-5f2758a26e48" />

Libro:

<img width="846" height="599" alt="image" src="https://github.com/user-attachments/assets/80a3e9fc-8189-4db9-b42d-2bc36325bb68" />
<img width="765" height="515" alt="image" src="https://github.com/user-attachments/assets/5fe78243-0147-45ad-9bfc-16aafc62f4cb" />
<img width="828" height="490" alt="image" src="https://github.com/user-attachments/assets/7078d534-ddf7-43f8-9c62-c99d84162711" />

CatalogoLibros:

<img width="969" height="604" alt="image" src="https://github.com/user-attachments/assets/68a5404d-42fc-4c25-ac11-6c645c246955" />
<img width="981" height="576" alt="image" src="https://github.com/user-attachments/assets/67cf9223-aaeb-48fc-8e19-a2bbc3c7095a" />
<img width="915" height="551" alt="image" src="https://github.com/user-attachments/assets/2f9ee832-2d5f-405f-a535-b8e0d47612bc" />
<img width="779" height="568" alt="image" src="https://github.com/user-attachments/assets/cfc71bfb-f40b-4026-8b2f-2f3a2790d022" />
<img width="665" height="156" alt="image" src="https://github.com/user-attachments/assets/14e31253-ff48-45f7-903a-7044b95f7988" />

PantallaConsulta:

<img width="819" height="570" alt="image" src="https://github.com/user-attachments/assets/e169e824-7d31-48b7-9f04-e8d02c6f0cf1" />
<img width="732" height="557" alt="image" src="https://github.com/user-attachments/assets/912a5e93-6204-4919-8032-80dbf02b28d3" />
<img width="556" height="232" alt="image" src="https://github.com/user-attachments/assets/c42c44fd-c297-48a7-b9c5-18b800dd6a73" />

PantallaPersonal:

<img width="895" height="579" alt="image" src="https://github.com/user-attachments/assets/38cd6c2c-c434-4f7b-bb56-66fc9013fdbe" />

colección de libros debe permanecer encapsulada.

Se debe demostrar que un libro agregado desde la pantalla del personal aparece en la pantalla de consulta sin volver a cargar los datos.
