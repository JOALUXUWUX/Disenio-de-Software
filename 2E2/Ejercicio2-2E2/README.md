Ejercicio 2: Registro Centralizado de Actividades de la Biblioteca

Contexto del problema: Los sectores de préstamos, devoluciones y atención a socios registran sus actividades por separado. Esto dificulta reconstruir qué operaciones se realizaron y en qué orden. La biblioteca necesita un registro compartido durante la ejecución de la aplicación.

Objetivo de aprendizaje: Utilizar Singleton para centralizar la incorporación y consulta de eventos provenientes de distintos módulos.

Requisitos funcionales:

Registrar actividades con fecha, hora, sector y descripción.

Consultar el historial completo en el orden de incorporación.

Filtrar las actividades por sector.

Mostrar la cantidad total de eventos registrados.

Restricciones técnicas:

Debe existir una única instancia del registro de actividades.

Los tres sectores deben incorporar eventos al mismo registro.

La colección interna debe ser privada y no debe poder modificarse directamente desde las consultas.

No se permite resolver el ejercicio mediante una clase compuesta únicamente por métodos y atributos estáticos.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton mediante la clase RegistroActividades, cuyo constructor es privado y cuya instancia se crea cuando se solicita por primera vez mediante el método getInstancia().

Además, se utilizaron métodos sincronizados para proteger la creación de la instancia y el acceso a la colección de eventos.

Código Clave

Sistema Funcionando:

<img width="943" height="547" alt="image" src="https://github.com/user-attachments/assets/338e5787-5825-42fe-b355-fdc77b0bb4d9" />

DiagramaUML:

<img width="1244" height="888" alt="diagrama-uml" src="https://github.com/user-attachments/assets/0592e9e7-56f2-47af-be5b-9a60cc8496e0" />

Main:

<img width="793" height="621" alt="image" src="https://github.com/user-attachments/assets/45e43323-8b9a-43c0-92a4-70903548b408" />
<img width="733" height="566" alt="image" src="https://github.com/user-attachments/assets/c1ec7e8d-b44a-4b81-8d71-674b04fadd67" />

Evento:

<img width="866" height="595" alt="image" src="https://github.com/user-attachments/assets/064343f3-a3a1-4a51-b63e-0e07412a7c71" />
<img width="898" height="499" alt="image" src="https://github.com/user-attachments/assets/e36bc36f-c0a4-409a-823a-e96352bd3fea" />

ModuloAtencionSocios:

<img width="722" height="356" alt="image" src="https://github.com/user-attachments/assets/62895e1b-9904-48f8-9aaf-a5f2fae150ad" />

ModuloDevoluciones:

<img width="752" height="339" alt="image" src="https://github.com/user-attachments/assets/380260c0-0c9f-4a15-8a23-e3c94f8049e2" />

ModuloPrestamos:

<img width="736" height="357" alt="image" src="https://github.com/user-attachments/assets/72149bb6-cf3b-486f-8cf2-8604e057149d" />

RegistroActividades:

<img width="850" height="607" alt="image" src="https://github.com/user-attachments/assets/7bd16edd-3fd3-45b6-988d-45612719a6a5" />
<img width="802" height="575" alt="image" src="https://github.com/user-attachments/assets/0eb632fe-8ec5-4767-912f-0e1550f0c40c" />
<img width="796" height="505" alt="image" src="https://github.com/user-attachments/assets/d2671983-e8ae-4a8c-8ee2-510d9c814e47" />
