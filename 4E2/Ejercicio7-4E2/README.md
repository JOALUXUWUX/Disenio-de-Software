Ejercicio 7: Sistema de Suscripción a Canales de Video Streaming

Contexto del problema: Una plataforma de contenidos multimedia permite a los usuarios suscribirse a canales de creadores independientes. Cuando un creador sube un nuevo video, solo los usuarios que forman parte de la lista de seguidores de ese canal específico deben recibir una alerta emergente.

Objetivo de aprendizaje: Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples canales independientes.

Requisitos funcionales:

Permitir que los usuarios se suscriban o cancelen su suscripción a canales de video particulares.

Publicar un nuevo contenido especificando el identificador del canal y asegurar que solo los usuarios registrados en dicho canal reciban la alerta.

Restricciones técnicas:

El sistema de canales debe actuar como un gestor de eventos indexados por identificador de emisor.

Los clientes observadores deben implementar una interfaz unificada que reciba los metadatos del video publicado.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Durante la ejecución se crean tres canales:

Tecnología.

Videojuegos.

Cocina.

Luego se registran diferentes usuarios y se realizan suscripciones:

Ana se suscribe a Tecnología y Videojuegos.

Lucas se suscribe a Videojuegos.

Martín se suscribe a Cocina.

Cuando un creador publica un video, el canal correspondiente notifica únicamente a sus seguidores.

Posteriormente, Ana cancela su suscripción al canal Videojuegos. Cuando se publica otro video en ese canal, Ana deja de recibir notificaciones, mientras que Lucas continúa recibiéndolas.

Esto demuestra que las suscripciones pueden modificarse durante la ejecución y que las notificaciones se distribuyen selectivamente.

CÓDIGO CLAVE

SISTEMA FUNCIONANDO:

<img width="497" height="448" alt="image" src="https://github.com/user-attachments/assets/f8c2dccc-3e28-4e8e-b4ca-8ddd6bd04a2c" />
<img width="561" height="521" alt="image" src="https://github.com/user-attachments/assets/43d86825-cb82-4ab0-812c-e8631884eb79" />
<img width="522" height="519" alt="image" src="https://github.com/user-attachments/assets/0039d349-1c95-4b63-9630-392320405494" />
<img width="556" height="427" alt="image" src="https://github.com/user-attachments/assets/1bd8e17f-df94-4c63-ae75-a502c5063c1e" />

DIAGRAMAUML:

<img width="913" height="1036" alt="diagrama-uml-Sistema_de_Suscripción_a_Canales_de_Video_Streaming" src="https://github.com/user-attachments/assets/1e0a7228-9fe0-45ec-b880-f10f662827ca" />

MAIN:

<img width="715" height="608" alt="image" src="https://github.com/user-attachments/assets/758f750a-faff-43c7-a145-60e7bfa9d3ba" />
<img width="770" height="532" alt="image" src="https://github.com/user-attachments/assets/cb732337-60c3-448a-9242-e05e58fdfe78" />
<img width="709" height="556" alt="image" src="https://github.com/user-attachments/assets/b9d22eb8-904e-4fee-9ac9-9f4ec685e97c" />
<img width="771" height="327" alt="image" src="https://github.com/user-attachments/assets/8724f1df-dc27-4c99-b566-abb356414751" />
