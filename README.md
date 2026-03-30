# Aplicación Web de Ecommerce - Módulos de Administración

## Avance 3 - Desarrollo de Módulos de Administración
**Asignatura:** Aplicaciones Web
**Unidad:** III
**Institución:** ITSON

## Descripción del Proyecto

Aplicación web de comercio electrónico desarrollada con tecnologías Java EE, implementando módulos completos de administración utilizando arquitectura MVC con Servlets, JSP, y base de datos MySQL.

## Tecnologías Utilizadas

- **Backend:**
  - Java 21
  - Jakarta Servlets 6.0
  - JSP (JavaServer Pages)
  - JSTL (JSP Standard Tag Library)

- **Base de Datos:**
  - MySQL 8.0+
  - JDBC para conectividad

- **Seguridad:**
  - BCrypt para hash de contraseñas
  - Filtros de autenticación y autorización

- **Build & Deploy:**
  - Maven 3.9+
  - Apache Tomcat 10+
  - Empaquetado WAR

## Arquitectura MVC

### Capas de la Aplicación

```
Presentación (JSP) → Controladores (Servlets) → Lógica de Negocio (BO) → Persistencia (DAO) → Base de Datos (MySQL)
```

### Estructura del Proyecto

```
src/main/
├── java/com/ecommerce/
│   ├── model/          # Entidades (POJOs)
│   ├── dao/            # Capa de persistencia
│   ├── bo/             # Lógica de negocio
│   ├── servlet/        # Controladores
│   ├── filter/         # Filtros (autenticación, encoding)
│   ├── util/           # Utilidades (DB, passwords, validación)
│   └── exception/      # Excepciones personalizadas
├── resources/
│   ├── application.properties
│   ├── schema.sql
│   └── data.sql
└── webapp/
    ├── WEB-INF/
    │   ├── jsp/        # Vistas JSP
    │   └── web.xml     # Configuración web
    └── css/            # Estilos
```

## Módulos Implementados

