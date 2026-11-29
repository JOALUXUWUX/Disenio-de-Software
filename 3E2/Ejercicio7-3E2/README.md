Ejercicio 7: Generador de Componentes de Interfaz Gráfica Minimalista

Contexto del problema: Un framework gráfico ligero necesita renderizar componentes de interfaz (como Botones Interactivos y Etiquetas de Texto) adaptados visualmente a diferentes resoluciones de pantalla (modo Escritorio y modo Dispositivo Móvil).

Objetivo de aprendizaje: Implementar un Factory Method que coordine la creación de familias de objetos visuales coherentes bajo un entorno con reglas de diseño específicas.

Requisitos funcionales:

Crear componentes gráficos que respondan a eventos de interacción según el modo de pantalla activo.

Asegurar que la factoría construya exclusivamente elementos visuales compatibles entre sí para mantener la coherencia estética.

Restricciones técnicas:

La estructura creadora debe garantizar que los componentes generados mantengan un contrato estricto de renderizado.

Las subclases creadoras deben especializarse en producir componentes con propiedades geométricas homogéneas.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en métodos especializados definidos por una clase creadora.

En este proyecto, CreadorInterfaz establece los métodos de fábrica para generar botones y etiquetas. Las clases CreadorEscritorio y CreadorMovil implementan estos métodos y determinan qué componentes concretos deben crearse.

De esta manera, el programa puede generar diferentes tipos de interfaces sin que la clase principal tenga que conocer los detalles de construcción de cada componente.

Codigo Clave:

SISTEMA FUNCINANDO:

<img width="449" height="424" alt="image" src="https://github.com/user-attachments/assets/2c613620-11e3-474f-9335-5554615439fd" />
<img width="419" height="491" alt="image" src="https://github.com/user-attachments/assets/2e10cb21-8cf5-4b0e-ba1c-11671cc4e72a" />
<img width="408" height="498" alt="image" src="https://github.com/user-attachments/assets/7741283d-b691-49d0-bef2-732a36eabe74" />

DiagramaUML:

<img width="807" height="723" alt="diagrama-uml-Ejercicio_7___Generador_de_Componentes_de_Interfaz_Grafica" src="https://github.com/user-attachments/assets/471f4809-a98a-423e-ae53-8765aec756a9" />

MAIN:

<img width="749" height="580" alt="image" src="https://github.com/user-attachments/assets/e343a4c1-049f-4db4-b330-4b03c9dbe829" />
<img width="772" height="525" alt="image" src="https://github.com/user-attachments/assets/746c8b93-ee29-4282-9bf0-9c916747381d" />
<img width="840" height="419" alt="image" src="https://github.com/user-attachments/assets/cc20adfb-2656-481a-9fe5-e034cc7d585c" />
