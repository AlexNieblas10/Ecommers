# Diagrama Entidad-Relación - Sistema Ecommerce

## Diagrama Visual (Mermaid)

```mermaid
erDiagram
    USUARIOS ||--o{ PEDIDOS : "realiza"
    USUARIOS ||--o{ RESENAS : "escribe"
    PEDIDOS ||--|{ PEDIDO_ITEMS : "contiene"
    PRODUCTOS ||--o{ PEDIDO_ITEMS : "incluido en"
    PRODUCTOS ||--o{ RESENAS : "tiene"

    USUARIOS {
        int id_usuario PK
        string nombre
        string email UK
        string password_hash
        enum rol
        enum estado
        string telefono
        text direccion
        timestamp fecha_registro
        timestamp ultimo_acceso
    }

    PRODUCTOS {
        int id_producto PK
        string nombre
        text descripcion
        decimal precio
        int stock
        string imagen_url
        boolean activo
        timestamp fecha_creacion
        timestamp fecha_actualizacion
    }

    PEDIDOS {
        int id_pedido PK
        int id_usuario FK
        string numero_pedido UK
        enum estado
        decimal total
        text direccion_envio
        string metodo_pago
        timestamp fecha_pedido
        timestamp fecha_actualizacion
    }

    PEDIDO_ITEMS {
        int id_item PK
        int id_pedido FK
        int id_producto FK
        int cantidad
        decimal precio_unitario
        decimal subtotal
    }

    RESENAS {
        int id_resena PK
        int id_usuario FK
        int id_producto FK
        int calificacion
        text comentario
        timestamp fecha_creacion
    }
```

## Descripción de Entidades

### USUARIOS
- Almacena información de usuarios del sistema (administradores y clientes)
- Rol: ADMIN o CLIENTE
- Estado: ACTIVO, INACTIVO, BLOQUEADO
- Relaciones: 1:N con PEDIDOS y RESENAS

### PRODUCTOS
- Catálogo de productos disponibles para venta
- Incluye precio, stock e información descriptiva
- Relaciones: 1:N con PEDIDO_ITEMS y RESENAS

### PEDIDOS
- Órdenes de compra realizadas por usuarios
- Estados: PENDIENTE, ENVIADO, ENTREGADO, CANCELADO
- Relaciones: N:1 con USUARIOS, 1:N con PEDIDO_ITEMS

### PEDIDO_ITEMS
- Tabla intermedia que implementa relación N:N entre PEDIDOS y PRODUCTOS
- Almacena cantidad y precio al momento de la compra

### RESENAS
- Calificaciones y comentarios sobre productos
- Calificación: 1-5 estrellas
- Relaciones: N:1 con USUARIOS y PRODUCTOS

## Cardinalidades

- Un USUARIO puede realizar muchos PEDIDOS (1:N)
- Un USUARIO puede escribir muchas RESENAS (1:N)
- Un PEDIDO contiene muchos PEDIDO_ITEMS (1:N)
- Un PRODUCTO puede estar en muchos PEDIDO_ITEMS (1:N)
- Un PRODUCTO puede tener muchas RESENAS (1:N)
- PEDIDOS y PRODUCTOS tienen relación N:N a través de PEDIDO_ITEMS

## Integridad Referencial

- ON DELETE CASCADE: Si se elimina un usuario o pedido, se eliminan sus registros dependientes
- ON DELETE RESTRICT: No se puede eliminar un producto si está en pedidos activos
