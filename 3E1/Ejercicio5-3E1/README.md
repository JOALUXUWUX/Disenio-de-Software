Ejercicio 5: Generador de Personajes para Videojuego de Rol

Contexto del problema: Un videojuego de rol permite a los jugadores seleccionar diferentes clases de personajes (como Guerreros, Magos y Arqueros), cada uno con estadísticas iniciales, atributos de combate y equipamiento predeterminado característico.

Objetivo de aprendizaje: Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.

Requisitos funcionales:

Instanciar personajes con atributos de vida, ataque y defensa específicos según la clase seleccionada.

Proveer un método de fábrica que construya el personaje y le asigne automáticamente su arma inicial correspondiente.

Restricciones técnicas:

La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales gigantescos en el cliente.

El código cliente debe solicitar la creación del personaje únicamente indicando el tipo deseado a la estructura creadora.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method se aplica mediante el método crearPersonaje(), definido en la clase abstracta CreadorPersonaje.

Cada creador concreto implementa este método y se encarga de construir un personaje específico, asignándole sus estadísticas y su arma correspondiente.

La clase FabricaPersonajes centraliza la selección del creador, mientras que Main solicita la creación del personaje y trabaja con la interfaz Personaje.

De esta manera, el código cliente no necesita conocer los detalles internos de construcción de cada personaje.

Código Clave

Sistema Funcionando:

<img width="299" height="398" alt="image" src="https://github.com/user-attachments/assets/f7dae4d3-e9f0-47f0-b8a7-19f1cb7105e2" />

DiagramaUML:

<img width="918" height="1082" alt="diagrama-uml-Ejercicio_5___Generador_de_Personajes" src="https://github.com/user-attachments/assets/700a427e-4983-4a5f-9737-8f2e2da514fd" />

Main:

<img width="685" height="567" alt="image" src="https://github.com/user-attachments/assets/63d8a534-e681-4418-8d7c-ebae1b922c6a" />
<img width="578" height="239" alt="image" src="https://github.com/user-attachments/assets/a4b5cf80-aa35-4b49-a409-14f81ff7fa8c" />

Personajes:

<img width="563" height="223" alt="image" src="https://github.com/user-attachments/assets/ff8ffc14-618d-4c75-9f09-5542fcbdc491" />

FabricaPersonajes:

<img width="726" height="269" alt="image" src="https://github.com/user-attachments/assets/524a369c-4b61-4563-8dc5-3755ad78c858" />

CreadorPersonajes:

<img width="656" height="106" alt="image" src="https://github.com/user-attachments/assets/b6f537aa-8a8d-41c2-ad15-9d7902011ed3" />

Arma:

<img width="492" height="127" alt="image" src="https://github.com/user-attachments/assets/3aa69b94-49b7-4521-825f-91ade1fd7664" />


CreadorARQUERO:

<img width="674" height="196" alt="image" src="https://github.com/user-attachments/assets/ddf140be-ecd0-4203-8c81-17867c901278" />

Arquero:

<img width="682" height="535" alt="image" src="https://github.com/user-attachments/assets/669df4a3-6af1-4879-aa47-9f3f41a588b6" />
<img width="623" height="261" alt="image" src="https://github.com/user-attachments/assets/89743e10-3252-4d1d-90c4-e155f7392ca9" />

Arco:

<img width="735" height="179" alt="image" src="https://github.com/user-attachments/assets/f48bb63d-bf6d-4ccd-b788-f7ec4da2eed5" />

CreadorGuerrero:

<img width="756" height="179" alt="image" src="https://github.com/user-attachments/assets/cf6460c0-5948-4f53-b456-48de8fb5a128" />

Guerrero:

<img width="699" height="524" alt="image" src="https://github.com/user-attachments/assets/79ebabd1-370c-4e34-8676-1b289bcc6ac7" />
<img width="696" height="312" alt="image" src="https://github.com/user-attachments/assets/2efd780f-a072-4612-b414-adcdd676ad31" />

Espada:

<img width="791" height="167" alt="image" src="https://github.com/user-attachments/assets/e81210dc-c603-420e-a8ca-e52ca383b3d2" />

CreadorMago:

<img width="745" height="177" alt="image" src="https://github.com/user-attachments/assets/bc05c9ca-9193-4500-887c-7996d658c143" />

Mago:

<img width="689" height="538" alt="image" src="https://github.com/user-attachments/assets/55411b7b-5688-4570-8c3a-ad100289fe47" />
<img width="617" height="231" alt="image" src="https://github.com/user-attachments/assets/95caf38e-56eb-49ae-b5e3-bfabe5c07f4d" />

BastonMagico:

<img width="783" height="178" alt="image" src="https://github.com/user-attachments/assets/dbf2e2eb-b502-488e-aee4-cdd97dd9edf0" />
