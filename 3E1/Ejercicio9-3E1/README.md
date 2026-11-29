Ejercicio 9: Fábrica Avanzada de Conectores IoT para Telemetría

Contexto del problema: Una plataforma industrial inteligente recopila datos de sensores distribuidos que utilizan diversos protocolos de comunicación (MQTT, HTTP, CoAP), requiriendo un sistema desacoplado que gestione el ciclo de vida y la reconexión de los canales.

Objetivo de aprendizaje: Diseñar un reto avanzado que combine el Factory Method con principios SOLID, gestión de estado de conexiones y manejo eficiente de recursos bajo alta concurrencia.

Requisitos funcionales:

Inicializar y configurar canales de comunicación IoT específicos validando parámetros de seguridad y credenciales de red.

Proveer un mecanismo centralizado que cree el conector adecuado y registre métricas de estado operativo inicial para cada protocolo.

Restricciones técnicas:

Las factorías concretas deben implementar manejo de excepciones robusto ante fallos en la inicialización de los protocolos de red.

La arquitectura debe permitir registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en clases creadoras especializadas, evitando que el sistema principal dependa directamente de las implementaciones concretas.

En este proyecto, CreadorConector define el método abstracto crearConector(), que es implementado por las fábricas específicas:

CreadorMQTT: crea conectores MQTT.

CreadorHTTP: crea conectores HTTP.

CreadorCoAP: crea conectores CoAP.

La clase GestorConexiones trabaja con la abstracción ConectorIoT, sin necesitar conocer los detalles internos de cada implementación.
Para crear una conexión, el sistema solicita los datos de configuración y selecciona la fábrica correspondiente al protocolo elegido.

La fábrica crea el conector concreto y solicita su inicialización. Si la operación se realiza correctamente, el conector queda registrado en el gestor de conexiones. En caso de error, se informa el problema y se actualizan las métricas correspondientes

Código Clave

SISTEMA FUNCIONANDO:

<img width="722" height="513" alt="image" src="https://github.com/user-attachments/assets/aaa60e44-21ef-4091-8013-cf2c461a6eb3" />
<img width="357" height="526" alt="image" src="https://github.com/user-attachments/assets/d7ca228f-d365-425c-88a8-51c7c7764f65" />
<img width="372" height="463" alt="image" src="https://github.com/user-attachments/assets/8a86ec30-6051-4848-bca2-d39d2b4d57cf" />
<img width="428" height="448" alt="image" src="https://github.com/user-attachments/assets/2fafad7f-0089-40fd-8148-42859735f846" />

DiagramaUML:

<img width="1823" height="1263" alt="diagrama-uml-Ejercicio_9___Fábrica_Avanzada_de_Conectores_IoT" src="https://github.com/user-attachments/assets/64788fde-630a-4a6d-b3cd-29613942fca4" />

Main:

<img width="738" height="621" alt="image" src="https://github.com/user-attachments/assets/84ee5183-c5db-4448-a120-610c779982ff" />
<img width="959" height="553" alt="image" src="https://github.com/user-attachments/assets/187dbe22-6ef5-4bb4-979d-6767c17eca3b" />
<img width="953" height="509" alt="image" src="https://github.com/user-attachments/assets/f6a47767-d072-4e01-ad27-6d633586e235" />
<img width="910" height="537" alt="image" src="https://github.com/user-attachments/assets/50c73777-7825-406f-80a7-08243a0c4301" />
<img width="927" height="551" alt="image" src="https://github.com/user-attachments/assets/1b6c6320-05bd-4b78-a883-32b8cac5d9c9" />
<img width="973" height="470" alt="image" src="https://github.com/user-attachments/assets/ef393069-f0d4-42d7-9948-c23875a2d71d" />

ConectorCoAP:

