# 📚 API REST Sistema de Biblioteca

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Maven](https://img.shields.io/badge/Maven-4.0.0-blue.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**Una API REST robusta y escalable para la gestión integral de sistemas de biblioteca**

</div>

## 📋 Descripción

Sistema de gestión bibliotecaria desarrollado con Spring Boot que proporciona una API REST completa para el manejo de recursos bibliográficos, usuarios, autores, editoriales y más. Diseñado con arquitectura empresarial y mejores prácticas de desarrollo.

## ✨ Características Principales

- 🔒 **Gestión de Usuarios**: Administración completa de usuarios y clientes
- 📖 **Catálogo de Libros**: CRUD completo para libros con categorización
- 👨‍💼 **Gestión de Autores**: Registro y administración de autores
- 🏢 **Control de Editoriales**: Manejo de casas editoriales
- 📰 **Revistas y Publicaciones**: Gestión de material periodístico
- 🎓 **Sistema Académico**: Gestión de alumnos y recursos académicos
- 🏢 **Proveedores**: Administración de proveedores y productos
- 🏛️ **Salas y Espacios**: Gestión de espacios físicos de la biblioteca

## 🛠️ Tecnologías Utilizadas

### Backend
- **Spring Boot 3.3.4** - Framework principal
- **Spring Data JPA** - Capa de persistencia
- **Spring Web** - API REST
- **Lombok** - Reducción de código boilerplate
- **Java 21** - Lenguaje de programación

### Base de Datos
- **MySQL** - Base de datos principal
- **PostgreSQL** - Soporte alternativo
- **Hibernate** - ORM

### Herramientas de Desarrollo
- **Maven** - Gestión de dependencias y construcción
- **Spring Boot DevTools** - Desarrollo ágil

## 🚀 Instalación y Configuración

### Prerrequisitos
- Java 21 o superior
- Maven 3.6+
- MySQL 8.0+ o PostgreSQL 12+
- IDE compatible (IntelliJ IDEA, Eclipse, VS Code)

### 1. Clonar el repositorio
```bash
git clone https://github.com/rfquispel/library-management-service.git
cd library-management-service
```

### 2. Configurar la base de datos
Editar `src/main/resources/application.properties`:

```properties
# Configuración MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca_db?serverTimezone=America/Lima
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

# Configuración JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Instalar dependencias y ejecutar
```bash
mvn clean install
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📡 Endpoints de la API

### 👥 Usuarios y Clientes
```
GET    /api/servicio/usuarios          # Listar usuarios
POST   /api/servicio/usuarios          # Crear usuario
PUT    /api/servicio/usuarios/{id}     # Actualizar usuario
DELETE /api/servicio/usuarios/{id}     # Eliminar usuario

GET    /api/servicio/clientes          # Gestión de clientes
```

### 📚 Gestión de Libros
```
GET    /api/servicio/libros           # Listar libros
POST   /api/servicio/libros           # Agregar libro
PUT    /api/servicio/libros/{id}      # Actualizar libro
DELETE /api/servicio/libros/{id}      # Eliminar libro
```

### 👨‍💼 Autores y Editoriales
```
GET    /api/servicio/autores          # Gestión de autores
GET    /api/servicio/editoriales      # Gestión de editoriales
```

### 🎓 Sistema Académico
```
GET    /api/servicio/alumnos          # Gestión de alumnos
GET    /api/servicio/salas            # Gestión de salas
```

### 📰 Publicaciones
```
GET    /api/servicio/revistas         # Gestión de revistas
```

### 🏢 Proveedores
```
GET    /api/servicio/proveedores      # Gestión de proveedores
GET    /api/servicio/productos        # Gestión de productos
```

## 🏗️ Arquitectura del Proyecto

```
src/
├── main/
│   ├── java/com/cibertec/rest/
│   │   ├── controller/          # Controladores REST
│   │   ├── entity/              # Entidades JPA
│   │   ├── repository/          # Repositorios de datos
│   │   ├── service/             # Lógica de negocio
│   │   └── ApiRestProyectoApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/                    # Pruebas unitarias
```

## 🔧 Configuración Avanzada

### Perfiles de Entorno
```properties
# Desarrollo
spring.profiles.active=dev

# Producción
spring.profiles.active=prod
```

### Configuración de Logging
```properties
logging.level.com.cibertec.rest=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

## 🧪 Pruebas

Ejecutar las pruebas unitarias:
```bash
mvn test
```

## 📦 Despliegue

### Construcción del JAR
```bash
mvn clean package
java -jar target/service/apiRestProyecto-0.0.1-SNAPSHOT.jar
```

### Docker (Opcional)
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/service/apiRestProyecto-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 🤝 Contribución

1. Fork del proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit de tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 📞 Contacto y Soporte

- **Autor**: Ricardo Fermin Quispe Lujan
- **GitHub**: [@rfquispel](https://github.com/rfquispel)
- **Repositorio**: [library-management-service](https://github.com/rfquispel/library-management-service.git)

## 🙏 Agradecimientos

- Spring Boot Team por el excelente framework
- Comunidad de desarrolladores Java
- Colaboradores del proyecto

---

<div align="center">

**⭐ Si este proyecto te ha sido útil, no olvides darle una estrella ⭐**

Made with ❤️ by [Ricardo Fermin Quispe Lujan](https://github.com/rfquispel)

</div>
