# P5 - Digital Academy - Java - Fundamentals

### Fecha: 16/07/2026

## OOP - Abstraction

Simplificar la complejidad de un sistema al enfocarnos en las características esenciales y ocultando los detalles de implementación. (Centrarnos en el Qué hace? y no el Como lo hace?)

---

# Encapsulation

Principio de agrupar datos (atributos) y métodos que operan sobre esos datos en una única unidad llamada clase. También se refiere a restringir el acceso directo a algunos de los componentes de un objeto y solo permitir la manipulación de ellos a través de métodos específicos.

---

## Mappers

## 1. ¿Qué es un Mapper?

Un **mapper** es un componente cuya responsabilidad es **transformar datos de un tipo a otro**.

En arquitectura MVC + Repository, los mappers se usan para:

- Convertir **Model → DTO** (para la View).
- Convertir **DTO → Model** (para el Controller/Service).
- Adaptar estructuras entre capas sin acoplarlas.
- Cumplir **SRP**: una única responsabilidad → transformar datos.
- Cumplir **OCP**: puedes añadir nuevos mappers sin modificar los existentes.

---

## 2. ¿Por qué necesitamos mappers?

### Sin mapper
Las capas se acoplan entre sí:

- El Controller conoce detalles del Model.
- La View recibe objetos internos del dominio.
- El Service mezcla lógica con transformación de datos.

Esto **rompe SRP** y **OCP**.

### Con mapper
Cada capa trabaja con su propio tipo de dato:

- Controller → recibe DTOs  
- Service → trabaja con Models  
- View → muestra DTOs  
- Repository → maneja entidades internas  

El mapper es el “traductor” entre mundos.

---

## 3. Ejemplo básico de Model y DTO

### Model (dominio)
```java
public class Product {
    private Integer id;
    private String name;
    private Double price;
}
```

### DTO (para la View)
```java
public record ProductDto(Integer id, String name, Double price) {}
```

---

## 4. Mapper unidireccional (Model → DTO)

```java
public class ProductMapper {

    public ProductDto toDto(Product product) {
        return new ProductDto(
            product.getId(),
            product.getName(),
            product.getPrice()
        );
    }
}
```

✔️ Útil cuando solo necesitas mostrar datos  
❌ No convierte DTO → Model

---

## 5. Mapper bidireccional (Model ↔ DTO)

```java
public class ProductMapper {

    public ProductDto toDto(Product product) {
        return new ProductDto(
            product.getId(),
            product.getName(),
            product.getPrice()
        );
    }

    public Product toModel(ProductDto dto) {
        Product product = new Product();
        product.setId(dto.id());
        product.setName(dto.name());
        product.setPrice(dto.price());
        return product;
    }
}
```

✔️ Convierte en ambos sentidos  
✔️ Ideal para formularios, APIs REST, MVC  
✔️ Cumple SRP y OCP

---

## 6. Integración del mapper en MVC

### Controller
```java
public class ProductController {

    private final ProductService service = new ProductService();
    private final ProductMapper mapper = new ProductMapper();

    public ProductDto getProduct(Integer id) {
        Product product = service.findById(id);
        return mapper.toDto(product);
    }

    public void createProduct(ProductDto dto) {
        Product product = mapper.toModel(dto);
        service.save(product);
    }
}
```

---

## 7. Flujo completo con Mapper

```text
[View] → muestra DTOs
      |
      v
[Controller] → recibe DTOs y los convierte a Model
      |
      v
[Service] → aplica reglas de negocio usando Models
      |
      v
[Repository] → guarda Models en la base de datos en memoria

[Model] → representa los datos internos del dominio
      |
      v
[Mapper] → convierte Model ↔ DTO entre capas
```

---

## 8. Buenas prácticas con mappers

- Mantenerlos **pequeños y específicos** por entidad.  
- Usar **records** para DTOs.  
- No mezclar lógica de negocio dentro del mapper.  
- Evitar que el Controller o Service hagan transformaciones manuales.  
- Crear mappers bidireccionales cuando la capa View envía datos al Controller.

---

