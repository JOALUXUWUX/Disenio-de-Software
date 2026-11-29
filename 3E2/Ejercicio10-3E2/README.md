Ejercicio 10: Sistema Empresarial de Emisión de Títulos de Propiedad

Contexto del problema: En un sistema notarial automatizado, la emisión de títulos legales debe ajustarse estrictamente a las normativas registrales de diferentes jurisdicciones, requiriendo validaciones de identidad, sellados digitales y formatos documentales regulados por cada entidad gubernamental.

Objetivo de aprendizaje: Desarrollar un Factory Method robusto de grado empresarial que combine seguridad estricta, validación de reglas legales complejas y protección contra errores de instanciación.

Requisitos funcionales:

Construir títulos de propiedad electrónicos que incluyan códigos de validación notarial y firmas digitales generadas según las leyes de la jurisdicción emisora.

Validar la integridad de los datos legales antes de permitir que la factoría devuelva el documento oficial listo para su registro.

Restricciones técnicas:

La implementación de las factorías y sus productos debe ser completamente segura ante entornos multihilo y resistente a intentos de inyección de parámetros inválidos.

La estructura debe impedir la creación de documentos legales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en clases creadoras concretas, evitando que el sistema principal tenga que instanciar directamente los productos.

En este ejercicio, CreadorTitulo define el método de fábrica construirTitulo(). Las clases CreadorArgentina y CreadorChile implementan ese método para generar sus respectivos documentos.

Código Clave

SISTEMA FUNCIONANDO:

<img width="438" height="465" alt="image" src="https://github.com/user-attachments/assets/4641e084-225b-4e76-93ed-48445c4edee4" />
<img width="1192" height="517" alt="image" src="https://github.com/user-attachments/assets/3981cc57-aceb-4b60-ba75-4770191ed47f" />
<img width="494" height="435" alt="image" src="https://github.com/user-attachments/assets/f7066e88-da57-4675-a0bf-a9c8b5c7c76c" />
<img width="437" height="383" alt="image" src="https://github.com/user-attachments/assets/c17bec31-feb1-4f6e-bb2a-8f1c9f9be525" />

DiagramaUML:

<img width="2344" height="1126" alt="sistema_titulos_propiedad_ejercicio10-Sistema_Empresarial_de_Emisión_de_Títulos_de_Propiedad" src="https://github.com/user-attachments/assets/cfa7ce7c-0ec3-473f-a657-eb56b3977274" />

MAIN:

<img width="737" height="539" alt="image" src="https://github.com/user-attachments/assets/05ee125e-58f3-4a38-8c89-b6fad02fbe43" />
<img width="794" height="492" alt="image" src="https://github.com/user-attachments/assets/2393d016-b31d-4c4b-a06c-4f44fb47a630" />
<img width="798" height="567" alt="image" src="https://github.com/user-attachments/assets/1f1eec52-104e-447e-9115-41e2530295fe" />
<img width="739" height="546" alt="image" src="https://github.com/user-attachments/assets/0d31bcb3-a487-4e68-a0f7-9632a3067e9d" />
<img width="696" height="535" alt="image" src="https://github.com/user-attachments/assets/0826a767-846a-438e-ba5b-10f4b933cc79" />
<img width="787" height="508" alt="image" src="https://github.com/user-attachments/assets/c15472ce-aae3-409f-83b3-8f3a5ac74ae4" />
<img width="836" height="333" alt="image" src="https://github.com/user-attachments/assets/c6b1c8da-2e6d-41a2-a3b4-4f87c2370c67" />
