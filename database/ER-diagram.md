# Modelo Entidad-Relación - eCommerce Admin
## Avance 3 - Unidad III

Este diagrama representa la estructura de la base de datos `ecommerce_db` utilizada en el proyecto.

```mermaid
erDiagram
    USUARIOS ||--o{ PEDIDOS : "realiza"
    USUARIOS ||--o{ RESENAS : "escribe"
    PRODUCTOS ||--o{ PEDIDO_ITEMS : "incluido_en"
    PRODUCTOS ||--o{ RESENAS : "recibe"
    PEDIDOS ||--o{ PEDIDO_ITEMS : "contiene"

    USUARIOS {
        int id_usuario PK
        string nombre
        string email UK
        string password_hash
        string rol "ADMIN, CLIENTE"
        string estado "ACTIVO, BLOQUEADO"
        string telefono
        string direccion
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
        string estado "PENDIENTE, ENVIADO, ENTREGADO, CANCELADO"
        decimal total
        string direccion_envio
        string metodo_pago
        timestamp fecha_pedido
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
        int calificacion "1-5"
        text comentario
        timestamp fecha_creacion
    }
```

### Explicación de Relaciones:
1.  **USUARIOS - PEDIDOS (1:N)**: Un usuario puede realizar múltiples pedidos, pero cada pedido pertenece a un solo usuario.
2.  **USUARIOS - RESENAS (1:N)**: Un usuario puede escribir muchas reseñas.
3.  **PRODUCTOS - RESENAS (1:N)**: Un producto puede recibir múltiples reseñas de diferentes usuarios.
4.  **PEDIDOS - PEDIDO_ITEMS (1:N)**: Un pedido contiene una o más líneas de detalle (items).
5.  **PRODUCTOS - PEDIDO_ITEMS (1:N)**: Un producto puede aparecer en múltiples líneas de detalle de diferentes pedidos.
