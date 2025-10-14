# Sistema de Gestión Hospitalaria 🏥

Aplicación web desarrollada con Spring Boot para la gestión integral de pacientes, historias clínicas y antecedentes médicos en entornos hospitalarios.

## ✨ Características Principales

- **Gestión de Pacientes**: Registro, búsqueda y administración de pacientes
- **Historias Clínicas**: Creación automática y gestión de historias clínicas
- **Antecedentes Médicos**: Registro completo de alergias, enfermedades previas, cirugías y otros antecedentes
- **Interfaz Responsiva**: Diseño moderno y fácil de usar
- **Autenticación Básica**: Sistema de login para personal administrativo

## 🛠 Tecnologías Utilizadas

- **Backend**: Java 21, Spring Boot 3.5.6
- **Base de Datos**: MySQL 8.0
- **Frontend**: Thymeleaf, Bootstrap 5, CSS3, JavaScript
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Autenticación**: Spring Security (básico)

## 🚀 Inicio Rápido

### Prerrequisitos

- **Java 21** o superior
- **MySQL 8.0** o superior
- **Maven 3.6** o superior

### Instalación y Ejecución

1. **Clonar el repositorio**
```bash
git clone https://github.com/RonaldoMeza/SistemaHospitalario.git
cd SistemaHospitalario
```

2. **Configurar la base de datos**
```sql
CREATE DATABASE hospital;
```

3. **Configurar conexión (opcional)**
   - Editar `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/hospital
   spring.datasource.username=root
   spring.datasource.password=tu_password
   ```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

5. **Acceder a la aplicación**
   - URL: `http://localhost:9090`
   - Credenciales por defecto: Consulta con el administrador

## 📁 Estructura del Proyecto

```
SistemaHospitalario/
├── src/main/java/com/hospital/
│   ├── config/           # Configuraciones
│   ├── modules/
│   │   ├── admin/        # Módulo administrativo
│   │   └── pacientes/    # Módulo de pacientes
│   │       ├── controller/  # Controladores web
│   │       ├── model/       # Entidades y DTOs
│   │       ├── repository/  # Repositorios JPA
│   │       └── service/     # Lógica de negocio
│   └── HospitalApplication.java
├── src/main/resources/
│   ├── templates/        # Plantillas Thymeleaf
│   └── static/          # Recursos estáticos
└── pom.xml              # Dependencias Maven
```

## 🔧 Mejoras Recientes

- ✅ **Corrección de visualización de antecedentes médicos**: Solucionado problema de estructuras HTML duplicadas
- ✅ **Configuración mejorada de ModelMapper**: Optimización del mapeo de entidades
- ✅ **Interfaz mejorada**: Mejor organización visual de tipos de antecedentes médicos

## 👥 Desarrollado por

**Ronaldo Meza** - Sistema de Gestión Hospitalaria

---

*Proyecto académico/universitario para la gestión eficiente de información médica.*
