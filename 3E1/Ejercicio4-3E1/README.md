Ejercicio 4: Fábrica de Exportadores de Reportes Financieros

Contexto del problema: Un sistema contable genera informes mensuales que los usuarios pueden exportar en formatos variados, principalmente PDF y Hojas de Cálculo CSV, aplicando reglas de formato específicas para cada estructura de archivo.

Objetivo de aprendizaje: Diseñar un Factory Method que gestione la creación de componentes generadores de reportes aplicando reglas de negocio específicas por formato.

Requisitos funcionales:

Permitir la generación de reportes estructurados con encabezados y datos tabulares en formato PDF y CSV.

Asegurar que cada exportador implemente una validación previa de los datos financieros antes de realizar la exportación efectiva.

Restricciones técnicas:

El sistema creador base debe definir un método plantilla o de fábrica que combine la validación interna con la creación del objeto exportador concreto.

Las clases de exportación concreta deben encapsular por completo la librería o lógica de formato correspondiente

Resolucion
Patron de diseño:Factory Method
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Factory Method se aplica mediante crearExportador(), que permite a cada creador concreto decidir qué tipo de exportador instanciar.

El patrón Template Method se aplica mediante generarReporte(), que establece una secuencia común:

Crear el exportador correspondiente.

Validar los registros financieros.

Si los datos son correctos, realizar la exportación.

Si la validación falla, informar que no se pudo generar el reporte.

De esta manera, el proceso principal trabaja con la interfaz ExportadorReporte, sin necesitar conocer los detalles internos de cada formato.

Código Clave

SISTEMA FUNCIONANDO:

<img width="354" height="382" alt="image" src="https://github.com/user-attachments/assets/b6dc62d2-e01d-4c6e-aa58-b802eab450d9" />
<img width="428" height="463" alt="image" src="https://github.com/user-attachments/assets/4a11e358-3f45-4450-b3f6-aae626b7039e" />

DiagramaUML:

<img width="1330" height="687" alt="diagramauml-Ejercicio_4___Exportador_de_Reportes_Financieros" src="https://github.com/user-attachments/assets/b39cdccd-2613-4820-8128-ddc2ae5d4b78" />


main:

<img width="678" height="656" alt="image" src="https://github.com/user-attachments/assets/7dd75a18-f43e-4bc7-8101-ddc0c98df7d8" />
<img width="706" height="630" alt="image" src="https://github.com/user-attachments/assets/3def7a76-d093-458b-b616-0429552ba220" />
<img width="627" height="370" alt="image" src="https://github.com/user-attachments/assets/6687029a-d31f-41f6-bf0d-b5f1d360f536" />

creadorcsv:

<img width="570" height="229" alt="image" src="https://github.com/user-attachments/assets/602d88b0-6d73-44a0-9be3-3ecc229d7724" />

CreadorExportador:

<img width="737" height="488" alt="image" src="https://github.com/user-attachments/assets/0a7b6b16-bdc6-4236-acb8-7aa870aa326a" />

CreadorPDF:

<img width="547" height="207" alt="image" src="https://github.com/user-attachments/assets/96177194-f865-425e-9126-5efe6eaddd2e" />

ExportadorCSV:

<img width="834" height="474" alt="image" src="https://github.com/user-attachments/assets/bbf6cf40-777c-4f6c-a0aa-f290d0a7a340" />
<img width="851" height="393" alt="image" src="https://github.com/user-attachments/assets/94afcb50-e7dc-46a0-a492-a397d480cfb4" />

ExportadorPDF:

<img width="870" height="567" alt="image" src="https://github.com/user-attachments/assets/790838a2-ae58-459c-a177-7da63b357734" />
<img width="802" height="437" alt="image" src="https://github.com/user-attachments/assets/a0c0ff32-f4de-4c7a-b6d1-9ff9ebb59a51" />

ExportadorReporte:

<img width="752" height="202" alt="image" src="https://github.com/user-attachments/assets/d006b0d1-a668-4d5d-84b6-0b14574489fe" />

RegistroFinanciero:

<img width="819" height="555" alt="image" src="https://github.com/user-attachments/assets/d3528389-793f-4bc0-9b87-ef6305e49658" />

