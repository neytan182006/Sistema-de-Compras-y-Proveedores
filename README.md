# Sistema de Compras y Proveedores

Gestión de órdenes de compra a proveedores (Java + MySQL) para el curso de **Bases de Datos**.

## Funcionalidades

- Listar proveedores.
- Crear una orden de compra para un proveedor.
- Agregar ítems (descripción, cantidad, precio unitario) a una orden.
- Ver el detalle completo de una orden con el total.
- Marcar una orden como recibida.

## Estructura

```
src/
├── dao/ConexionBD.java, ProveedorDAO.java, OrdenCompraDAO.java
└── app/Main.java
```

## Base de datos

[`database/compras.sql`](database/compras.sql): `PROVEEDORES`, `ORDENES_COMPRA`, `DETALLE_ORDEN`.

## Cómo ejecutarlo

```bash
mysql -u root -p < database/compras.sql
javac -d bin -cp "lib/mysql-connector-j-9.5.0.jar" src/dao/*.java src/app/*.java
java -cp "bin;lib/mysql-connector-j-9.5.0.jar" app.Main
```

> Compilado y verificado con `javac` sin errores; conexión real a MySQL no probada en este entorno (sin servidor corriendo, como acordamos).

## Capturas

_Pendiente: agregar capturas en `capturas/`._

## Licencia

MIT — ver [LICENSE](LICENSE).
