# Miniblog REST API

Aplicación REST desarrollada con Spring Boot para la gestión de un miniblog. Permite gestionar roles, usuarios, personas y publicaciones.

## Requisitos Previos

- Java 21 o superior
- Maven 3.6 o superior
- PostgreSQL 12 o superior
- Un editor de código o IDE (recomendado: IntelliJ IDEA, Eclipse, VS Code)

## Estructura del Proyecto

```
solucionjava/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── miniblog/
│   │   │           ├── MiniblogApplication.java
│   │   │           ├── controller/     # Controladores REST
│   │   │           ├── dto/            # Objetos de transferencia de datos
│   │   │           ├── entity/         # Entidades JPA
│   │   │           ├── repository/     # Repositorios JPA
│   │   │           └── service/        # Servicios de negocio
│   │   └── resources/
│   │       └── application.properties  # Configuración de la aplicación
├── database/
│   └── ddl.sql                         # Script DDL de la base de datos
├── pom.xml                             # Configuración de Maven
└── README.md                           # Este archivo
```

## Configuración de la Base de Datos

### Paso 1: Instalar PostgreSQL

Si no tienes PostgreSQL instalado, descárgalo e instálalo desde: https://www.postgresql.org/download/

### Paso 2: Crear la Base de Datos

1. Abre una terminal o línea de comandos
2. Conéctate a PostgreSQL:
   ```bash
   psql -U postgres
   ```
3. Ingresa la contraseña cuando se solicite: `123456789`
4. Crea la base de datos:
   ```sql
   CREATE DATABASE blog;
   ```
5. Sal de psql:
   ```sql
   \q
   ```

### Paso 3: Ejecutar el Script DDL

1. Ejecuta el script DDL para crear las tablas:
   ```bash
   psql -U postgres -d blog -f database/ddl.sql
   ```
   
   O desde psql:
   ```bash
   psql -U postgres -d blog
   ```
   Luego copia y pega el contenido de `database/ddl.sql`

## Compilación y Ejecución

### Opción 1: Usando Maven directamente

1. **Compilar el proyecto:**
   ```bash
   mvn clean compile
   ```

2. **Ejecutar la aplicación:**
   ```bash
   mvn spring-boot:run
   ```

### Opción 2: Crear JAR y ejecutarlo

1. **Crear el JAR ejecutable:**
   ```bash
   mvn clean package
   ```

2. **Ejecutar el JAR:**
   ```bash
   java -jar target/miniblog-api-1.0.0.jar
   ```

### Opción 3: Usando un IDE

1. Abre el proyecto en tu IDE (IntelliJ IDEA, Eclipse, etc.)
2. Asegúrate de que Maven haya descargado todas las dependencias
3. Ejecuta la clase `MiniblogApplication.java`

## Verificar que la Aplicación Está Funcionando

Una vez que la aplicación esté ejecutándose, deberías ver mensajes en la consola indicando que el servidor está escuchando en el puerto 8080.

Puedes verificar que está funcionando accediendo a:
- http://localhost:8080/api/roles

Deberías recibir una respuesta JSON (probablemente una lista vacía o con datos de ejemplo si ejecutaste el script DDL completo).

## Endpoints de la API

### Roles (CRUD Completo)

- **GET** `/api/roles` - Obtener todos los roles
- **GET** `/api/roles/{id}` - Obtener un rol por ID
- **POST** `/api/roles` - Crear un nuevo rol
- **PUT** `/api/roles/{id}` - Actualizar un rol
- **DELETE** `/api/roles/{id}` - Eliminar un rol

### Usuarios (CRUD Completo)

- **GET** `/api/usuarios` - Obtener todos los usuarios
- **GET** `/api/usuarios/{id}` - Obtener un usuario por ID
- **POST** `/api/usuarios` - Crear un nuevo usuario
- **PUT** `/api/usuarios/{id}` - Actualizar un usuario
- **DELETE** `/api/usuarios/{id}` - Eliminar un usuario

### Personas (CRUD Completo)

- **GET** `/api/personas` - Obtener todas las personas
- **GET** `/api/personas/{id}` - Obtener una persona por ID
- **POST** `/api/personas` - Crear una nueva persona
- **PUT** `/api/personas/{id}` - Actualizar una persona
- **DELETE** `/api/personas/{id}` - Eliminar una persona

### Publicaciones (Registro y Consultas)

- **GET** `/api/publicaciones` - Obtener todas las publicaciones
- **GET** `/api/publicaciones/{id}` - Obtener una publicación por ID
- **GET** `/api/publicaciones/persona/{personaId}` - Obtener publicaciones por persona
- **POST** `/api/publicaciones` - Crear una nueva publicación

## Ejemplos de Uso

### Crear un Rol

```bash
curl -X POST http://localhost:8080/api/roles \
  -H "Content-Type: application/json" \
  -d '{"tipo": "Editor"}'
```

### Crear un Usuario

```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "usuario": "nuevo_usuario",
    "contraseña": "password123",
    "estado": "Activo"
  }'
```

### Crear una Persona

```bash
curl -X POST http://localhost:8080/api/personas \
  -H "Content-Type: application/json" \
  -d '{
    "nombres": "Carlos",
    "apellidos": "Rodríguez",
    "sexo": "Masculino",
    "pais": "Colombia",
    "direccion": "Calle 123",
    "idUsuario": 1
  }'
```

### Crear una Publicación

```bash
curl -X POST http://localhost:8080/api/publicaciones \
  -H "Content-Type: application/json" \
  -d '{
    "cuerpo": "Esta es mi primera publicación en el miniblog.",
    "idPersona": 1
  }'
```

### Obtener todas las publicaciones de una persona

```bash
curl http://localhost:8080/api/publicaciones/persona/1
```

## Configuración

La configuración de la aplicación se encuentra en `src/main/resources/application.properties`:

- **Puerto del servidor:** 8080
- **Base de datos:** blog
- **Usuario:** postgres
- **Contraseña:** 123456789

Si necesitas cambiar estos valores, edita el archivo `application.properties`.

## Solución de Problemas

### Error de conexión a la base de datos

- Verifica que PostgreSQL esté ejecutándose
- Verifica que la base de datos `blog` exista
- Verifica que el usuario y contraseña sean correctos
- Verifica que el puerto de PostgreSQL sea 5432 (por defecto)

### Error al compilar

- Verifica que tengas Java 21 instalado: `java -version`
- Verifica que tengas Maven instalado: `mvn -version`
- Limpia y recompila: `mvn clean install`

### Puerto 8080 ya en uso

- Cambia el puerto en `application.properties`: `server.port=8081`
- O detén el proceso que está usando el puerto 8080

## Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Lombok** (para reducir código boilerplate)

## Notas

- La aplicación usa `spring.jpa.hibernate.ddl-auto=validate`, lo que significa que Hibernate validará el esquema pero no lo creará automáticamente. Por eso es importante ejecutar el script DDL primero.
- Las contraseñas se almacenan en texto plano. En un entorno de producción, deberías usar hash (por ejemplo, BCrypt).

