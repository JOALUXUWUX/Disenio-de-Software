Ejercicio 2: Creador de Conexiones a Repositorios de Archivos

Contexto del problema: Una aplicación de escritorio permite almacenar archivos multimedia ya sea en el disco local o en un servidor en la nube, requiriendo un punto de creación unificado para los servicios de almacenamiento según la preferencia del usuario.

Objetivo de aprendizaje: Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.

Requisitos funcionales:

Proveer una interfaz de almacenamiento genérica que declare métodos para guardar y recuperar archivos.

Implementar creadores específicos para almacenamiento local y almacenamiento en la nube que devuelvan su respectivo conector configurado.

Restricciones técnicas:

La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que gestiona los archivos.

Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar el conector adecuado.

Resolucion
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se utilizó el patrón Factory Method para delegar la creación de los conectores de almacenamiento en clases creadoras especializadas.

La clase abstracta CreadorAlmacenamiento declara el método crearAlmacenamiento(), que es implementado por CreadorLocal y CreadorNube.

Cada creador concreto devuelve una implementación diferente de la interfaz Almacenamiento, permitiendo que el resto del sistema trabaje sin conocer los detalles de construcción.

Código Clave

Sistema Funcionando:

<img width="426" height="383" alt="image" src="https://github.com/user-attachments/assets/155ecb82-b584-4970-99cc-f5b14707b270" />
<img width="483" height="346" alt="image" src="https://github.com/user-attachments/assets/18761edb-feb2-4101-a380-56b03e482a56" />
<img width="533" height="377" alt="image" src="https://github.com/user-attachments/assets/c79c496a-fe5d-49cb-90cb-27a754b5f5e2" />
<img width="436" height="525" alt="image" src="https://github.com/user-attachments/assets/a682fe4d-50f5-449a-8a00-2969d50e641f" />

DiagramaUML:

<img width="1091" height="704" alt="diagrama-uml-Creador_de_Conexiones_a_Repositorios_de_Archivos" src="https://github.com/user-attachments/assets/c46fc03a-9f93-4b94-bf2b-9d35263de115" />

Main:

<img width="784" height="592" alt="image" src="https://github.com/user-attachments/assets/43ee4e19-fbf9-4ca6-acd3-b3721479e934" />
<img width="749" height="533" alt="image" src="https://github.com/user-attachments/assets/997e1ec2-2e31-412a-a4d3-7581de322fc4" />
<img width="718" height="564" alt="image" src="https://github.com/user-attachments/assets/fc5d42a5-1beb-4d55-8e5b-ae09e5bbc48d" />
<img width="729" height="564" alt="image" src="https://github.com/user-attachments/assets/cd9a3a91-9c67-40a2-9200-6b3994fb8f8e" />

Almacenamiento:

<img width="707" height="142" alt="image" src="https://github.com/user-attachments/assets/c6934455-fff6-413c-aa25-87dd32782084" />

Almacenamientolocal:

<img width="766" height="565" alt="image" src="https://github.com/user-attachments/assets/6f1bed0a-bd85-4e5c-9411-1195c047ab8d" />
<img width="773" height="313" alt="image" src="https://github.com/user-attachments/assets/52edf7f8-154c-48db-bd9c-f2b36c00b9b4" />

AlmacenamientoNube:

<img width="727" height="569" alt="image" src="https://github.com/user-attachments/assets/fea63348-f93d-45a1-b777-42410dddc7ad" />
<img width="842" height="311" alt="image" src="https://github.com/user-attachments/assets/e15371e2-6b13-4590-a1ca-6b7feea1699f" />

CreadorAlmacenamiento:

<img width="792" height="264" alt="image" src="https://github.com/user-attachments/assets/3fbefdfb-38e6-403a-a360-f3b841cd4368" />

CreadorLocal:

<img width="679" height="352" alt="image" src="https://github.com/user-attachments/assets/105f0b41-4b71-4905-9578-98661be2a018" />

CradorNube:

<img width="632" height="357" alt="image" src="https://github.com/user-attachments/assets/a34414ea-7d30-4abe-bac8-d97214a8cd04" />

GestorArchivos:

<img width="775" height="560" alt="image" src="https://github.com/user-attachments/assets/92f217df-5ec7-4b1f-9e3d-da86830fcdfe" />
<img width="749" height="343" alt="image" src="https://github.com/user-attachments/assets/90ab246d-cfcd-4476-9448-eb4db21f7f4f" />

