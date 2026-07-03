# P5 - Digital Academy - Java - Fundamentals

## Enlaces de interés

#### Naming

- [Package Naming](https://docs.oracle.com/javase/tutorial/java/package/namingpkgs.html)
- [Naming Conventions](https://www.oracle.com/java/technologies/javase/codeconventions-namingconventions.html)

#### Diagramas UML

- [UML - Lenguaje Unificado de Modelado](https://www.lucidchart.com/pages/es/que-es-el-lenguaje-unificado-de-modelado-uml)
- [UML - Diagrama de Clases](https://www.lucidchart.com/pages/es/tutorial-de-diagrama-de-clases-uml)
- [Mermaid](https://mermaid.js.org/)

## Fecha: 07/07/2026

## Uso del archivo `pom.xml`

El archivo `pom.xml` (Project Object Model) es el archivo de configuración principal de un proyecto Maven. Este archivo define la estructura del proyecto, sus dependencias, plugins, y otras configuraciones necesarias para la construcción y gestión del proyecto.

### Estructura básica del `pom.xml`:

```xml
<project>
    <!-- Información básica del proyecto -->
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.ejemplo</groupId>
    <artifactId>mi-proyecto</artifactId>
    <version>1.0.0</version>

    <!-- Dependencias del proyecto -->
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-api</artifactId>
        <version>5.14.4</version>
        <scope>test</scope>
   </dependency>

    <!-- Plugins para la construcción del proyecto -->
    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.1</version>
                <configuration>
                    <source>1.8</source>
                    <target>1.8</target>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### Explicación de los elementos clave:

- **`groupId`**: Identificador único del grupo o organización que desarrolla el proyecto.
- **`artifactId`**: Nombre del proyecto o módulo.
- **`version`**: Versión del proyecto.
- **`dependencies`**: Lista de dependencias que el proyecto necesita para compilarse y ejecutarse.
- **`build`**: Configuración de plugins y procesos de construcción.

## Instalación de dependencias en un proyecto Java con Maven

Para instalar dependencias en un proyecto Java con Maven, sigue estos pasos:

1. **Agregar la dependencia al `pom.xml`**:
   Busca la dependencia que necesitas en el [repositorio central de Maven](https://search.maven.org/) y agrega su configuración en la sección `<dependencies>` del `pom.xml`.

   Ejemplo: Agregar la dependencia de JUnit para pruebas unitarias.

   ```xml
   <!-- Source: https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api -->
   <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-api</artifactId>
        <version>5.14.4</version>
        <scope>test</scope>
   </dependency>
   ```

2. **Descargar las dependencias**:
   Una vez que hayas agregado la dependencia al `pom.xml`, Maven descargará automáticamente la dependencia y sus dependencias transitivas (si las hay) la próxima vez que construyas el proyecto.

   Puedes forzar la descarga ejecutando el siguiente comando en la terminal:

   ```bash
   mvn dependency:resolve
   ```

   O simplemente construye el proyecto:

   ```bash
   mvn compile
   ```

3. **Verificar las dependencias**:
   Para verificar que las dependencias se han instalado correctamente, puedes revisar la carpeta `target` en tu proyecto, donde Maven almacena las dependencias descargadas.

   También puedes listar las dependencias del proyecto con el siguiente comando:

   ```bash
   mvn dependency:list
   ```

### Resumen

- El archivo `pom.xml` es esencial para gestionar un proyecto Maven.
- Las dependencias se definen en la sección `<dependencies>` del `pom.xml`.
- Maven descarga automáticamente las dependencias al construir el proyecto.
- Usa comandos como `mvn compile` o `mvn dependency:resolve` para gestionar las dependencias.

## Estructura de un archivo Java: Clase `BasicSyntax`

A continuación, se explica la estructura de un archivo Java utilizando como ejemplo la clase `BasicSyntax`:

### 1. **Package (Paquete)**
El paquete es una declaración que indica a qué grupo pertenece la clase. En Java, los paquetes se utilizan para organizar las clases y evitar conflictos de nombres.

```java
package org.factoriaf5.basic_syntax;
```

### 2. **Imports (Importaciones)**
Las importaciones se utilizan para incluir clases de otros paquetes en el archivo actual. Esto permite el uso de clases externas sin necesidad de escribir su nombre completo cada vez.

```java
import java.util.List;
```

### 3. **Declaración de la Clase**
La declaración de la clase define el nombre y el nivel de acceso de la clase. En este caso, la clase es pública, lo que significa que puede ser accesible desde otros paquetes.

```java
public class BasicSyntax {
```

### 4. **Constantes**
Las constantes son variables cuyo valor no cambia durante la ejecución del programa. Se declaran con la palabra clave `final` y, por convención, se escriben en mayúsculas.

```java
private static final String PI = "3.14";
```

### 5. **Atributos (Variables de Instancia)**
Los atributos son variables que pertenecen a la clase. Pueden tener diferentes niveles de acceso:
- `public`: Accesible desde cualquier clase.
- `private`: Accesible solo dentro de la clase.
- `protected`: Accesible dentro del paquete y en subclasses.

```java
public int age = 2;
private boolean isAnOldMan = false;
protected String name = "Juan";
```

### 6. **Constructores & Sobrecarga de Constructores**
Los constructores son métodos especiales que se utilizan para inicializar objetos. Pueden tener parámetros para personalizar la inicialización.

```java
// Constructor por defecto
public BasicSyntax() {
}

// Constructor con parámetros
public BasicSyntax(int age, boolean isAnOldMan, String name) {
    this.age = age;
    this.isAnOldMan = isAnOldMan;
    this.name = name;
}
```

### 7. **Getters y Setters**
Los getters y setters son métodos que permiten acceder y modificar los atributos privados de una clase, siguiendo el principio de encapsulación.

```java
public int getAge() {
    return age;
}

public void setAge(int age) {
    this.age = age;
}
```

### 8. **Métodos**
Los métodos son funciones que definen el comportamiento de la clase. Pueden devolver valores o no (void), y pueden recibir parámetros.

```java
public void makeAnAction() {
    System.out.println("Estoy haciendo una acción");
}

public String sayHello() {
    return "Hello";
}
```

### Resumen
- **Package**: Organiza las clases en grupos.
- **Imports**: Permite el uso de clases externas.
- **Clase**: Define la estructura y comportamiento de un objeto.
- **Constantes**: Valores inmutables.
- **Atributos**: Variables que almacenan el estado de un objeto.
- **Constructores**: Inicializan objetos.
- **Getters y Setters**: Controlan el acceso a los atributos.
- **Métodos**: Definen el comportamiento de la clase.

Esta estructura es fundamental para entender cómo se organizan y funcionan las clases en Java.

---