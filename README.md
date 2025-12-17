# Gestión de Productos - Backend

API REST desarrollada con Spring Boot para la gestión de productos. Proporciona operaciones CRUD (Crear, Leer, Actualizar, Eliminar) para administrar productos en una base de datos MySQL.

## 📋 Descripción

Este proyecto es un backend RESTful que permite gestionar productos con información como nombre, descripción, precio y cantidad en stock. La aplicación está diseñada para ser consumida por aplicaciones frontend, con soporte CORS configurado para desarrollo local.

## 🛠️ Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación
- **Spring Boot 4.0.0**: Framework de desarrollo
- **Spring Data JPA**: Para acceso a datos y persistencia
- **MySQL**: Base de datos relacional
- **Lombok**: Para reducir código boilerplate
- **Maven**: Gestor de dependencias y construcción

## 📦 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **JDK 17** o superior
- **Maven 3.6+**
- **MySQL 8.0+** (o superior)
- Un IDE compatible con Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

## 🚀 Instalación y Configuración

### 1. Clonar el Repositorio

```bash
git clone <url-del-repositorio>
cd gestion-Productos-Backend
```

### 2. Configurar la Base de Datos

1. Crea una base de datos en MySQL:

```sql
CREATE DATABASE crud_app;
```

2. Configura las credenciales de conexión en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crud_app
spring.datasource.username=root
spring.datasource.password=tu_contraseña
```

**Nota**: Ajusta la URL, usuario y contraseña según tu configuración de MySQL.

### 3. Compilar el Proyecto

```bash
# Windows
mvnw.cmd clean install

# Linux/Mac
./mvnw clean install
```

### 4. Ejecutar la Aplicación

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

O ejecuta directamente la clase principal `GestionProductosBackendApplication` desde tu IDE.

La aplicación estará disponible en: `http://localhost:8080`

## 📁 Estructura del Proyecto

```
gestion-Productos-Backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── gestion/
│   │   │           └── productos/
│   │   │               ├── controller/          # Controladores REST
│   │   │               │   └── ProductoController.java
│   │   │               ├── model/               # Entidades JPA
│   │   │               │   └── Producto.java
│   │   │               ├── repository/          # Repositorios de datos
│   │   │               │   └── ProductoRepository.java
│   │   │               ├── exception/           # Manejo de excepciones
│   │   │               │   └── ResourceNotFoundException.java
│   │   │               └── GestionProductosBackendApplication.java
│   │   └── resources/
│   │       └── application.properties          # Configuración de la aplicación
│   └── test/                                    # Pruebas unitarias
└── pom.xml                                      # Configuración de Maven
```

## 🔌 Endpoints de la API

La API está disponible bajo el prefijo `/api/v1`. Todos los endpoints devuelven y aceptan JSON.

### Base URL
```
http://localhost:8080/api/v1
```

### Endpoints Disponibles

#### 1. Listar Todos los Productos
- **GET** `/api/v1/producto`
- **Descripción**: Obtiene una lista de todos los productos
- **Respuesta**: Array de objetos Producto
- **Ejemplo**:
```bash
curl http://localhost:8080/api/v1/producto
```

#### 2. Obtener Producto por ID
- **GET** `/api/v1/producto/{id}`
- **Descripción**: Obtiene un producto específico por su ID
- **Parámetros**: `id` (Long) - ID del producto
- **Respuesta**: Objeto Producto
- **Ejemplo**:
```bash
curl http://localhost:8080/api/v1/producto/1
```

#### 3. Crear Nuevo Producto
- **POST** `/api/v1/producto`
- **Descripción**: Crea un nuevo producto
- **Body** (JSON):
```json
{
  "nombre": "Producto Ejemplo",
  "descripcion": "Descripción del producto",
  "precio": 25000,
  "cantidad_stock": 100
}
```
- **Respuesta**: Objeto Producto creado
- **Ejemplo**:
```bash
curl -X POST http://localhost:8080/api/v1/producto \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop",
    "descripcion": "Laptop de alta gama",
    "precio": 1500000,
    "cantidad_stock": 50
  }'
```

