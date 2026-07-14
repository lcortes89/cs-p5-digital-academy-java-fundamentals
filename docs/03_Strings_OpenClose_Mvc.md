# P5 - Digital Academy - Java - Fundamentals

### Fecha: 14/07/2026

## Strings

## 1. Creación de Strings

### Formas básicas
```java
String name = "pepa";                 // Literal
String city = new String("Paris");    // Constructor (no recomendado)
```

### Bloques de texto
Permiten escribir cadenas multilínea de forma limpia.

```java
String text = """
        Esta es una cadena
        que ocupa varias líneas
        de texto.
        """;
```

**Ventajas:**
- Respeta saltos de línea.
- Ideal para JSON, SQL, HTML, plantillas.

---

## 2. Métodos comunes de `String`

### Propiedades y transformaciones
```java
pepa.length();        // 4
pepa.charAt(0);       // 'p'
pepa.toLowerCase();   // "pepa"
pepa.toUpperCase();   // "PEPA"
pepa.trim();          // elimina espacios al inicio y final
pepa.replace('e', 'o'); // "popa"
```

### Comparación
```java
pepa.equals(pepe); // false
```

**Importante:**  
`String` es **inmutable** → cada operación devuelve un nuevo objeto.

---

## 3. Formas de construir Strings dinámicamente

### 3.1 Concatenación tradicional
```java
String phrase = "I have " + quantity + " " + animal + " and his name is " + name;
```
✔️ Simple  
❌ Ineficiente en bucles (crea muchos objetos)

---

### 3.2 `StringBuilder`
```java
StringBuilder phrase2 = new StringBuilder();
phrase2.append("I have ")
       .append(quantity.toString())
       .append(" " + animal)
       .append(" and his name is ")
       .append(name);
```

✔️ Eficiente  
✔️ Ideal para concatenaciones repetidas  
❌ No es inmutable

---

### 3.3 `String.format`
```java
String phrase3 = String.format("I have %d %s and his name is %s", quantity, animal, name);
```

✔️ Legible  
✔️ Similar a printf  
❌ Ligeramente más lento que concatenación simple

---

### 3.4 `MessageFormat`
```java
String phrase4 = MessageFormat.format("I have {0} {1} and his name is {2}", quantity, animal, name);
```

✔️ Ideal para internacionalización (i18n)  
✔️ No depende de formato tipo printf  
❌ Menos usado en código moderno

---

## 4. Comparativa de técnicas

| Técnica | Ventajas | Desventajas | Uso recomendado |
|--------|----------|-------------|-----------------|
| `+` concatenación | Simple | Ineficiente en bucles | Strings pequeños |
| `StringBuilder` | Muy eficiente | Verboso | Concatenaciones múltiples |
| `String.format` | Legible | Menos eficiente | Mensajes formateados |
| `MessageFormat` | i18n | Sintaxis distinta | Aplicaciones multilenguaje |

---

## 5. Buenas prácticas con Strings en backend Java
- Preferir **literals** en vez de `new String()`.  
- Usar **StringBuilder** en operaciones repetitivas.  
- Para plantillas → **text blocks**.  
- Para mensajes formateados → `String.format`.  
- Para internacionalización → `MessageFormat`.  
- Recordar que `String` es **inmutable** → cada operación crea un nuevo objeto.

---

## Open / Close

## 1. ¿Qué establece el OCP?

El **Open/Closed Principle** indica que:

> **Una clase debe estar abierta a extensión pero cerrada a modificación.**

Esto significa que **podemos añadir nuevo comportamiento sin cambiar el código existente**, evitando romper funcionalidades previas.

---

## 2. ¿Por qué es importante?

- Evita efectos secundarios al modificar clases ya probadas.  
- Facilita la evolución del sistema sin riesgo.  
- Permite añadir nuevas variantes sin tocar el código base.  
- Reduce el acoplamiento y mejora la mantenibilidad.  
- Se apoya en **abstracción** y **polimorfismo**.

---

## 3. Señales de que NO se cumple OCP

- Cada vez que añades una nueva funcionalidad, tienes que modificar la misma clase.  
- La clase tiene múltiples `if/else` o `switch` para manejar variantes.  
- Cambios frecuentes en clases que deberían ser estables.  
- Código rígido y difícil de extender.

---

## 4. Ejemplo que viola OCP

```java
public class PaymentService {

    public void pay(String method) {
        if (method.equals("paypal")) {
            // lógica PayPal
        } else if (method.equals("creditcard")) {
            // lógica tarjeta
        } else if (method.equals("bizum")) {
            // lógica Bizum
        }
    }
}
```

### Problema
Cada vez que añadimos un nuevo método de pago, **tenemos que modificar la clase** → violación del OCP.

---

## 5. Ejemplo correcto aplicando OCP

### 1. Crear una abstracción
```java
public interface PaymentMethod {
    void pay();
}
```

### 2. Implementar variantes sin tocar el código existente
```java
public class PayPalPayment implements PaymentMethod {
    public void pay() {
        System.out.println("Paying with PayPal");
    }
}

public class CreditCardPayment implements PaymentMethod {
    public void pay() {
        System.out.println("Paying with Credit Card");
    }
}
```

### 3. Usar polimorfismo en el servicio
```java
public class PaymentService {
    public void process(PaymentMethod method) {
        method.pay();
    }
}
```

### Ventajas
- Para añadir un nuevo método de pago → **creas una nueva clase**, no modificas las existentes.  
- El sistema crece sin romper nada.  
- Cumple OCP.

---

## 6. Buenas prácticas para aplicar OCP

- Programar contra **interfaces**, no implementaciones.  
- Evitar `switch` o `if` para manejar variantes → usar polimorfismo.  
- Usar patrones como **Strategy**, **Decorator**, **Factory Method**.  
- Mantener clases pequeñas y con responsabilidades claras (SRP).  
- Añadir nuevas funcionalidades mediante **extensión**, no modificación.

---

## MVC

## 1. ¿Qué es MVC?

El patrón **Model–View–Controller (MVC)** separa la aplicación en tres capas:

### Model
- Representa los **datos** y la **lógica de negocio**.
- Contiene entidades, validaciones y reglas.

### View
- Representa la **interfaz** o la salida.
- En aplicaciones backend suele ser JSON, HTML o texto.

### Controller
- Recibe las **peticiones**, coordina el flujo y devuelve respuestas.
- No contiene lógica de negocio.

---

## 2. ¿Qué es la capa Repositorio?

La capa **Repository** actúa como intermediaria entre el **Model** y la **base de datos**.

### Responsabilidades
- Acceder a los datos.  
- Guardar, actualizar, eliminar y consultar.  
- Abstraer la fuente de datos (memoria, archivo, DB real).

### Beneficios
- Cumple **SRP**: una sola responsabilidad → acceso a datos.  
- Cumple **OCP**: puedes cambiar la base de datos sin modificar el resto.  
- Facilita testing (repositorio en memoria).

---

## 4. Flujo de ejecución

```text
[View] → muestra la interfaz o salida (HTML, JSON, texto)
      |
      v
[Controller] → recibe petición
      |
      v
[Service] → aplica reglas de negocio --> [Model] → representa los datos
      |
      v
[Repository] → accede a la base de datos en memoria
      |
      v
[InMemoryDatabase] → base de datos en memoria
```

---

## 6. Beneficios de esta arquitectura

- Separación clara de responsabilidades (**SRP**).  
- Fácil de extender (**OCP**).  
- Testing sencillo (repositorio en memoria).  
- Código limpio y mantenible.  
- Permite reemplazar la base de datos sin tocar controladores ni servicios.

---

