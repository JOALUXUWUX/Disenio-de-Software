Ejercicio 7: Sistema de Suscripción a Canales de Noticias Digitales

Contexto del problema: Un portal de noticias en línea permite a los lectores suscribirse a diferentes categorías temáticas (Tecnología, Deportes, Economía). Cuando un redactor publica un artículo nuevo, solo los usuarios suscritos a esa categoría temática específica deben recibir la notificación en su bandeja de avisos.

Objetivo de aprendizaje: Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples tópicos de interés.

Requisitos funcionales:

Permitir que los usuarios se suscriban o cancelen su suscripción a categorías de noticias particulares.

Publicar un nuevo artículo especificando su categoría y asegurar que solo los usuarios registrados en ese tópico reciban el aviso.

Restricciones técnicas:

El sistema central de publicaciones debe actuar como un intermediario o gestor de eventos filtrados por clave temática.

Los clientes observadores deben implementar una interfaz unificada que reciba el objeto de la noticia publicada.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer permite establecer una relación de suscripción entre un objeto principal y múltiples observadores.

En este proyecto, el sistema de publicaciones actúa como sujeto concreto y administra los usuarios registrados en cada categoría temática.

A diferencia de una implementación tradicional donde todos los observadores reciben las mismas actualizaciones, esta solución incorpora un mecanismo de filtrado por categoría.

Cuando se publica una noticia, el sistema consulta la lista de suscriptores correspondiente a su categoría y notifica únicamente a esos usuarios.

Código Clave:

SISTEMA FUNCIONANDO:

<img width="478" height="441" alt="image" src="https://github.com/user-attachments/assets/b1f77915-0786-484c-8c0b-6b21158f7fba" />
<img width="613" height="468" alt="image" src="https://github.com/user-attachments/assets/c2baa058-ee9d-452f-a330-41a08e2f7942" />
<img width="546" height="500" alt="image" src="https://github.com/user-attachments/assets/4ee00663-b09e-4506-b30e-e80ee88d2870" />
<img width="465" height="428" alt="image" src="https://github.com/user-attachments/assets/d597aef9-1ac2-432d-8f31-9bbde9b84138" />
<img width="577" height="361" alt="image" src="https://github.com/user-attachments/assets/79a4ed15-4e0c-4405-a058-917e785e1ad1" />

DIAGRAMAUML:

<img width="1129" height="1159" alt="diagrama-uml-Ejercicio_7___Sistema_de_Suscripcion_a_Canales_de_Noticias" src="https://github.com/user-attachments/assets/6c8f10c2-dbdb-4fe3-afc9-2107fa013577" />

MAIN:

<img width="777" height="597" alt="image" src="https://github.com/user-attachments/assets/cdb0bd0e-ec4c-4f0c-a174-5ab2391fc5b8" />
<img width="801" height="494" alt="image" src="https://github.com/user-attachments/assets/a5ecb389-f80c-446d-8c66-06bdc906ac22" />
<img width="843" height="372" alt="image" src="https://github.com/user-attachments/assets/f095661c-38a4-4d00-95ec-ba83612758c3" />
