
Ejercicio 7: Generador de Elementos de Interfaz Gráfica Adaptativa

Contexto del problema: Un framework de desarrollo visual necesita renderizar componentes de interfaz (como Botones y Campos de Texto) adaptados visualmente al sistema operativo subyacente (estilo Oscuro de Escritorio o estilo Minimalista Móvil).

Objetivo de aprendizaje: Implementar un Factory Method que coordine la creación de familias de objetos visuales coherentes bajo un entorno con reglas de diseño específicas.

Requisitos funcionales:

Crear componentes gráficos interactivos que respondan a eventos de pulsación o escritura según el tema visual activo.

Asegurar que la factoría construya exclusivamente elementos visuales compatibles entre sí para evitar mezclas de estilos en pantalla.

Restricciones técnicas:

La estructura creadora debe garantizar que los componentes generados mantengan un contrato estricto de renderizado gráfico.

Las subclases creadoras deben especializarse en producir componentes con propiedades estéticas homogéneas

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se utilizó el patrón Factory Method para separar la creación de los componentes gráficos de su utilización.

La interfaz ComponenteUI establece un contrato común mediante los métodos renderizar() e interactuar().

La clase abstracta CreadorInterfaz define el método de fábrica crearComponente(), que es implementado por los creadores concretos.

Los creadores CreadorEscritorio y CreadorMovil generan componentes correspondientes a sus respectivos estilos visuales.

La enumeración TipoComponente permite identificar si se necesita crear un botón o un campo de texto.

Código Clave

SISTEMA FUNCIONANDO:

<img width="530" height="336" alt="image" src="https://github.com/user-attachments/assets/e6156a58-9ca4-4b17-a559-12a38355006c" />

DiagramaUML:

<img width="1266" height="601" alt="diagrama-uml-Ejercicio_7___Generador_de_Interfaz_Adaptativa" src="https://github.com/user-attachments/assets/fc2eec24-fd3d-452d-95ac-2efd9a581dc1" />


MAIN:

<img width="650" height="607" alt="image" src="https://github.com/user-attachments/assets/a94d5a27-82de-43de-a25a-b94170833a0c" />
<img width="782" height="404" alt="image" src="https://github.com/user-attachments/assets/a7e55e08-e852-45cc-878e-1fdfdf2d98a2" />

BotonMinimalista:

<img width="827" height="305" alt="image" src="https://github.com/user-attachments/assets/38836bd8-c907-4b9f-a17c-cbd7f236d979" />

BotonOscuro:

<img width="823" height="297" alt="image" src="https://github.com/user-attachments/assets/d4028e94-22f7-4213-b05c-92ded0371b1f" />

CampoTextoMinimalista:

<img width="791" height="373" alt="image" src="https://github.com/user-attachments/assets/759392a4-5bf7-4c3c-a146-8e19ba3a0c97" />

CampoTextoOscuro:

<img width="803" height="370" alt="image" src="https://github.com/user-attachments/assets/6ed791c5-4bb7-47b8-a6aa-e36d6df7e21c" />

ComponenteUI:

<img width="650" height="136" alt="image" src="https://github.com/user-attachments/assets/91483c2d-4ac4-4ac3-9dc7-c9ca29195eda" />

CreadorEscritorio:

<img width="709" height="260" alt="image" src="https://github.com/user-attachments/assets/23297a2b-b688-41ce-b162-3299f05cf40d" />

CreadorInterfaz:

<img width="774" height="128" alt="image" src="https://github.com/user-attachments/assets/0a68dd23-b95b-4394-8a1f-2f7881c49031" />

CreadorMovil:

<img width="643" height="263" alt="image" src="https://github.com/user-attachments/assets/588d1233-00a9-479d-adcf-89179550fb5b" />

TipoComponente:

<img width="426" height="151" alt="image" src="https://github.com/user-attachments/assets/89d22121-42d6-4355-853e-9bb24ba66231" />
