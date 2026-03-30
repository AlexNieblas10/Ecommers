-- ================================================================
-- MODELO ENTIDAD-RELACIÓN - BASE DE DATOS ECOMMERCE
-- Avance 3 - Desarrollo de Módulos de Administración
-- ================================================================

-- TABLA: USUARIOS
-- Descripción: Almacena información de usuarios del sistema (administradores y clientes)
-- Relaciones:
--   - 1:N con PEDIDOS (un usuario puede tener muchos pedidos)
--   - 1:N con RESENAS (un usuario puede escribir muchas reseñas)
CREATE TABLE usuarios (
    id_usuario INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,           -- Único para evitar duplicados
    password_hash VARCHAR(255) NOT NULL,          -- Almacena contraseña hasheada con BCrypt
    rol VARCHAR(20) DEFAULT 'CLIENTE',            -- ADMIN o CLIENTE
    estado VARCHAR(20) DEFAULT 'ACTIVO',          -- ACTIVO, INACTIVO, BLOQUEADO
    telefono VARCHAR(20),
    direccion TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultimo_acceso TIMESTAMP NULL,
    INDEX idx_email (email),
    INDEX idx_rol (rol),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- TABLA: PRODUCTOS
-- Descripción: Catálogo de productos disponibles para venta
-- Relaciones:
--   - 1:N con PEDIDO_ITEMS (un producto puede estar en muchos pedidos)
--   - 1:N con RESENAS (un producto puede tener muchas reseñas)
CREATE TABLE productos (
    id_producto INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(200) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10, 2) NOT NULL,               -- Precio unitario
    stock INT DEFAULT 0,                          -- Cantidad disponible
    imagen_url VARCHAR(255),                      -- URL de la imagen del producto
    activo BOOLEAN DEFAULT TRUE,                  -- Indica si el producto está activo
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre),
    INDEX idx_activo (activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- TABLA: PEDIDOS
-- Descripción: Órdenes de compra realizadas por los usuarios
-- Relaciones:
--   - N:1 con USUARIOS (muchos pedidos pertenecen a un usuario)
--   - 1:N con PEDIDO_ITEMS (un pedido contiene muchos items)
CREATE TABLE pedidos (
    id_pedido INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    numero_pedido VARCHAR(50) UNIQUE NOT NULL,    -- Número único de pedido (ej: PED-1001)
    estado VARCHAR(20) DEFAULT 'PENDIENTE',       -- PENDIENTE, ENVIADO, ENTREGADO, CANCELADO
    total DECIMAL(10, 2) NOT NULL,                -- Total del pedido
    direccion_envio TEXT NOT NULL,                -- Dirección de entrega
    metodo_pago VARCHAR(50),                      -- Forma de pago utilizada
    fecha_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    INDEX idx_usuario (id_usuario),
    INDEX idx_estado (estado),
    INDEX idx_numero (numero_pedido)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- TABLA: PEDIDO_ITEMS
-- Descripción: Detalle de productos incluidos en cada pedido (tabla intermedia)
-- Relaciones:
--   - N:1 con PEDIDOS (muchos items pertenecen a un pedido)
--   - N:1 con PRODUCTOS (muchos items referencian a un producto)
-- Nota: Implementa una relación N:N entre PEDIDOS y PRODUCTOS
CREATE TABLE pedido_items (
    id_item INT PRIMARY KEY AUTO_INCREMENT,
    id_pedido INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,                        -- Cantidad de unidades del producto
    precio_unitario DECIMAL(10, 2) NOT NULL,      -- Precio al momento de la compra
    subtotal DECIMAL(10, 2) NOT NULL,             -- cantidad * precio_unitario
    FOREIGN KEY (id_pedido) REFERENCES pedidos(id_pedido) ON DELETE CASCADE,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto) ON DELETE RESTRICT,
    INDEX idx_pedido (id_pedido),
    INDEX idx_producto (id_producto)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- TABLA: RESENAS
-- Descripción: Reseñas y calificaciones de productos por usuarios
-- Relaciones:
--   - N:1 con USUARIOS (muchas reseñas escritas por un usuario)
--   - N:1 con PRODUCTOS (muchas reseñas para un producto)
CREATE TABLE resenas (
    id_resena INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_producto INT NOT NULL,
    calificacion INT NOT NULL CHECK (calificacion BETWEEN 1 AND 5),  -- Estrellas: 1-5
    comentario TEXT,                              -- Opinión del usuario
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCIAS usuarios(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto) ON DELETE CASCADE,
    INDEX idx_producto (id_producto),
    INDEX idx_usuario (id_usuario),
    INDEX idx_calificacion (calificacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ================================================================
-- RESUMEN DE RELACIONES
-- ================================================================
-- 1. USUARIOS (1) ----< (N) PEDIDOS
--    Un usuario puede realizar múltiples pedidos
--
-- 2. USUARIOS (1) ----< (N) RESENAS
--    Un usuario puede escribir múltiples reseñas
--
-- 3. PEDIDOS (1) ----< (N) PEDIDO_ITEMS
--    Un pedido contiene múltiples productos (items)
--
-- 4. PRODUCTOS (1) ----< (N) PEDIDO_ITEMS
--    Un producto puede aparecer en múltiples pedidos
--
-- 5. PRODUCTOS (1) ----< (N) RESENAS
--    Un producto puede tener múltiples reseñas
--
-- 6. PEDIDOS (N) ----< (N) PRODUCTOS (a través de PEDIDO_ITEMS)
--    Relación muchos a muchos implementada con tabla intermedia
-- ================================================================
