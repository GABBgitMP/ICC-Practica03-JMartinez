# PRACTICA 03 - INTRODUCCION A CIENCIAS DE LA COMPUTACION

- ALUMNO: Martinez Padron Jorge Gabriel
- FECHA DE ENTREGA: 7 de Diciembre de 2026 
- AYUDANTE DE LABORATORIO: Rosa Victoria Villa Padilla
- PROFESOR: Salvador López Mendoza
- INSTITUCION: Universidad Nacional Autonoma de Mexico 

## OBJETIVO 

El objetivo es ejercitar trabajos con arreglos de objetos mediante la creación y multinacional de los mismos en el desarrollo de un problema
cuya solucion requiere el uso de arreglos de objetos.

## CONTENIDO

### 1. Mensaje.java
### 2. Contestadora.java 

Es un programa que simula, de manera muy simple, una contestadora de telefono con capacidad para 10 mensajes o mas. 
Lo que hace es guardar mensajes en ella, "leerlos" (es decir mostrarlos) en el orden en que se reciben y marcarlos como borrados.


## ESTRUCTURA

```
/
├── JMartinez/
│   └── practica03/
│       └── src/
│           └── icc/
|               ├── Mensaje.java
│               └── Contestadora.java  # Programa principal
└── README.md
```
- El código está documentado con formato Javadoc y correctamente indentado

<details>
<summary><b>Requisitos</b></summary>

<br/>

| Requisito | Detalle |
|:---|:---|
| Java | JDK 16 o superior |
| Terminal | Cualquier consola de comandos |
| Sistema operativo | Cualquiera compatible con Java |

</details>

### Cómo funciona

## Flujo del programa

```mermaid
flowchart TD
    A([Inicio]) --> B["Crear UNA sola Contestadora<br>(arreglo de Mensaje)"]
    B --> C{"¿continuar es true?"}
    C -- No --> Z([Fin])
    C -- Sí --> D["Mostrar menú<br>1. Agregar mensaje<br>2. Revisar mensaje reciente<br>3. Revisar mensajes<br>4. Salir"]
    D --> E[/"Leer opción"/]
    E --> F{"¿Qué opción?"}

    F -- 1 --> G1[/"Leer contenido del mensaje"/]
    G1 --> G2["Crear Mensaje<br>escuchado = false"]
    G2 --> G3[["Se agraga un mensaje a la contestadora"]]
    G3 --> C

    F -- 2 --> H1[["Se escucha el mensaje mas reciente, es decir se muestra el ultimo mensaje agragado a la contestadora"]]
    H1 --> C

    F -- 3 --> I1[["Se escuchan todos los mensajes, es decir se muestran los mensajes y la cantidad de mensajes escuchados."]]
    I1 --> C

    F -- 4 --> J["continuar = false"]
    J --> C

    F -- Otra --> K["Opción inválida"]
    K --> C
```

## COMPILACIÓN Y EJECUCIÓN 

Descarga todo el directorio a partir de `JMartinez`
Abre la terminal y escribe ` cd JMartinez/practica03/src/icc/`

Luego ya en ese directorio escribe en la terminal:

> [!IMPORTANT]
> Ejecuta los comandos desde la **raíz del repositorio** y verifica que tienes Java 16 o superior con `java -version`.

**1. Compilar**

```bash
javac Mensaje.java
javac Contestadora.java 
```
**2. Ejecutar**

```bash
java Contestadora.java 
```

Luego ya corre el programa. Por ultimo prueba el programa!
