Ejercicio 1: Generador Básico de Documentos de Texto

Contexto del problema: Una aplicación de ofimática necesita crear diferentes tipos de documentos editables (como archivos de texto plano y documentos enriquecidos) sin acoplar el código principal a las clases concretas de cada formato.

Objetivo de aprendizaje: Comprender la estructura básica y el propósito fundamental del patrón Factory Method delegando la instanciación de objetos en subclases especializadas.

Requisitos funcionales:

Definir una interfaz común para los documentos que permita invocar una operación de apertura o renderizado básico.

Permitir la creación de documentos de texto plano y documentos enriquecidos mediante clases creadoras concretas.

Restricciones técnicas:

El código cliente no debe utilizar operadores de instanciación directa para crear los documentos, sino que debe invocar un método de fábrica abstracto o virtual.

Las clases creadoras concretas deben retornar el tipo de documento correspondiente a su especialidad.

RESOLUCION
Patrón de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Factory Method mediante una clase creadora abstracta que declara el método crearDocumento().

Las subclases concretas sobrescriben este método para crear el documento correspondiente a su especialidad.

De esta manera, el código cliente trabaja con la abstracción CreadorDocumento y no necesita conocer los detalles de creación de cada documento.

Código Clave:

Sistema Funcionando:

<img width="661" height="297" alt="image" src="https://github.com/user-attachments/assets/b2579282-88bf-4589-9221-ccbb7fdc2523" />

Main:

<img width="621" height="389" alt="image" src="https://github.com/user-attachments/assets/158aba4f-e299-48de-bdfb-be744195e163" />

CreadorDocumentos:

<img width="646" height="241" alt="image" src="https://github.com/user-attachments/assets/0f20e519-d8cf-4fb5-88bb-1cd02b02d15a" />

CreadorEnriquesido:

<img width="650" height="196" alt="image" src="https://github.com/user-attachments/assets/f8953cb0-8ef7-45d3-bf0e-20f3dc9ecf49" />

CreadorTexto:

<img width="575" height="181" alt="image" src="https://github.com/user-attachments/assets/af5af098-dd1c-458e-833e-076f98aed92d" />

Documento:

<img width="495" height="137" alt="image" src="https://github.com/user-attachments/assets/9ee14b92-fc3d-45ee-8d53-a5b1f1d6133e" />

DocumentoEnriquesido:

<img width="946" height="209" alt="image" src="https://github.com/user-attachments/assets/e569995d-77c0-4045-902f-86dab77c8fb7" />

DocumentoTexto:

<img width="764" height="207" alt="image" src="https://github.com/user-attachments/assets/ecb48882-7e1a-4ad0-9b6f-eedb03877843" />
