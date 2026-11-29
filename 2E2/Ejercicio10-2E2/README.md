Ejercicio 10: Administrador Concurrente de Turnos de Consultorio

Contexto del problema: Un hospital permite solicitar turnos desde recepción y desde un puesto de autoservicio. Ambos componentes se simulan dentro de una misma aplicación. Cuando consultan simultáneamente la disponibilidad de un profesional, pueden asignar el mismo horario a dos pacientes.

Objetivo de aprendizaje: Integrar Singleton, estado compartido y operaciones atómicas para evitar asignaciones duplicadas.

Requisitos funcionales:

Cargar una agenda de horarios disponibles por profesional y fecha.

Reservar un turno indicando paciente, profesional, fecha y horario.

Rechazar solicitudes para horarios ya ocupados.

Cancelar turnos y liberar el horario correspondiente.

Consultar la agenda actualizada desde ambos componentes.

Restricciones técnicas:

Debe existir una única instancia del administrador de turnos, creada de forma segura ante concurrencia.

La verificación de disponibilidad y la asignación deben ejecutarse como una operación atómica.

Se debe simular que al menos veinte hilos intentan reservar el mismo turno.

Solo una de esas solicitudes debe resultar exitosa.

Cancelar un turno inexistente no debe modificar la agenda.

Se deben utilizar datos ficticios de pacientes y mantener toda la simulación dentro de un único proceso.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton mediante la técnica Initialization-on-demand holder. Esta técnica permite crear la instancia únicamente cuando se solicita por primera vez y garantiza su inicialización segura en un entorno concurrente.

Las operaciones que modifican o consultan el estado compartido utilizan synchronized, evitando que dos hilos puedan reservar simultáneamente el mismo horario.

Código Clave

Sistema Funcionando:

<img width="548" height="460" alt="image" src="https://github.com/user-attachments/assets/bbd3a9a2-96eb-4044-81fe-9157780e5712" />
<img width="1089" height="533" alt="image" src="https://github.com/user-attachments/assets/9ae8d86d-f70e-40cb-bd47-a2dede265421" />
<img width="471" height="495" alt="image" src="https://github.com/user-attachments/assets/62001774-3ff3-4fba-9788-bfbd43ad7712" />

Main:

<img width="807" height="584" alt="image" src="https://github.com/user-attachments/assets/881adf61-c7b2-4046-82d7-49071c121c49" />
<img width="815" height="528" alt="image" src="https://github.com/user-attachments/assets/9d65754e-bd0c-4cd3-bc1e-7631701e5f34" />
<img width="753" height="551" alt="image" src="https://github.com/user-attachments/assets/55f08b5e-3649-4c75-93d3-df53a809b514" />
<img width="710" height="555" alt="image" src="https://github.com/user-attachments/assets/05f16686-e37d-48f7-9dae-85dde0fe7b04" />
<img width="752" height="549" alt="image" src="https://github.com/user-attachments/assets/4058c5d1-1962-425a-85a3-c89dee797ad0" />

AdministradorTurnos:

<img width="834" height="525" alt="image" src="https://github.com/user-attachments/assets/50f4c1f8-7b8a-4720-b6ec-e455a3455a78" />
<img width="964" height="553" alt="image" src="https://github.com/user-attachments/assets/d8512994-44d4-4866-8cac-2e1dd37d93cb" />
<img width="839" height="559" alt="image" src="https://github.com/user-attachments/assets/3e240c2b-8739-438b-b90d-c6f472f007d9" />
<img width="953" height="515" alt="image" src="https://github.com/user-attachments/assets/8c28ce0a-7fa3-4c97-b3fe-05d06c79b1c3" />
<img width="830" height="559" alt="image" src="https://github.com/user-attachments/assets/c79402ed-549f-480c-8cb6-37569c5b017e" />

ModuloRecepcion:

<img width="903" height="582" alt="image" src="https://github.com/user-attachments/assets/7921cd85-0534-44c3-a67c-b49a0dbf1759" />
<img width="825" height="255" alt="image" src="https://github.com/user-attachments/assets/7d6dd57c-249f-48dc-9baa-d26663c1be42" />

PuestoAutoservicio:

<img width="886" height="586" alt="image" src="https://github.com/user-attachments/assets/79ded606-7a1b-46f6-b1ed-7dc79b77f65d" />
<img width="766" height="284" alt="image" src="https://github.com/user-attachments/assets/2e0a98e3-8416-4f08-9554-bee4fc8f249b" />

Turno:

<img width="915" height="603" alt="image" src="https://github.com/user-attachments/assets/a9e6e142-feef-4e93-ac73-8dd856a7b144" />
<img width="697" height="599" alt="image" src="https://github.com/user-attachments/assets/9d04c028-f04f-445e-b818-8fcba1fac867" />
