Ejercicio 6: Configuración General de un Hospital

Contexto del problema: Un hospital utiliza una aplicación administrativa con módulos de recepción y consultorios. Ambos necesitan consultar el nombre de la institución, el horario de atención y la duración predeterminada de los turnos. Las configuraciones independientes provocan diferencias entre las pantallas.

Objetivo de aprendizaje: Aplicar Singleton con inicialización diferida para compartir parámetros generales de una aplicación.

Requisitos funcionales:

Consultar y modificar el nombre del hospital, el horario de apertura y cierre y la duración de los turnos.

Acceder a los parámetros desde recepción y consultorios.

Reflejar los cambios inmediatamente en ambos módulos.

Restricciones técnicas:

La instancia debe crearse únicamente cuando se solicite por primera vez.

La clase debe impedir su instanciación directa desde los módulos.

La duración de los turnos debe ser positiva y el horario de cierre posterior al de apertura.

Se debe demostrar que las consultas posteriores no construyen nuevas instancias.

RESOLUCION:
Patrón de diseño:SINGLETON
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton Lazy, que garantiza que la clase ConfiguracionHospital tenga una única instancia compartida por todos los módulos.

Código Clave

Sistema Funcionando:

<img width="399" height="465" alt="image" src="https://github.com/user-attachments/assets/34fa3605-0014-4c77-ab2b-eb56a18cd38a" />
<img width="523" height="504" alt="image" src="https://github.com/user-attachments/assets/44ab0a95-df05-4529-9d17-5484e3bafa12" />

DiagramaUML:

<img width="1098" height="713" alt="diagrama-uml" src="https://github.com/user-attachments/assets/931d215e-9111-42e5-8757-6c5764d67210" />

Main:

<img width="681" height="640" alt="image" src="https://github.com/user-attachments/assets/b729edc1-ff43-4115-8ad9-895491b18564" />
<img width="688" height="499" alt="image" src="https://github.com/user-attachments/assets/771517a0-3c16-4053-9ed5-ed06eb7eed87" />
<img width="695" height="611" alt="image" src="https://github.com/user-attachments/assets/b2bb65b7-c905-4102-95ed-f1887154cae3" />

ConfiguracionHospital:

<img width="737" height="603" alt="image" src="https://github.com/user-attachments/assets/b0f9958c-d760-49d9-bf16-08287455ca7e" />
<img width="761" height="581" alt="image" src="https://github.com/user-attachments/assets/67f7b42f-95d7-485f-9945-9b0422aebf72" />
<img width="772" height="550" alt="image" src="https://github.com/user-attachments/assets/6e1b7b23-0fc8-429e-9408-90fdeee84a3a" />
<img width="788" height="386" alt="image" src="https://github.com/user-attachments/assets/4c9bdb55-a2f3-4e10-9c58-3304378b11e3" />

ModuloConsultores:

<img width="750" height="454" alt="image" src="https://github.com/user-attachments/assets/2abee44f-c142-4d93-9dfc-4300d8c948aa" />

ModuloReceptor:

<img width="842" height="588" alt="image" src="https://github.com/user-attachments/assets/c3bca3f3-d932-4b35-9933-438ead42e90b" />
<img width="854" height="383" alt="image" src="https://github.com/user-attachments/assets/a8af3f54-8a76-426d-bb4b-147095fee8e0" />
