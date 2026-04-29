# Servicio de Gestión de Vehículos

API REST construida con **Spring Boot 4** y **Java 21** para gestionar un catálogo de vehículos. Permite crear, consultar, actualizar y eliminar registros de vehículos con validaciones de datos incorporadas. Utiliza base de datos H2 en memoria con datos de ejemplo precargados al iniciar.

---

## Tabla de Contenidos

- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Cómo ejecutar](#cómo-ejecutar)
- [Base de datos H2](#base-de-datos-h2)
- [Endpoints de la API](#endpoints-de-la-api)
- [Modelo de Datos](#modelo-de-datos)
- [Validaciones](#validaciones)
- [Uso con Postman](#uso-con-postman)
- [Estructura del Proyecto](#estructura-del-proyecto)

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.6 |
| Spring Data JPA | — |
| H2 Database | En memoria |
| Lombok | — |
| Maven | 3.x |

---

## Requisitos Previos

- **JDK 21** instalado y configurado en `JAVA_HOME`
- **Maven 3.6+** (o usar el wrapper `./mvnw` incluido)
- **Git**

---

## Cómo ejecutar

```bash
# Clonar el repositorio
git clone git@github.com:vision-st/servicio-vehiculos-gestion.git
cd servicio-vehiculos-gestion

# Compilar y ejecutar con el wrapper de Maven
./mvnw spring-boot:run

# Alternativamente con Maven instalado
mvn spring-boot:run
```

La aplicación levanta en `http://localhost:8080`.

Al iniciar se crean automáticamente 4 vehículos de ejemplo:

| ID | Marca | Modelo | Año | Patente |
|---|---|---|---|---|
| 1 | Mazda | CX-5 | 2024 | RZ2024 |
| 2 | Subaru | Forester | 2026 | SF2026 |
| 3 | Toyota | RAV4 | 2023 | TR2023 |
| 4 | Mazda | 3 | 2022 | M32022 |

> **Nota:** La base de datos es in-memory. Los datos se pierden al detener la aplicación y se recrean al volver a iniciarla.

---

## Base de Datos H2

La consola web de H2 está disponible en:

```
http://localhost:8080/h2-console
```

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:vehiculosdb` |
| Usuario | `sa` |
| Contraseña | *(vacío)* |

---

## Endpoints de la API

**Base URL:** `http://localhost:8080/api/vehiculos`

---

### 1. Listar todos los vehículos

```
GET /api/vehiculos
```

**Request:** Sin cuerpo.

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "marca": "Mazda",
    "modelo": "CX-5",
    "anio": 2024,
    "patente": "RZ2024"
  },
  {
    "id": 2,
    "marca": "Subaru",
    "modelo": "Forester",
    "anio": 2026,
    "patente": "SF2026"
  }
]
```

---

### 2. Obtener vehículo por ID

```
GET /api/vehiculos/{id}
```

| Parámetro | Tipo | Descripción |
|---|---|---|
| `id` | Long (path) | ID del vehículo |

**Response `200 OK`:**
```json
{
  "id": 1,
  "marca": "Mazda",
  "modelo": "CX-5",
  "anio": 2024,
  "patente": "RZ2024"
}
```

**Response `404 Not Found`:** Si el ID no existe.

---

### 3. Buscar vehículos por marca

```
GET /api/vehiculos/marca/{marca}
```

| Parámetro | Tipo | Descripción |
|---|---|---|
| `marca` | String (path) | Marca a buscar (insensible a mayúsculas) |

**Ejemplo:** `GET /api/vehiculos/marca/mazda`

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "marca": "Mazda",
    "modelo": "CX-5",
    "anio": 2024,
    "patente": "RZ2024"
  },
  {
    "id": 4,
    "marca": "Mazda",
    "modelo": "3",
    "anio": 2022,
    "patente": "M32022"
  }
]
```

---

### 4. Crear un vehículo

```
POST /api/vehiculos
Content-Type: application/json
```

**Request Body:**
```json
{
  "marca": "Honda",
  "modelo": "Civic",
  "anio": 2025,
  "patente": "HC2025"
}
```

**Response `201 Created`:**
```json
{
  "id": 5,
  "marca": "Honda",
  "modelo": "Civic",
  "anio": 2025,
  "patente": "HC2025"
}
```

**Response `400 Bad Request`:** Si algún campo no pasa las validaciones.

---

### 5. Actualizar un vehículo

```
PUT /api/vehiculos/{id}
Content-Type: application/json
```

| Parámetro | Tipo | Descripción |
|---|---|---|
| `id` | Long (path) | ID del vehículo a actualizar |

**Request Body:**
```json
{
  "marca": "Honda",
  "modelo": "Civic Sport",
  "anio": 2025,
  "patente": "HC2025"
}
```

**Response `200 OK`:**
```json
{
  "id": 5,
  "marca": "Honda",
  "modelo": "Civic Sport",
  "anio": 2025,
  "patente": "HC2025"
}
```

**Response `404 Not Found`:** Si el ID no existe.

---

### 6. Eliminar un vehículo

```
DELETE /api/vehiculos/{id}
```

| Parámetro | Tipo | Descripción |
|---|---|---|
| `id` | Long (path) | ID del vehículo a eliminar |

**Response `200 OK`:** Cuerpo vacío.

**Response `404 Not Found`:** Si el ID no existe.

---

## Modelo de Datos

```
Vehiculo
├── id       Long     Auto-generado (PK)
├── marca    String   Marca del vehículo     [obligatorio]
├── modelo   String   Modelo del vehículo    [obligatorio]
├── anio     int      Año de fabricación     [min: 1900, max: 2027]
└── patente  String   Patente (única)        [formato: AA1234]
```

---

## Validaciones

| Campo | Regla | Mensaje de Error |
|---|---|---|
| `marca` | No puede estar vacío | "La marca es obligatoria" |
| `modelo` | No puede estar vacío | "El modelo es obligatorio" |
| `anio` | Mínimo 1900, máximo 2027 | "Año no válido" / "Año fuera de rango" |
| `patente` | Patrón `^[A-Z]{2}[0-9]{4}$` | "Formato de patente inválido (ej: AA1234)" |

**Formato de patente:** 2 letras mayúsculas seguidas de 4 dígitos. Ejemplos válidos: `AB1234`, `RZ2024`, `HC2025`.

---

## Uso con Postman

### ¿Qué son los Environments en Postman?

Un **Environment** en Postman es un conjunto de variables que puedes reutilizar en todas tus requests. En lugar de escribir `http://localhost:8080` en cada URL, defines una variable `{{base_url}}` una sola vez en el environment. El beneficio principal es que cuando tu API cambia de servidor (de local a producción, por ejemplo), solo cambias el environment activo — todas las requests se actualizan automáticamente sin tocar nada más.

**Beneficios concretos:**
- Cambia entre `local`, `desarrollo` y `producción` con un clic
- Evita errores de copiar/pegar URLs
- Comparte la colección con el equipo: cada uno activa su propio environment
- Puedes guardar tokens de autenticación o IDs dinámicos como variables

---

### Paso 1 — Crear el Environment

1. Abre Postman y ve a **Environments** (ícono de ojo en la esquina superior derecha)
2. Haz clic en **+** para crear uno nuevo
3. Nómbralo `Vehiculos - Local`
4. Agrega las siguientes variables:

| Variable | Initial Value | Current Value |
|---|---|---|
| `base_url` | `http://localhost:8080` | `http://localhost:8080` |
| `vehiculo_id` | `1` | `1` |

5. Haz clic en **Save**
6. Activa el environment seleccionándolo en el selector de la esquina superior derecha

---

### Paso 2 — Crear la Colección

1. En Postman ve a **Collections** → **+** → **Blank Collection**
2. Nómbrala `Servicio Vehículos`
3. Agrega las siguientes requests:

---

#### Request 1: Listar todos los vehículos

| Campo | Valor |
|---|---|
| Método | `GET` |
| URL | `{{base_url}}/api/vehiculos` |

---

#### Request 2: Obtener vehículo por ID

| Campo | Valor |
|---|---|
| Método | `GET` |
| URL | `{{base_url}}/api/vehiculos/{{vehiculo_id}}` |

Cambia `vehiculo_id` en el environment para probar distintos IDs.

---

#### Request 3: Buscar por marca

| Campo | Valor |
|---|---|
| Método | `GET` |
| URL | `{{base_url}}/api/vehiculos/marca/mazda` |

---

#### Request 4: Crear vehículo

| Campo | Valor |
|---|---|
| Método | `POST` |
| URL | `{{base_url}}/api/vehiculos` |
| Headers | `Content-Type: application/json` |

**Body (raw → JSON):**
```json
{
  "marca": "Honda",
  "modelo": "Civic",
  "anio": 2025,
  "patente": "HC2025"
}
```

---

#### Request 5: Actualizar vehículo

| Campo | Valor |
|---|---|
| Método | `PUT` |
| URL | `{{base_url}}/api/vehiculos/{{vehiculo_id}}` |
| Headers | `Content-Type: application/json` |

**Body (raw → JSON):**
```json
{
  "marca": "Honda",
  "modelo": "Civic Sport",
  "anio": 2025,
  "patente": "HC2025"
}
```

---

#### Request 6: Eliminar vehículo

| Campo | Valor |
|---|---|
| Método | `DELETE` |
| URL | `{{base_url}}/api/vehiculos/{{vehiculo_id}}` |

---

### Paso 3 — Tip: Capturar el ID automáticamente

En la request de **Crear vehículo** puedes agregar un script en la pestaña **Tests** de Postman para guardar el ID del vehículo creado directamente en el environment:

```javascript
const response = pm.response.json();
pm.environment.set("vehiculo_id", response.id);
```

Así, después de crear un vehículo, `{{vehiculo_id}}` se actualiza automáticamente y puedes usar las requests de Actualizar y Eliminar sin cambiar nada manualmente.

---

## Estructura del Proyecto

```
vehiculos/
├── src/
│   ├── main/
│   │   ├── java/com/duoc/vehiculos/
│   │   │   ├── VehiculosApplication.java       # Entry point
│   │   │   └── api/
│   │   │       ├── controller/
│   │   │       │   └── VehiculoController.java # Endpoints REST
│   │   │       ├── dto/
│   │   │       │   └── VehiculoDTO.java        # Objeto de transferencia
│   │   │       ├── model/
│   │   │       │   └── Vehiculo.java           # Entidad JPA
│   │   │       ├── repository/
│   │   │       │   └── VehiculoRepository.java # Acceso a datos
│   │   │       └── services/
│   │   │           ├── VehiculoService.java    # Interfaz de servicio
│   │   │           └── VehiculoServiceImpl.java
│   │   └── resources/
│   │       ├── application.properties          # Configuración
│   │       └── data.sql                        # Datos iniciales
│   └── test/
│       └── java/com/duoc/vehiculos/
│           └── VehiculosApplicationTests.java
├── .gitignore
├── pom.xml
└── README.md
```

---

## Licencia

Proyecto académico — DUOC UC, Backend I, Semana 8.
