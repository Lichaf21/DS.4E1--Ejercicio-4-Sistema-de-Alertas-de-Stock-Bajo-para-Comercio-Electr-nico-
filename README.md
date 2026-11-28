# DS.4E1--Ejercicio-4-Sistema-de-Alertas-de-Stock-Bajo-para-Comercio-Electr-nico-

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio del comercio electronico, aplique el patron Observer con el objetivo de notificar de manera automatica a los departamentos de compras y marketing cuando el inventario de un producto cae por debajo de un umbral minimo.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ObservadorStock): Define el metodo notificarStockBajo que recibe el nombre del producto, el stock actual y el umbral minimo. Esto permite que los departamentos interesados procesen los datos recibidos y decidan que accion tomar.
* La interfaz (SujetoProducto): Declara las operaciones para suscribir, desvincular y notificar a los observadores.
* El Sujeto Concreto (Producto): Encapsula las propiedades del producto (nombre, stock y umbral minimo) manteniendo su estado protegido. En el metodo vender, descuenta las unidades vendidas y evalua si el stock es menor o igual al umbral minimo. Solo cuando se cumple esta condicion dispara la notificacion a los observadores.
* Los Observadores Concretos (DepartamentoCompras y DepartamentoMarketing): Implementan la interfaz ObservadorStock. El departamento de compras reacciona emitiendo una orden de reabastecimiento y el de marketing lanzando una campana de promocion o liquidacion.

Con esta arquitectura se logra un sistema desacoplado donde la logica de inventario no conoce el funcionamiento interno de compras ni de marketing.

<img width="1171" height="597" alt="image" src="https://github.com/user-attachments/assets/c7ba898f-4959-4718-b308-b4da8bc340b4" />