<img width="976" height="556" alt="image" src="https://github.com/user-attachments/assets/7b81d759-2d89-4b89-a3c9-cc9355862919" />
<img width="890" height="493" alt="image" src="https://github.com/user-attachments/assets/550e960d-f380-48fd-a944-1e7d4b67351e" />

ConectorHTTPS

<img width="969" height="537" alt="image" src="https://github.com/user-attachments/assets/1f86e065-0162-4b2b-a3c0-591b5ac17d06" />
<img width="807" height="503" alt="image" src="https://github.com/user-attachments/assets/8962b26e-d940-4571-acce-8d247f8a2bfe" />

ConectorIoT:

<img width="909" height="216" alt="image" src="https://github.com/user-attachments/assets/6eacd892-f3cc-4e05-8201-9ce72e835a8f" />

ConectorMQTT:

<img width="975" height="548" alt="image" src="https://github.com/user-attachments/assets/d16918ae-3c79-4307-ae3c-8877d63bf1e1" />
<img width="811" height="501" alt="image" src="https://github.com/user-attachments/assets/dddc9a87-ada2-45e8-8005-d34a9a44166a" />

ConfiguracionIoT:

<img width="944" height="599" alt="image" src="https://github.com/user-attachments/assets/2e71e76f-3b08-40bc-89bd-602f0d251349" />
<img width="974" height="530" alt="image" src="https://github.com/user-attachments/assets/1fc11c91-95ec-4cba-91ac-4568a1a6b8af" />
<img width="980" height="397" alt="image" src="https://github.com/user-attachments/assets/08b76716-c51e-4961-abae-743110298e60" />

CreadorCoAP:

<img width="634" height="196" alt="image" src="https://github.com/user-attachments/assets/c06ac60f-80be-4c69-bf54-567fd394a743" />

CreadorConector:

<img width="916" height="593" alt="image" src="https://github.com/user-attachments/assets/da2f9b45-c70a-42d8-bec0-a8b55491ea09" />

CreadorHTTPS:

<img width="554" height="174" alt="image" src="https://github.com/user-attachments/assets/eb90780a-846b-4b9b-ad13-75fe9fd107b9" />

CreadorMQTT:

<img width="577" height="191" alt="image" src="https://github.com/user-attachments/assets/3ac02aad-bd72-4bf0-b8bc-854fe1315145" />

EstadoConexion:

<img width="341" height="189" alt="image" src="https://github.com/user-attachments/assets/1381d627-251d-4d26-9bb0-04acaf311d3d" />

ExcepcionInicializacion:

<img width="675" height="252" alt="image" src="https://github.com/user-attachments/assets/b8e62766-37f2-4e29-84c3-55294b2f02f9" />

GestorConexiones:

<img width="937" height="584" alt="image" src="https://github.com/user-attachments/assets/ce81763a-b736-4f63-9eac-f04e0dfd549f" />
<img width="963" height="503" alt="image" src="https://github.com/user-attachments/assets/03b4332a-a88f-463a-811b-4d69c0d8b7bc" />
<img width="891" height="535" alt="image" src="https://github.com/user-attachments/assets/50579931-2519-4eb3-a638-55a9d76d847a" />
<img width="887" height="430" alt="image" src="https://github.com/user-attachments/assets/b8ea517a-3dc7-41c8-83b4-3e2ae13f634f" />

GestorMetricas:

<img width="892" height="505" alt="image" src="https://github.com/user-attachments/assets/96925a5d-a7e7-4a66-bb8e-100f6850c7e7" />
<img width="779" height="412" alt="image" src="https://github.com/user-attachments/assets/a8ec7068-11b6-44fb-ace9-416ac395d444" />

RegistroFactorias:

<img width="880" height="538" alt="image" src="https://github.com/user-attachments/assets/6638dd09-2641-4c27-9739-b755a6898f35" />
<img width="924" height="504" alt="image" src="https://github.com/user-attachments/assets/80fa841d-1b2c-4d64-867a-56a9fb52bc45" />
