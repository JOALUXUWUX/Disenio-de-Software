Ejercicio 5: Generador de Enemigos para Videojuego de Acción

Contexto del problema: Un videojuego de disparos en primera persona genera dinámicamente diferentes tipos de enemigos (como Soldados Rasos y Drones de Combate) en función del nivel de dificultad seleccionado por el jugador, cada uno con atributos de resistencia y velocidad propios.

Objetivo de aprendizaje: Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.

Requisitos funcionales:

Instanciar enemigos con atributos de salud, daño de ataque y velocidad específicos según el tipo seleccionado.

Proveer un método de fábrica que construya el enemigo y le asigne automáticamente su comportamiento táctico inicial.

Restricciones técnicas:

La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales en el cliente.

El código cliente debe solicitar la creación del enemigo únicamente indicando el tipo deseado a la estructura creadora.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Factory Method, separando la creación de los enemigos de su utilización.

La clase abstracta Enemigo representa el producto general y contiene los atributos comunes:

Salud.

Daño de ataque.

Velocidad.

Comportamiento táctico inicial.

Las clases SoldadoRaso y DroneCombate representan los productos concretos. Cada una establece sus propios valores iniciales y define su tipo de enemigo.

La clase abstracta CreadorEnemigo declara el método de fábrica crearEnemigo() y proporciona el método generarEnemigo(), que crea el enemigo, muestra su información y ejecuta su táctica inicial.

Los creadores concretos CreadorSoldado y CreadorDrone implementan el método de fábrica para producir el tipo de enemigo correspondiente.

Finalmente, Main permite seleccionar el tipo de enemigo mediante un menú y utiliza el creador correspondiente para generarlo.

Código Clave

Sistema Funcionando:

<img width="591" height="332" alt="image" src="https://github.com/user-attachments/assets/df78c412-739a-41e8-8fbb-4ac05063ee23" />
<img width="612" height="477" alt="image" src="https://github.com/user-attachments/assets/db0b4e3e-8d15-4578-8a50-c5611b324768" />

DiagramaUML:

<img width="640" height="545" alt="diagrama-uml-Generador_de_Enemigos___Factory_Method" src="https://github.com/user-attachments/assets/fdadbd2f-8b3e-4982-8dc1-ecf721ff2209" />

Main:

<img width="827" height="517" alt="image" src="https://github.com/user-attachments/assets/4898a930-5518-4228-b02e-dc3e70376762" />
<img width="830" height="561" alt="image" src="https://github.com/user-attachments/assets/641a4686-1686-4e3f-9450-21cb451caf28" />
