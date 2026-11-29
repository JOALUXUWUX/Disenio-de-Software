Ejercicio 1: Generador Básico de Perfiles de Usuario

Contexto del problema: Una red social universitaria necesita crear diferentes tipos de perfiles de usuario (como Estudiante y Docente) al momento del registro, asegurando que la lógica de creación esté encapsulada y no dependa directamente del código principal de la interfaz de registro.

Objetivo de aprendizaje: Comprender la estructura básica y el propósito fundamental del patrón Factory Method delegando la instanciación de objetos en subclases especializadas.

Requisitos funcionales:

Definir una interfaz común para los perfiles que permita consultar el rol y los permisos básicos asignados.

Permitir la creación de perfiles de estudiante y perfiles de docente mediante clases creadoras concretas.

Restricciones técnicas:

El código cliente no debe utilizar operadores de instanciación directa para crear los perfiles, sino que debe invocar un método de fábrica abstracto o virtual.

Las clases creadoras concretas deben retornar el tipo de perfil correspondiente a su especialidad.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se utilizó el patrón Factory Method para separar la lógica de creación de los perfiles de usuario del código principal de la aplicación.

La clase abstracta CreadorPerfil declara el método crearPerfil(), mientras que las clases CreadorEstudiante y CreadorDocente implementan ese método para generar sus respectivos perfiles.

De esta manera, el sistema puede incorporar nuevos tipos de perfiles sin modificar directamente la lógica de creación existente.

Código Clave:

Sistema Funcionando:

<img width="326" height="313" alt="image" src="https://github.com/user-attachments/assets/d82a5dee-7b6d-4382-b8b1-5c25b98549fa" />
<img width="435" height="527" alt="image" src="https://github.com/user-attachments/assets/c45e9e10-167f-4c89-bdf9-743c5b7b0b18" />

DiagramaUML:

<img width="662" height="635" alt="diagrama-uml-Generador_Básico_de_Perfiles_de_Usuario" src="https://github.com/user-attachments/assets/08a27a86-025b-4fbf-a520-115627ab7a39" />

MAIN:

<img width="663" height="572" alt="image" src="https://github.com/user-attachments/assets/2b05cbf5-b15c-439b-bd66-05886dd38d30" />
<img width="642" height="570" alt="image" src="https://github.com/user-attachments/assets/b27011c2-a713-4114-b8c1-760975eb4f95" />

creadordocente:

<img width="632" height="212" alt="image" src="https://github.com/user-attachments/assets/85576d15-9160-4f06-885e-c4e8fe176deb" />

creadorestudiante:

<img width="596" height="210" alt="image" src="https://github.com/user-attachments/assets/3d276a9e-99ed-4476-a33c-3b3a87f91145" />

creadorperfil:

<img width="607" height="298" alt="image" src="https://github.com/user-attachments/assets/8798b54f-a25c-4a77-9de2-fe5266ae6e63" />

perfildocente:

<img width="631" height="565" alt="image" src="https://github.com/user-attachments/assets/5f4c103a-0b64-485e-8a42-c30f60b11b75" />
<img width="582" height="268" alt="image" src="https://github.com/user-attachments/assets/5031b84f-9ff2-4f0b-9d86-1976ba57948c" />

perfilestudiante:

<img width="677" height="568" alt="image" src="https://github.com/user-attachments/assets/195f9151-a260-420a-ba97-832139647865" />
<img width="613" height="285" alt="image" src="https://github.com/user-attachments/assets/57fd3f97-3db0-4e2f-a3ab-cb07ac2fd802" />

perfilusuario:

<img width="628" height="224" alt="image" src="https://github.com/user-attachments/assets/55306175-6042-49f6-89e0-feff27ee9444" />

