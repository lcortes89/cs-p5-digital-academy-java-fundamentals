# CS-P5 Digital Academy - Java Fundamentals

Repositorio con los ejercicios de Java del curso, organizados por tema dentro de `src/main/java/org/factoriaf5/`.

🔗 [Ver este repositorio en GitHub] (https://github.com/lcortes89/cs-p5-digital-academy-java-fundamentals=


## Ejercicio: Modelado de la clase Persona

### Descripción

Este ejercicio consiste en modelar el concepto de una persona como una clase en Java. La clase `Persona` no es una aplicación de consola, el objetivo es únicamente representar la entidad con sus atributos y quedar validada mediante tests.

Se requiere que modele el concepto de una persona. Una persona posee:

- nombre
- apellido
- número de documento de identidad
- año de nacimiento
- edad (en función de su año de nacimiento)

La clase tiene un constructor que inicializa los valores de sus respectivos atributos. El atributo edad se calcula mediante un método (`calcularEdad()`), a partir del año de nacimiento y el año actual.

### Diagrama de clase

```mermaid
classDiagram
    class Persona {
        String nombre
        String apellido
        String numeroDocumento
        int anioNacimiento
        +Persona(nombre, apellido, numeroDocumento, anioNacimiento)
        +calcularEdad() int
    }
```

### Testing y cobertura

La clase está testeada con JUnit 5 y Hamcrest, cubriendo el constructor (un test por atributo) y el método `calcularEdad()`. Cobertura alcanzada: 100% en `Persona.java` (mínimo pedido: 70%).

![Cobertura de tests en VS Code](./src/images/test.png)


### Estructura de carpetas
```
cs-p5-digital-academy-java-fundamentals/
├── src/
│   ├── images/
│   │   └── test.png
│   ├── main/java/org/factoriaf5/oop/persona/
│   │   └── Persona.java
│   └── test/java/org/factoriaf5/oop/persona/
│       └── PersonaTest.java
└── README.md
```

### Ubicación en el repositorio

```
src/main/java/org/factoriaf5/oop/persona/Persona.java
src/test/java/org/factoriaf5/oop/persona/PersonaTest.java
```

## Autora

**[Luisa María Cortés](https://github.com/lcortes89)**
