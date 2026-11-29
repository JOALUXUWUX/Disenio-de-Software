Ejercicio 10: Sistema Empresarial de Emisión de Comprobantes Fiscales

Contexto del problema: En un sistema financiero multinacional, la emisión de facturas electrónicas debe ajustarse estrictamente a las normativas tributarias de diferentes países, requiriendo validaciones criptográficas, formatos XML específicos y firmas digitales reguladas por cada jurisdicción.

Objetivo de aprendizaje: Desarrollar un Factory Method robusto de grado empresarial que combine seguridad estricta, validación de reglas fiscales complejas y protección contra errores de instanciación.

Requisitos funcionales:

Construir comprobantes fiscales electrónicos que incluyan códigos de autorización y sellos digitales generados según las leyes del país emisor.

Validar la integridad de los datos tributarios antes de permitir que la factoría devuelva el documento fiscal listo para su transmisión.

Restricciones técnicas:

La implementación de las factorías y sus productos debe ser completamente segura ante entornos multihilo y resistente a intentos de inyección de configuraciones inválidas.

La estructura debe impedir la creación de documentos fiscales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud.

RESOLUCION
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method permite delegar la creación de objetos en clases creadoras especializadas, evitando que el servicio principal dependa directamente de las implementaciones concretas.

En este proyecto, CreadorComprobante define el método de creación abstracto crearComprobante(), que es implementado por las siguientes factorías:

CreadorArgentina: crea comprobantes fiscales argentinos.

CreadorChile: crea comprobantes fiscales chilenos.

CreadorBrasil: crea comprobantes fiscales brasileños.

Cada creador utiliza su propio validador y genera el producto correspondiente.

La clase ServicioFiscal solicita la factoría adecuada mediante RegistroCreadores, sin necesitar conocer los detalles internos de cada comprobante.

Código Clave

SISTEMA FUNCIONANDO:

<img width="481" height="440" alt="image" src="https://github.com/user-attachments/assets/40fbb1ad-8c41-4726-a9a2-00873e1abc51" />
<img width="744" height="484" alt="image" src="https://github.com/user-attachments/assets/1c7f8175-f896-4520-af32-a69c4e7d1994" />

DiagramaUML:

<img width="1941" height="1268" alt="DIAGRAMA-UML-Ejercicio_10___Sistema_Empresarial_de_Emision_de_Comprobantes_Fiscales" src="https://github.com/user-attachments/assets/040ada87-adac-4d0c-b461-897c360d5c9b" />

Main:

<img width="721" height="570" alt="image" src="https://github.com/user-attachments/assets/6377b14b-bedb-4a68-97c2-6acf7e65f26d" />
<img width="676" height="558" alt="image" src="https://github.com/user-attachments/assets/d0089173-8499-4ec0-9168-9fdaeedce009" />
<img width="691" height="590" alt="image" src="https://github.com/user-attachments/assets/2c08f404-709e-4828-a973-a14cff1fca17" />
<img width="615" height="486" alt="image" src="https://github.com/user-attachments/assets/f69f2541-35a5-40b5-b871-32fc91538bcd" />
<img width="822" height="532" alt="image" src="https://github.com/user-attachments/assets/e74ae258-1860-4f9e-9a19-e290914c9ca6" />
<img width="780" height="327" alt="image" src="https://github.com/user-attachments/assets/21a86c20-717c-47e1-be72-dbff18e56f51" />

ComprobacionFiscal:

<img width="618" height="256" alt="image" src="https://github.com/user-attachments/assets/77d43efe-cbd8-449e-ba7c-6f2074286f48" />

ContextoFiscal:

<img width="886" height="618" alt="image" src="https://github.com/user-attachments/assets/9641f2b4-610e-4763-96ac-abfe210ae85b" />
<img width="861" height="535" alt="image" src="https://github.com/user-attachments/assets/6104d16f-2509-4fcb-8171-244aa803214c" />

CreadorArgentina:

<img width="734" height="353" alt="image" src="https://github.com/user-attachments/assets/da70ce1b-46cf-4101-8d0d-743194f36d01" />

CreadorBrasil:

<img width="714" height="342" alt="image" src="https://github.com/user-attachments/assets/d9785c43-1583-402f-a8a6-94bf10299ba1" />

CreadorChile:

<img width="686" height="337" alt="image" src="https://github.com/user-attachments/assets/c4abd494-37c8-41bb-9a53-3de190a1ee9d" />

CreadorComprobante:

<img width="942" height="564" alt="image" src="https://github.com/user-attachments/assets/3bfa812d-c1ae-40cf-a8ba-5ee90057e2d8" />

ExcepcionFiscal:

<img width="659" height="253" alt="image" src="https://github.com/user-attachments/assets/9baf6617-6ca6-496b-bd32-b583b1938b5a" />

FacturaArgentina:

<img width="915" height="593" alt="image" src="https://github.com/user-attachments/assets/975a88ff-af23-4098-9e25-9d09c4eb8e3c" />
<img width="872" height="457" alt="image" src="https://github.com/user-attachments/assets/e5a02080-a445-41fd-b8c6-72bc6357a3df" />

FacturaBrasil:

<img width="909" height="583" alt="image" src="https://github.com/user-attachments/assets/2e7ec382-ea67-45c1-a704-20a4f36dd70e" />
<img width="839" height="418" alt="image" src="https://github.com/user-attachments/assets/14249566-4611-4cd1-8921-02d9ffda4847" />

FacturaChile:

<img width="911" height="584" alt="image" src="https://github.com/user-attachments/assets/8026b59c-10cb-4a8c-9c0a-ab100e14c179" />
<img width="935" height="451" alt="image" src="https://github.com/user-attachments/assets/2312c240-6b63-4ed9-a64b-a1a4691f909a" />

GeneradorFiscal:

<img width="921" height="599" alt="image" src="https://github.com/user-attachments/assets/273f3e04-6aad-4256-8598-f901faf68072" />
<img width="907" height="240" alt="image" src="https://github.com/user-attachments/assets/56b06139-4375-4ac1-8c83-b11f72477cc0" />

RegistroCreadores:

<img width="855" height="501" alt="image" src="https://github.com/user-attachments/assets/e86b2eef-8cfc-49db-a2b7-3e4cd52a2b40" />
<img width="892" height="408" alt="image" src="https://github.com/user-attachments/assets/c5a5d083-09ad-4d85-85e6-01c24a343edd" />

ServicioFiscal:

<img width="883" height="457" alt="image" src="https://github.com/user-attachments/assets/11c8aa99-cd56-46b8-965d-79cef1bc6792" />

ValidadorArgentina:

<img width="830" height="613" alt="image" src="https://github.com/user-attachments/assets/596a0217-792e-41f7-858d-baf7badf1cf8" />

ValidadadorBrasil:

<img width="895" height="584" alt="image" src="https://github.com/user-attachments/assets/e9d83c38-6781-4afa-8951-a0c28855d438" />

ValidadorChile:

<img width="918" height="538" alt="image" src="https://github.com/user-attachments/assets/900e8b8e-1f89-4b96-8a04-2d26553d80ca" />
<img width="1060" height="153" alt="image" src="https://github.com/user-attachments/assets/a7021c88-e823-4e1a-851a-230ea8a17afb" />

ValidadorFiscal:

<img width="835" height="128" alt="image" src="https://github.com/user-attachments/assets/5cd374aa-3480-47c1-89fa-5f03f4af1477" />