### 1. Autenticación de Administradores
- ✅ Inicio de sesión con validación de credenciales
- ✅ Verificación de rol ADMIN
- ✅ Cierre de sesión seguro
- ✅ Gestión de sesiones (timeout 30 minutos)
- ✅ Filtro de autenticación para proteger rutas /admin/*

### 2. Gestión de Productos (CRUD Completo)
- ✅ Listar todos los productos
- ✅ Crear nuevos productos
- ✅ Editar productos existentes
- ✅ Eliminar productos
- ✅ Validación de datos (precio, stock, nombre único)

### 3. Gestión de Pedidos
- ✅ Listar todos los pedidos con información del cliente
- ✅ Actualizar estado de pedidos
  - Estados: PENDIENTE, ENVIADO, ENTREGADO, CANCELADO
- ✅ Visualizar detalles completos de cada pedido

### 4. Gestión de Reseñas
- ✅ Listar todas las reseñas con producto y usuario
- ✅ Eliminar reseñas inapropiadas
- ✅ Visualización de calificaciones (1-5 estrellas)

### 5. Gestión de Usuarios
- ✅ Listar todos los usuarios registrados
- ✅ Cambiar estado de usuarios (Activar/Bloquear)
- ✅ Eliminar usuarios (excepto administradores)

### 6. Panel de Administración (Dashboard)
- ✅ Estadísticas generales del sistema
- ✅ Acceso rápido a todos los módulos
- ✅ Contador de productos, pedidos, reseñas

## Requisitos Previos

### Software Necesario

1. **JDK 21**
   - Descargar: https://www.oracle.com/java/technologies/downloads/

2. **Maven 3.9+**
   - Descargar: https://maven.apache.org/download.cgi

3. **MySQL Server 8.0+**
   - Descargar: https://dev.mysql.com/downloads/mysql/
   - O usar XAMPP/MAMP que incluye MySQL

4. **Apache Tomcat 10+**
   - Descargar: https://tomcat.apache.org/download-10.cgi

## Instalación y Configuración

### Paso 1: Clonar el Repositorio

```bash
git clone <repository-url>
cd Ecommers
git checkout feat-administracion
```

### Paso 2: Configurar la Base de Datos

1. **Iniciar MySQL Server**

2. **Crear la base de datos:**
```sql
CREATE DATABASE ecommerce_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **Ejecutar el esquema:**
```bash
mysql -u root -p ecommerce_db < src/main/resources/schema.sql
```

4. **Insertar datos de prueba:**
```bash
mysql -u root -p ecommerce_db < src/main/resources/data.sql
```

5. **Configurar credenciales:**
Editar `src/main/resources/application.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/ecommerce_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=tu_contraseña
```

### Paso 3: Compilar el Proyecto

```bash
mvn clean package
```

Esto generará el archivo `target/ecommerce-admin-1.0-SNAPSHOT.war`

### Paso 4: Desplegar en Tomcat

**Opción A: Despliegue manual**
1. Copiar el archivo WAR a `TOMCAT_HOME/webapps/`
2. Iniciar Tomcat: `TOMCAT_HOME/bin/startup.sh` (Linux/Mac) o `startup.bat` (Windows)

**Opción B: Usando Maven**
```bash
mvn tomcat7:run
```

### Paso 5: Acceder a la Aplicación

- **URL:** http://localhost:8080/ecommerce-admin-1.0-SNAPSHOT
- **Login Admin:** http://localhost:8080/ecommerce-admin-1.0-SNAPSHOT/admin/login

## Credenciales de Prueba

### Administrador
- **Email:** admin@ecommerce.com
- **Contraseña:** admin123

### Usuarios Cliente (para pruebas)
- **Email:** juan.perez@example.com
- **Contraseña:** password123

## Endpoints Principales

### Autenticación
- `GET /admin/login` - Formulario de inicio de sesión
- `POST /admin/login` - Autenticación
- `GET /admin/logout` - Cerrar sesión

### Dashboard
- `GET /admin/dashboard` - Panel principal

### Productos
- `GET /admin/productos` - Listar productos
- `GET /admin/productos?action=crear` - Formulario crear
- `GET /admin/productos?action=editar&id=X` - Formulario editar
- `POST /admin/productos` (action=crear/editar/eliminar) - Operaciones CRUD

### Pedidos
- `GET /admin/pedidos` - Listar pedidos
- `POST /admin/pedidos` (action=actualizarEstado) - Cambiar estado

### Reseñas
- `GET /admin/resenas` - Listar reseñas
- `POST /admin/resenas` (action=eliminar) - Eliminar reseña

### Usuarios
- `GET /admin/usuarios` - Listar usuarios
- `POST /admin/usuarios` (action=cambiarEstado/eliminar) - Gestionar usuarios

## Modelo de Base de Datos

Ver documentación completa en:
- `database/ER-diagram.md` - Diagrama visual con Mermaid
- `database/ER-model.sql` - Esquema con comentarios detallados

### Tablas Principales
- **usuarios** - Usuarios del sistema (admin y clientes)
- **productos** - Catálogo de productos
- **pedidos** - Órdenes de compra
- **pedido_items** - Detalle de productos en pedidos
- **resenas** - Calificaciones y comentarios

## Características de Seguridad

- ✅ Contraseñas hasheadas con BCrypt (no se almacenan en texto plano)
- ✅ Filtro de autenticación en todas las rutas /admin/*
- ✅ Verificación de rol ADMIN en cada petición
- ✅ Uso de PreparedStatement para prevenir SQL Injection
- ✅ Validación de entrada en capa de negocio
- ✅ Manejo de sesiones con timeout automático
- ✅ Encoding UTF-8 en todas las respuestas

## Pruebas Manuales

### Checklist de Funcionalidad

- [ ] Login con credenciales correctas funciona
- [ ] Login con credenciales incorrectas muestra error
- [ ] No se puede acceder a /admin/* sin autenticación
- [ ] Crear producto funciona correctamente
- [ ] Editar producto actualiza los datos
- [ ] Eliminar producto funciona (o muestra error si hay pedidos)
- [ ] Actualizar estado de pedido funciona
- [ ] Eliminar reseña funciona
- [ ] Bloquear/Activar usuario funciona
- [ ] Cerrar sesión invalida la sesión
- [ ] Caracteres españoles (á, é, í, ó, ú, ñ) se muestran correctamente

## Solución de Problemas

### Error: MySQL Connection Failed
- Verificar que MySQL esté corriendo
- Verificar credenciales en `application.properties`
- Verificar que la base de datos `ecommerce_db` exista

### Error: 404 Not Found
- Verificar que Tomcat esté corriendo
- Verificar la URL correcta con el context path del WAR

### Error: Cannot find JSTL tags
- Verificar que las dependencias JSTL estén en pom.xml
- Limpiar y recompilar: `mvn clean package`

### Error: Caracteres españoles no se ven correctamente
- Verificar que EncodingFilter esté configurado en web.xml
- Verificar charset UTF-8 en la base de datos

## Estructura de Commits (Git)

```bash
git checkout -b feat-administracion
git add .
git commit -m "Implementar módulos de administración con Servlets, JSP y MySQL

- Agregar autenticación de administradores con BCrypt
- Implementar CRUD completo de productos
- Agregar gestión de pedidos con actualización de estado
- Implementar gestión de reseñas
- Agregar gestión de usuarios
- Crear dashboard con estadísticas
- Implementar filtros de seguridad
- Agregar arquitectura MVC completa
- Crear documentación y diagramas ER"
git push origin feat-administracion
```

## Autores

**Desarrollador:** [Tu Nombre]
**Fecha:** Marzo 2026
**Curso:** Aplicaciones Web - Plan 2023

## Licencia

Este proyecto es desarrollado con fines educativos para la asignatura de Aplicaciones Web en ITSON.
