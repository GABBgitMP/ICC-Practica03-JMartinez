# PRACTICA 03 - INTRODUCCION A CIENCIAS DE LA COMPUTACION

- ALUMNO: Martinez Padron Jorge Gabriel
- FECHA DE ENTREGA: 7 de Diciembre de 2026 
- AYUDANTE DE LABORATORIO: Rosa Victoria Villa Padilla
- PROFESOR: Salvador López Mendoza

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
│               └── Contestadora.java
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
    A(["CONTESTADORA"]) --> B{"Menú principal"}
    B -- "1 · 1. Agregar mensaje" --> C["Ingrese mensaje"] --> D["Se guarda el mensaje"]
    D -- "2. Revisar mensaje reciente" -- E["Se muestra el mensaje mas reciente si hay un mensaje sin escuchar"]
    D --> F["Se muestra un mensaje que hay no hay mensajes sin  sin escuchar"]
    
```

## COMPILACIÓN Y EJECUCIÓN 

Descarga todo el directorio a partir de `JMartinez`
Abre la terminal y escribe ` cd JMartinez/practica03/src/icc/`

Luego ya en ese directorio escribe en la terminal:

```
javac Mensaje.java
javac Contestadora.java 
java Contestadora
```
Luego ya corre el programa. Por ultimo prueba el programa!
