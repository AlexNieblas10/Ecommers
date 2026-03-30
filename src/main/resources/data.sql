-- Mock Data for Ecommerce Database
-- Avance 3 - Módulos de Administración

-- USUARIOS: Sample users (admin + clients)
-- Admin password: admin123 (BCrypt hashed)
-- Client passwords: password123 (BCrypt hashed)
INSERT INTO usuarios (nombre, email, password_hash, rol, estado, telefono, direccion) VALUES
('Administrador Principal', 'admin@ecommerce.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', 'ACTIVO', '6441234567', 'Calle Administración #123, Hermosillo, Sonora'),
('Juan Pérez García', 'juan.perez@example.com', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khH3yJRl5NHZKo0VqVkCF.sO', 'CLIENTE', 'ACTIVO', '6441234568', 'Av. Universidad #456, Hermosillo, Sonora'),
('María López Hernández', 'maria.lopez@example.com', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khH3yJRl5NHZKo0VqVkCF.sO', 'CLIENTE', 'ACTIVO', '6441234569', 'Blvd. Solidaridad #789, Hermosillo, Sonora'),
('Carlos Ramírez Torres', 'carlos.ramirez@example.com', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khH3yJRl5NHZKo0VqVkCF.sO', 'CLIENTE', 'ACTIVO', '6441234570', 'Calle Rosales #321, Hermosillo, Sonora'),
('Ana Martínez Sánchez', 'ana.martinez@example.com', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khH3yJRl5NHZKo0VqVkCF.sO', 'CLIENTE', 'BLOQUEADO', '6441234571', 'Av. Cultura #654, Hermosillo, Sonora'),
('Roberto González Díaz', 'roberto.gonzalez@example.com', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khH3yJRl5NHZKo0VqVkCF.sO', 'CLIENTE', 'ACTIVO', '6441234572', 'Calle Tecnológico #987, Hermosillo, Sonora');

-- PRODUCTOS: Sample products
INSERT INTO productos (nombre, descripcion, precio, stock, imagen_url, activo) VALUES
('Laptop Profesional Pro', 'Laptop de alto rendimiento con procesador Intel Core i7, 16GB RAM, 512GB SSD. Ideal para trabajo profesional y desarrollo de software.', 1299.00, 15, '/images/laptop-pro.jpg', TRUE),
('Audífonos Inalámbricos Premium', 'Audífonos Bluetooth con cancelación de ruido activa, batería de 30 horas, sonido Hi-Fi. Perfectos para música y llamadas.', 199.00, 50, '/images/audifonos.jpg', TRUE),
('Smartwatch Serie 5', 'Reloj inteligente con monitor de salud, GPS, resistente al agua, pantalla AMOLED. Compatible con iOS y Android.', 349.00, 30, '/images/smartwatch.jpg', TRUE),
('Teclado Mecánico RGB', 'Teclado mecánico para gaming con switches azules, iluminación RGB personalizable, reposamuñecas incluido.', 89.50, 40, '/images/teclado.jpg', TRUE),
('Mouse Ergonómico Inalámbrico', 'Mouse inalámbrico con diseño ergonómico, 6 botones programables, sensor óptico de alta precisión.', 45.00, 60, '/images/mouse.jpg', TRUE),
('Webcam Full HD 1080p', 'Cámara web con resolución 1080p, micrófono integrado, enfoque automático. Ideal para videollamadas y streaming.', 79.99, 35, '/images/webcam.jpg', TRUE),
('Monitor LED 27 pulgadas', 'Monitor LED de 27" con resolución 4K, frecuencia 144Hz, panel IPS, ideal para diseño y gaming.', 399.00, 20, '/images/monitor.jpg', TRUE),
('Disco Duro Externo 2TB', 'Disco duro portátil de 2TB, USB 3.0, compatible con Windows y Mac, velocidad de transferencia rápida.', 89.00, 45, '/images/disco-duro.jpg', TRUE),
('Tablet 10.5 pulgadas', 'Tablet con pantalla de 10.5", procesador octa-core, 4GB RAM, 128GB almacenamiento, Android 13.', 299.00, 25, '/images/tablet.jpg', TRUE),
('Impresora Multifuncional', 'Impresora láser multifuncional (imprimir, escanear, copiar), WiFi, impresión a doble cara automática.', 249.00, 18, '/images/impresora.jpg', TRUE);

-- PEDIDOS: Sample orders
INSERT INTO pedidos (id_usuario, numero_pedido, estado, total, direccion_envio, metodo_pago) VALUES
(2, 'PED-1001', 'ENTREGADO', 1498.00, 'Av. Universidad #456, Hermosillo, Sonora', 'Tarjeta de Crédito'),
(3, 'PED-1002', 'ENVIADO', 548.50, 'Blvd. Solidaridad #789, Hermosillo, Sonora', 'PayPal'),
(4, 'PED-1003', 'PENDIENTE', 698.00, 'Calle Rosales #321, Hermosillo, Sonora', 'Transferencia'),
(5, 'PED-1004', 'ENTREGADO', 199.00, 'Av. Cultura #654, Hermosillo, Sonora', 'Tarjeta de Débito'),
(6, 'PED-1005', 'PENDIENTE', 927.50, 'Calle Tecnológico #987, Hermosillo, Sonora', 'Tarjeta de Crédito'),
(2, 'PED-1006', 'ENVIADO', 399.00, 'Av. Universidad #456, Hermosillo, Sonora', 'PayPal');

-- PEDIDO_ITEMS: Order line items
INSERT INTO pedido_items (id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 1, 1299.00, 1299.00),
(1, 4, 2, 89.50, 179.00),
(1, 5, 1, 45.00, 45.00),
(2, 3, 1, 349.00, 349.00),
(2, 2, 1, 199.00, 199.00),
(3, 7, 1, 399.00, 399.00),
(3, 9, 1, 299.00, 299.00),
(4, 2, 1, 199.00, 199.00),
(5, 1, 1, 1299.00, 1299.00),
(5, 6, 1, 79.99, 79.99),
(5, 8, 1, 89.00, 89.00),
(6, 7, 1, 399.00, 399.00);

-- RESENAS: Product reviews
INSERT INTO resenas (id_usuario, id_producto, calificacion, comentario) VALUES
(2, 1, 5, 'Excelente laptop, muy rápida y con gran capacidad. La recomiendo ampliamente para trabajo profesional.'),
(3, 2, 4, 'Buenos audífonos, la cancelación de ruido funciona bien. La batería dura lo prometido.'),
(4, 3, 5, 'El mejor smartwatch que he tenido. Las funciones de salud son muy precisas y útiles.'),
(5, 4, 3, 'Buen teclado pero un poco ruidoso. La iluminación RGB es genial.'),
(6, 5, 4, 'Mouse cómodo y preciso. Lo uso todo el día sin problemas.'),
(2, 6, 5, 'Perfecta para videollamadas. Imagen clara y sonido nítido.'),
(3, 7, 5, 'Monitor espectacular. Los colores son increíbles y la resolución 4K es impresionante.'),
(4, 8, 4, 'Disco duro confiable y rápido. Mucho espacio de almacenamiento.'),
(5, 9, 4, 'Tablet rápida y con buena pantalla. Ideal para ver videos y navegar.'),
(6, 10, 5, 'Impresora excelente. Fácil de configurar y de alta calidad de impresión.'),
(2, 2, 5, 'Después de 3 meses de uso, siguen funcionando perfecto. Muy satisfecho con la compra.'),
(3, 3, 5, 'El monitor de ritmo cardíaco es muy preciso. Lo uso para correr todos los días.');
