# P5 - Digital Academy - Java - Fundamentals

### Fecha: 13/07/2026
## Datatypes: Primitivos y No Primitivos

## 1. Tipos de Datos Primitivos
Los **primitivos** son los tipos más básicos del lenguaje. No son objetos, se almacenan en la pila (stack) y tienen tamaño fijo.

### Lista de tipos primitivos
- **byte** — 8 bits  
- **short** — 16 bits  
- **int** — 32 bits  
- **long** — 64 bits  
- **float** — 32 bits (coma flotante)  
- **double** — 64 bits  
- **char** — carácter Unicode  
- **boolean** — true / false  

### Características clave
- No tienen métodos.  
- Se pasan por **valor**.  
- Son rápidos y eficientes para operaciones numéricas.  
- Valores por defecto:
  - numéricos → `0`
  - boolean → `false`
  - char → `\u0000`

---

## 2. Tipos de Datos No Primitivos
Los **no primitivos** son objetos o estructuras más complejas. Se almacenan en el heap y se manejan por referencia.

Incluyen: **class**, **interface**, **record**, **enum**.

---

## 3. `class`
La unidad básica de OOP en Java.

### Características
- Define estado (atributos) y comportamiento (métodos).  
- Puede instanciarse (`new`).  
- Soporta herencia, encapsulación, polimorfismo.  

### Ejemplo
```java
public class Persona {
    private String nombre;
    private int edad;

    public void saludar() {
        System.out.println("Hola!");
    }
}
```

---

## 4. `interface`
Contrato que define **qué** debe hacer una clase, no **cómo**.

### Características
- Métodos abstractos por defecto.  
- Una clase puede implementar múltiples interfaces.  

### Ejemplo
```java
public interface Enviable {
    void enviar();
}
```

---

## 5. `record` (Java 21)
Tipo de dato inmutable diseñado para representar **datos** sin boilerplate.

### Características
- Inmutables por defecto.  
- Generan automáticamente:
  - constructor  
  - getters  
  - equals / hashCode  
  - toString  
- Ideales para DTOs, respuestas API, modelos simples.

### Ejemplo
```java
public record Usuario(String nombre, int edad) {}
```

---

## 6. `enum`
Conjunto fijo de valores constantes.

### Características
- Útiles para estados, roles, categorías.  
- Pueden tener métodos y atributos.  
- Son instancias únicas (singleton por valor).

### Ejemplo
```java
public enum Rol {
    ADMIN,
    USER,
    INVITADO
}
```

---

## 7. Diferencias clave entre tipos
| Tipo | Instanciación | Mutabilidad | Uso típico |
|------|---------------|-------------|-----------|
| **Primitivo** | No requiere `new` | mutable | cálculos, flags |
| **class** | sí | mutable | lógica de negocio |
| **interface** | no | n/a | contratos |
| **record** | sí | inmutable | transporte de datos |
| **enum** | no | inmutable | estados fijos |

---

## 8. Buenas prácticas en backend
- Usar **records** para DTOs y respuestas REST.  
- Usar **enums** para estados de dominio (Status, Role, Type).  
- Mantener clases con responsabilidad única (SOLID).  
- Interfaces para definir comportamientos desacoplados.  
- Evitar primitivos en modelos de dominio → preferir `Integer`, `Long`, etc., por compatibilidad con frameworks (ej. JPA).

---

Perfecto, Giacomo. Aunque el navegador no dio permiso para leer la pestaña, puedo generar el **resumen técnico en Markdown** del contenido de la clase impartida hoy: **Primer principio SOLID — Single Responsibility Principle (SRP)**.

Aquí tienes un **resumen claro, didáctico y listo para entregar**.

---

# SOLID — Primer Principio  
## Single Responsibility Principle (SRP)

## 1. ¿Qué es el SRP?
El **Single Responsibility Principle** establece que:

> **Una clase debe tener una única razón para cambiar.**

Es decir, una clase debe tener **una sola responsabilidad**, un único propósito claro dentro del sistema.

---

## 2. ¿Por qué es importante?
- Reduce el acoplamiento.  
- Facilita el testing.  
- Mejora la mantenibilidad.  
- Evita clases “Dios” (God Objects).  
- Permite escalar funcionalidades sin romper otras partes del sistema.

---

## 3. Señales de que NO se cumple SRP
- La clase tiene demasiados métodos que no están relacionados entre sí.  
- Cambios en una funcionalidad obligan a modificar otras.  
- La clase depende de demasiadas cosas.  
- La clase crece sin control (más de 300–400 líneas suele ser sospechoso).

---

## 4. Ejemplo de violación del SRP
```java
public class ReportService {

    public String generateReport() {
        // lógica de generación
        return "report";
    }

    public void saveToDatabase(String report) {
        // lógica de persistencia
    }

    public void sendEmail(String report) {
        // lógica de envío
    }
}
```

### Problema
La clase tiene **tres responsabilidades**:
1. Generar reportes  
2. Guardar en base de datos  
3. Enviar emails  

Tres razones para cambiar → **violación del SRP**.

---

## 5. Ejemplo correcto aplicando SRP
```java
public class ReportGenerator {
    public String generate() {
        return "report";
    }
}

public class ReportRepository {
    public void save(String report) {
        // persistencia
    }
}

public class ReportNotifier {
    public void send(String report) {
        // envío
    }
}
```

### Solución
Cada clase tiene **una única responsabilidad**:
- `ReportGenerator` → generar  
- `ReportRepository` → persistir  
- `ReportNotifier` → notificar  

---

## 6. Buenas prácticas para aplicar SRP
- Divide clases grandes en componentes más pequeños.  
- Usa interfaces para separar responsabilidades.  
- Aplica nombres claros y específicos.  
- Evita que una clase “sepa demasiado”.  
- Revisa si una clase tiene más de una razón para cambiar.

---
