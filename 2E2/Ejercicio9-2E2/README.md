Ejercicio 9: Cola Compartida de Impresión Administrativa

Contexto del problema: Los sectores de recepción, facturación y archivo de un hospital utilizan una impresora administrativa compartida. Cuando envían documentos simultáneamente, la creación de gestores independientes provoca pérdidas o duplicaciones de trabajos.

Objetivo de aprendizaje: Diferenciar la creación segura de un Singleton de la sincronización necesaria para operar sobre su estado.

Requisitos funcionales:

Encolar documentos con identificador único, nombre, sector y cantidad de páginas.

Recibir solicitudes desde varios hilos.

Procesar los documentos en el orden en que fueron incorporados a la cola.

Emitir un informe de los trabajos procesados.

Restricciones técnicas:

Todos los hilos deben obtener la misma instancia del gestor de impresión.

Tanto la creación de la instancia como las operaciones sobre la cola deben ser seguras ante concurrencia.

Se deben enviar al menos treinta documentos desde diez hilos.

Cada documento debe procesarse exactamente una vez.

La impresión debe simularse mediante mensajes, sin requerir una impresora real.

RESOLUCION
Patrón de diseño:Singleton
Lenguaje de Programación:JAVA
Explicación de la Aplicación:
Se implementó el patrón Singleton mediante la técnica Initialization-on-demand holder, que garantiza la creación segura y diferida de una única instancia.

Además, se utilizaron métodos sincronizados para proteger las operaciones sobre la cola compartida y el informe de impresión.

La cola utiliza el comportamiento FIFO (First In, First Out), por lo que los documentos se procesan respetando el orden en que fueron incorporados.

Código Clave

Sistema Funcionando:

<img width="826" height="575" alt="image" src="https://github.com/user-attachments/assets/70829423-b0e1-46cc-ae53-c5fb85adf3df" />
<img width="803" height="514" alt="image" src="https://github.com/user-attachments/assets/fc40fc9e-eb5d-4369-b2b2-f850dcd350d5" />
<img width="651" height="547" alt="image" src="https://github.com/user-attachments/assets/86a1d833-666f-4b15-b75e-7ff5d95cb0a6" />
<img width="596" height="533" alt="image" src="https://github.com/user-attachments/assets/061c2483-08f8-497a-aebc-63334f31177c" />

DiagramaUML:

<img width="1049" height="1013" alt="diagrama-uml-Ejercicio_9___Cola_Compartida_de_Impresión_Administrativa" src="https://github.com/user-attachments/assets/69d8168f-aa9a-415d-8bdd-ca7c015bbc78" />

Main:

<img width="736" height="594" alt="image" src="https://github.com/user-attachments/assets/1066a368-d4d9-4d1c-b872-c5aa2a90e434" />
<img width="779" height="531" alt="image" src="https://github.com/user-attachments/assets/4cf8d63c-1dcc-4fd0-b4d0-c265fb799942" />
<img width="787" height="519" alt="image" src="https://github.com/user-attachments/assets/78c4f5c1-f8cd-4e4a-a6c1-b32360559665" />

Documento:

<img width="780" height="591" alt="image" src="https://github.com/user-attachments/assets/40415991-e658-414e-bebf-a3941b24724e" />
<img width="736" height="585" alt="image" src="https://github.com/user-attachments/assets/59cc4348-2007-45bc-9b6d-b460ecc4d83d" />

GestorImpresora:

<img width="784" height="529" alt="image" src="https://github.com/user-attachments/assets/249d1cca-1e45-4dd4-af6c-e9e7db7434d3" />
<img width="808" height="462" alt="image" src="https://github.com/user-attachments/assets/f82160c9-14de-4988-9a10-0f304e08e1a6" />
<img width="820" height="578" alt="image" src="https://github.com/user-attachments/assets/d5e8bba6-0208-4f13-80ba-5ba3565e57ff" />
<img width="760" height="506" alt="image" src="https://github.com/user-attachments/assets/80ac83e4-e5f9-46ce-9099-dc00a8a42b80" />
<img width="775" height="565" alt="image" src="https://github.com/user-attachments/assets/85e8dc16-e8b3-49cd-811d-d6c5018b3ccd" />

SectorHospital:

<img width="642" height="596" alt="image" src="https://github.com/user-attachments/assets/820f7b25-2525-4eba-96d3-ed83c88184a9" />