#### 4. Actualizar Producto
- **PUT** `/api/v1/producto/{id}`
- **Descripción**: Actualiza un producto existente
- **Parámetros**: `id` (Long) - ID del producto a actualizar
- **Body** (JSON):
```json
{
  "nombre": "Producto Actualizado",
  "descripcion": "Nueva descripción",
  "precio": 30000,
  "cantidad_stock": 75
}
```
- **Respuesta**: Objeto Producto actualizado
- **Ejemplo**:
```bash
curl -X PUT http://localhost:8080/api/v1/producto/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop Actualizada",
    "descripcion": "Laptop actualizada",
    "precio": 1600000,
    "cantidad_stock": 45
  }'
```

#### 5. Eliminar Producto
- **DELETE** `/api/v1/producto/{id}`
- **Descripción**: Elimina un producto por su ID
- **Parámetros**: `id` (Long) - ID del producto a eliminar
- **Respuesta**:
```json
{
  "deleted": true
}
```
- **Ejemplo**:
```bash
curl -X DELETE http://localhost:8080/api/v1/producto/1
```

## 📊 Modelo de Datos

### Entidad Producto

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Long | Identificador único (auto-generado) |
| `nombre` | String | Nombre del producto |
| `descripcion` | String | Descripción del producto |
| `precio` | Integer | Precio del producto |
| `cantidad_stock` | Integer | Cantidad disponible en stock |

## ⚙️ Configuración

### application.properties

El archivo de configuración principal se encuentra en `src/main/resources/application.properties`:

```properties
# Nombre de la aplicación
spring.application.name=gestion-Productos-Backend

# Configuración de la base de datos
spring.datasource.url=jdbc:mysql://localhost:3306/crud_app
spring.datasource.username=root
spring.datasource.password=tu_contraseña

# Driver de MySQL
spring.datasource.driver-class-name=com.mysql.jdbc.Driver

# Configuración de JPA/Hibernate
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
```

### Configuración CORS

El controlador está configurado para aceptar peticiones desde `http://localhost:3000/` (típico para aplicaciones React). Para cambiar el origen permitido, modifica la anotación `@CrossOrigin` en `ProductoController.java`.

## 🧪 Pruebas

Para ejecutar las pruebas del proyecto:

```bash
mvnw.cmd test
```

## 🐛 Manejo de Errores

La aplicación maneja errores mediante la excepción personalizada `ResourceNotFoundException`, que se lanza cuando se intenta acceder a un recurso que no existe. Esta excepción devuelve un código HTTP 404 (Not Found).

## 📝 Notas Importantes

1. **Base de Datos**: La aplicación utiliza `ddl-auto=update`, lo que significa que Hibernate creará o actualizará automáticamente las tablas según las entidades. En producción, se recomienda usar `validate` o `none`.

2. **CORS**: La aplicación está configurada para aceptar peticiones desde `http://localhost:3000/`. Ajusta esta configuración según tus necesidades.

3. **Seguridad**: Esta es una versión básica sin autenticación ni autorización. Para producción, se recomienda implementar Spring Security.

4. **Validación**: Considera agregar validaciones de datos usando Bean Validation (JSR-303) para mejorar la robustez de la API.

## 🔄 Próximas Mejoras Sugeridas

- Implementar validación de datos de entrada
- Agregar autenticación y autorización con Spring Security
- Implementar paginación para listados grandes
- Agregar búsqueda y filtrado de productos
- Implementar manejo de imágenes para productos
- Agregar logging estructurado
- Implementar tests unitarios y de integración más completos
- Configurar variables de entorno para credenciales sensibles

## 👥 Contribución

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo LICENSE para más detalles.

## 📧 Contacto

Para preguntas o sugerencias, por favor abre un issue en el repositorio.

---

**Desarrollado con ❤️ usando Spring Boot**

