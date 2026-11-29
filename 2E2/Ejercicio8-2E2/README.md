Ejercicio 8: Registro Compartido de Movimientos de Insumos

Contexto del problema: Los sectores de depósito, consultorios y laboratorio registran por separado los movimientos de insumos. La administración necesita consultar un historial unificado para identificar entradas, salidas y sectores responsables.

Objetivo de aprendizaje: Centralizar información mediante Singleton y proteger la integridad de un registro compartido.

Requisitos funcionales:

Registrar movimientos con código de insumo, tipo de movimiento, cantidad, sector y fecha.

Admitir movimientos de entrada y salida.

Consultar el historial completo o filtrarlo por insumo y sector.

Calcular el saldo de cada insumo a partir de sus movimientos.

Restricciones técnicas:

Debe existir una única instancia del registro durante la ejecución.

Los tres sectores deben utilizar el mismo objeto.

Las cantidades deben ser positivas y las salidas no pueden superar el saldo disponible.

Los movimientos registrados no deben poder editarse ni eliminarse desde el código cliente.

El saldo inicial de cada insumo debe incorporarse mediante un movimiento de entrada.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton Lazy, que garantiza que la clase RegistroInsumos tenga una única instancia compartida por todos los sectores.

El registro central administra el historial de movimientos y calcula el saldo disponible de cada insumo a partir de las entradas y salidas registradas.

Además, se utilizaron métodos sincronizados para proteger las operaciones y evitar inconsistencias en el registro compartido.

Código Clave

Sistema Funcionando:

<img width="492" height="389" alt="image" src="https://github.com/user-attachments/assets/68a2d8c1-0fa8-47be-9718-795483055eee" />
<img width="904" height="487" alt="image" src="https://github.com/user-attachments/assets/223d1b06-447b-42e0-96f3-e5309d8a614c" />
<img width="892" height="344" alt="image" src="https://github.com/user-attachments/assets/371e91ec-b115-4c4a-8778-c30e96363dd3" />

DiagramaUML:

<img width="715" height="1201" alt="diagrama-uml-Ejercicio_8___Registro_Compartido_de_Movimientos_de_Insumos" src="https://github.com/user-attachments/assets/276a89a1-a990-4c30-86c5-e65b61711939" />

MAIN:

<img width="734" height="586" alt="image" src="https://github.com/user-attachments/assets/ef5c5d49-c068-4d28-ad51-547e4858091a" />
<img width="745" height="520" alt="image" src="https://github.com/user-attachments/assets/0ecfcac8-8815-4c3b-aa08-ebd0aa34876f" />
<img width="629" height="222" alt="image" src="https://github.com/user-attachments/assets/65099735-bde2-41bc-986a-b3299b5a4a13" />

Movimiento:

<img width="913" height="536" alt="image" src="https://github.com/user-attachments/assets/c7217fc6-dbd5-4e06-8a1c-67678814942f" />
<img width="538" height="455" alt="image" src="https://github.com/user-attachments/assets/7f2162dd-b732-4494-8318-60fa8d13c339" />
<img width="572" height="247" alt="image" src="https://github.com/user-attachments/assets/c965afcb-dc27-4ee5-89b1-7dcaa299eb60" />

RegistroInsumos:

<img width="712" height="481" alt="image" src="https://github.com/user-attachments/assets/d536eb34-e3e0-4ed3-b131-9f581e52e037" />
<img width="891" height="561" alt="image" src="https://github.com/user-attachments/assets/a2183197-6604-4d22-a571-f10ccbfb110b" />
<img width="822" height="539" alt="image" src="https://github.com/user-attachments/assets/97bdd200-05fc-4209-8a76-bd902fdea9b3" />
<img width="804" height="522" alt="image" src="https://github.com/user-attachments/assets/1ad37398-c762-4b14-895d-088cf740ff63" />
<img width="807" height="534" alt="image" src="https://github.com/user-attachments/assets/60aa4955-aeaa-4d58-bb9c-b04e890395b7" />
<img width="879" height="240" alt="image" src="https://github.com/user-attachments/assets/625ce42e-1abf-47f4-949a-7f6b411bc168" />

SectorHospital:

<img width="886" height="621" alt="image" src="https://github.com/user-attachments/assets/0e2aa52d-9d14-43bd-b04a-5d038206d659" />
