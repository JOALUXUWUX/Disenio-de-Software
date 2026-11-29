Ejercicio 6: Gestor de Temas y Apariencia Visual

Contexto del problema: Una aplicación de productividad permite alternar dinámicamente entre el tema visual claro y el tema oscuro. Todos los componentes de la interfaz gráfica distribuidos en diferentes vistas deben actualizar sus colores simultáneamente al cambiar la preferencia del usuario.

Objetivo de aprendizaje: Manejar la propagación de estados globales de la interfaz mediante un punto centralizado de acceso.

Requisitos funcionales:

Mantener el estado actual del tema visual de la aplicación (Claro u Oscuro).

Permitir cambiar el tema activo y consultar su valor desde cualquier vista o componente visual.

Restricciones técnicas:

La clase gestora de temas debe implementar el patrón Singleton asegurando que el estado visual no se fragmente entre diferentes vistas o ventanas.

Los atributos de configuración de colores deben ser modificables únicamente a través de métodos controlados de la clase única.

RESOLUCION:
Patrón de diseño:Singleton
Lenguaje de Programación: JAVA
Explicacion de la aplicación:
La clase GestorTemas administra el tema actual y los colores correspondientes.

Al iniciar la aplicación, se establece automáticamente el tema Claro, con fondo blanco y texto negro.

Cuando se cambia al tema Oscuro, los colores se actualizan a fondo gris oscuro y texto blanco. Estos cambios pueden consultarse desde cualquier referencia obtenida mediante getInstance().

También se incorporó una validación para impedir que se establezcan temas diferentes de Claro u Oscuro.

Código Clave:

Sistema Funcionando:

<img width="462" height="489" alt="image" src="https://github.com/user-attachments/assets/8f721862-c0b1-4b41-96d3-ad0cd6c49c08" /><img width="436" height="329" alt="image" src="https://github.com/user-attachments/assets/1a69c3d7-3071-4eed-8a38-c2701902e6d8" />

Diagrama UML:

<img width="485" height="576" alt="diagrama-uml" src="https://github.com/user-attachments/assets/864d37c3-20a9-46a1-9080-f934fa28e9eb" />

GestorTemas:

<img width="706" height="617" alt="image" src="https://github.com/user-attachments/assets/b24d904b-674b-4228-9cf4-414cada43497" /><img width="917" height="534" alt="image" src="https://github.com/user-attachments/assets/7c9b8fba-342b-4937-9252-fc08f1e5d291" /><img width="653" height="498" alt="image" src="https://github.com/user-attachments/assets/4bcb1052-5f58-423f-95c4-af35846d3fcd" />

Main:

<img width="993" height="611" alt="image" src="https://github.com/user-attachments/assets/9bfcd60d-bb7a-4e77-a999-2851e0cc5904" />
<img width="750" height="243" alt="image" src="https://github.com/user-attachments/assets/ee6e6b04-960e-4c8c-bbe1-2a54026408f4" />
