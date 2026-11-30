Ejercicio 4: Sistema de Alertas de Precio en Lista de Deseos

Contexto del problema: Una tienda en línea permite a los clientes añadir productos a su lista de favoritos. Cuando el precio de un artículo disminuye, el sistema debe notificar de inmediato al usuario mediante un correo electrónico simulado y un aviso en su panel de notificaciones web.

Objetivo de aprendizaje: Diseñar un Observer funcional que gestione un estado interno dinámico con reglas de negocio condicionales y notificaciones selectivas.

Requisitos funcionales:

Permitir modificar el precio actual de un producto mediante operaciones de actualización en el catálogo.

Evaluar si el nuevo precio es inferior al registrado previamente y notificar exclusivamente a los canales vinculados a ese artículo.

Restricciones técnicas:

El producto observable debe encapsular los datos de valor comercial y protegerlos contra modificaciones externas no autorizadas.

La implementación debe permitir que los observadores procesen los datos recibidos basándose en el porcentaje de rebaja aplicado.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
El patrón Observer establece una relación entre un sujeto y varios observadores. Cuando el sujeto cambia su estado, notifica a todos los observadores registrados.

En este proyecto, cada producto funciona como sujeto y mantiene sus propios observadores. Cuando su precio disminuye, genera un evento con los datos del cambio y notifica a los usuarios suscritos.

Código Clave

SISTEMA FUNCIONANDO:

<img width="761" height="549" alt="image" src="https://github.com/user-attachments/assets/7de34b2b-eeb0-4c96-a3b7-e5ffd615bcad" />
<img width="851" height="509" alt="image" src="https://github.com/user-attachments/assets/7da193ea-02e0-4d67-9e05-3cd93d06fb7c" />
<img width="793" height="544" alt="image" src="https://github.com/user-attachments/assets/ea5c4e88-e226-4082-9ce9-654b8949b5d1" />

DIAGRAMAUML:

<img width="1161" height="1298" alt="SistemaAlertasPrecios-Ejercicio_4___Sistema_de_Alertas_de_Precio" src="https://github.com/user-attachments/assets/203ed27e-84bf-4102-9034-f20e6a9c43e4" />

MAIN:

<img width="699" height="565" alt="image" src="https://github.com/user-attachments/assets/1b890000-f852-4c5b-a1b5-528eed869e30" />
<img width="813" height="542" alt="image" src="https://github.com/user-attachments/assets/63a6d355-7356-429e-ac5e-063a6ba53e8f" />
<img width="790" height="472" alt="image" src="https://github.com/user-attachments/assets/82a024b7-c064-45f5-9efd-39980363c187" />
