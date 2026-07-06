# TP-FINAL

# ☕ E-commerce API – Cafetería (TechLab)

API RESTful desarrollada en **Java** con **Spring Boot** para gestionar el catálogo de productos, categorías y el carrito de compras de una cafetería online.

Proyecto final integrador del curso de Java Backend.

---

## 📌 Descripción del desarrollo

- Administrar el catálogo de **productos** (café, pastelería, sandwiches, etc.), con nombre, precio, stock e imagen, asociados a una **categoría**.
- Administrar **categorías** de productos.
- Gestionar **carritos de compras**: crearlos, agregarles productos (descontando stock), vaciarlos y eliminarlos.
- Validar los datos de entrada y devolver errores claros y con el código HTTP correcto ante situaciones como productos/categorías/carritos inexistentes, stock insuficiente o nombres vacíos.


---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java | Lenguaje principal |
| Spring Boot | Framework backend (Web, Validation) |
| Spring Data JPA | Persistencia y acceso a datos |
| Jakarta Bean Validation | Validación de entidades (`@NotBlank`, `@Positive`, etc.) |
| Lombok | Reducción de boilerplate (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`) |
| MySQL | Base de datos relacional |
| Maven | Gestión de dependencias |

---

## 📂 Estructura del proyecto

```
com.tehlab.ecommerce
├── config/
│   └── WebConfig.java              → Configuración CORS
├── controller/
│   ├── ProductoController.java     → Endpoints de productos
│   ├── CategoriaController.java    → Endpoints de categorías
│   └── CarritoController.java      → Endpoints de carrito
├── exception/
│   ├── GlobalExceptionHandler.java → Manejo centralizado de errores (@RestControllerAdvice)
│   ├── ProductoNoEncontrado.java
│   ├── CategoriaNoEncontrada.java
│   ├── CarritoNoEncontrado.java
│   ├── CategoriaNombreInvalido.java
│   └── StockInsuficiente.java
├── model/
│   ├── Producto.java                → Entidad JPA
│   ├── Categoria.java               → Entidad JPA
│   └── Carrito.java                 → Entidad JPA (relación ManyToMany con Producto)
├── repository/
│   ├── ProductoRepository.java
│   ├── CategoriaRepository.java
│   └── CarritoRepository.java
├── service/
│   ├── Pedido.java                  → Lógica de negocio de productos
│   ├── CategoriaService.java        → Lógica de negocio de categorías
│   └── CarritoService.java          → Lógica de negocio del carrito
└── EcommerceApplication.java         → Clase principal + carga de datos iniciales
```

### Modelo de datos

**Categoria**
- `id`, `nombre` (obligatorio, hasta 50 caracteres), `descripcion` (hasta 200 caracteres).

**Producto**
- `id`, `nombre` (obligatorio), `precio` (positivo), `stock` (≥ 0), `imagenUrl`, `categoria` (relación `@ManyToOne` con `Categoria`).

**Carrito**
- `id`, `productos` (relación `@ManyToMany` con `Producto`, mapeada mediante la tabla intermedia `carrito_productos`).

Al iniciar la aplicación, si no hay categorías cargadas, se insertan automáticamente 3 categorías (*Café*, *Pastelería*, *Sandwiches*) y 10 productos de ejemplo con sus imágenes, para poder probar la API sin cargar datos a mano.

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos

- Java 8 o superior
- Maven (o el wrapper `./mvnw` incluido en el proyecto)
- MySQL corriendo localmente

### Pasos

1. Cloná el repositorio:
   ```bash
   git clone https://github.com/<usuario>/<nombre-repo>.git
   cd <nombre-repo>
   ```

2. Creá la base de datos en MySQL:
   ```sql
   CREATE DATABASE ecommerce_db;
   ```

3. Configurá las credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
   spring.datasource.username=root
   spring.datasource.password=tu_password
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

4. Ejecutá la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```

5. La API queda disponible en:
   ```
   http://localhost:8080
   ```

---

## 📡 Endpoints

### Categorías (`/categorias`)

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/categorias` | Lista todas las categorías |
| GET | `/categorias/{id}` | Obtiene una categoría por ID |
| POST | `/categorias` | Crea una nueva categoría |
| PUT | `/categorias/{id}` | Actualiza nombre y descripción de una categoría |
| DELETE | `/categorias/{id}` | Elimina una categoría |

### Productos (`/productos`)

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/productos` | Lista todos los productos |
| GET | `/productos/{id}` | Obtiene un producto por ID |
| POST | `/productos` | Crea un nuevo producto |
| PUT | `/productos/{id}` | Actualiza un producto |
| DELETE | `/productos/{id}` | Elimina un producto |
| GET | `/productos/nombre/{nombre}` | Busca productos cuyo nombre contenga el texto indicado |
| GET | `/productos/categoria/{categoria}` | Busca productos por nombre de categoría (case-insensitive) |

### Carrito (`/carritos`)

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/carritos` | Lista todos los carritos |
| GET | `/carritos/{id}` | Obtiene un carrito por ID |
| POST | `/carritos` | Crea un carrito vacío |
| POST | `/carritos/{carritoId}/productos/{productoId}` | Agrega un producto al carrito (descuenta 1 unidad de stock) |
| DELETE | `/carritos/{id}/vaciar` | Vacía los productos del carrito |
| DELETE | `/carritos/{id}` | Elimina el carrito |

---

## ⚠️ Manejo de errores

El manejo de excepciones está centralizado en `GlobalExceptionHandler` (`@RestControllerAdvice`), que traduce cada excepción de negocio a una respuesta HTTP consistente:

| Excepción | Código HTTP | Cuándo se lanza |
|---|---|---|
| `ProductoNoEncontrado` | 404 Not Found | Se busca/actualiza/elimina un producto con un ID inexistente |
| `CategoriaNoEncontrada` | 404 Not Found | Se busca/actualiza/elimina una categoría con un ID inexistente |
| `CarritoNoEncontrado` | 404 Not Found | Se busca/actualiza/elimina un carrito con un ID inexistente |
| `CategoriaNombreInvalido` | 400 Bad Request | Se intenta guardar una categoría sin nombre |
| `StockInsuficiente` | 400 Bad Request | Se intenta agregar al carrito un producto sin stock, o se guarda/actualiza un producto con stock negativo |
| `MethodArgumentNotValidException` | 400 Bad Request | Falla alguna validación `@Valid` de los DTOs/entidades (por ejemplo, precio negativo o nombre vacío), devolviendo un mapa `campo → mensaje` |

---

## 🌐 CORS

`WebConfig` habilita CORS para todos los orígenes (`*`) y los métodos `GET`, `POST`, `PUT` y `DELETE`, permitiendo que cualquier frontend consuma la API durante el desarrollo.



---

## 👤 Autor

*Ariana Milagros Gonzalez*

---