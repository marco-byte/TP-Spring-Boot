# Sistema de Gestión de Tareas con Spring Boot

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.1.5-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![Gradle](https://img.shields.io/badge/Gradle-8.14-purple)
![Lombok](https://img.shields.io/badge/Lombok-1.18.30-blue)

## Datos del estudiante:
- **Nombre**: Marco Del Bosco
- **Legajo**: 46095
- **Comisión**: 3K10

---

## Descripción del Proyecto
Este proyecto es un **Sistema de Gestión de Tareas (To-Do List)** desarrollado con **Spring Boot** como parte de la materia **Desarrollo de Software**. El sistema permite:
- Agregar, listar, marcar como completadas y eliminar tareas.
- Clasificar tareas por prioridad (alta, media, baja).
- Mostrar estadísticas de tareas completadas y pendientes.
- Adaptar el comportamiento según el entorno (desarrollo o producción) usando **perfiles de Spring**.

---

  ## Tecnologías Utilizadas
- **Lenguaje**: Java 17
- **Framework**: Spring Boot 3.1.5
- **Gestor de dependencias**: Gradle 8.14
- **Herramientas**:
  - Lombok (para reducir código boilerplate)
  - Spring Profiles (para configuración por entorno)
  - GitHub (control de versiones)

---

## Instrucciones para Clonar y Ejecutar

### 1. Clonar el Repositorio
```bash
git clone https://github.com/FedericaBenito/TrabajoPractico-SpringBoot.git
cd TrabajoPractico-SpringBoot
```
### 2. Compilar y ejecutar
```bash
./gradlew build
./gradlew bootRun
```
### 3. Verificar la Ejecución
La aplicación se ejecutará en la consola y mostrará:
- Mensajes de bienvenida según el perfil activo
- Lista de tareas iniciales
- Estadísticas de tareas completadas/pendientes

---

## Cómo Cambiar entre Perfiles
El proyecto incluye dos perfiles: dev (desarrollo) y prod (producción).

### Cambiar a Perfil de Desarrollo (dev)
1- Edita el archivo src/main/resources/application.properties:
```bash
spring.profiles.active=dev
```
2- Ejecuta la aplicación: 
```bash
./gradlew bootRun
```
### Cambiar a Perfil de Producción (prod)
1- Edita el archivo src/main/resources/application.properties: 
```bash
spring.profiles.active=prod
```
2- Ejecuta la aplicación: 
```bash
./gradlew bootRun
```

## Capturas de Pantalla
### Ejecución con Perfil dev
- Perfil Dev: Muestra mensajes detallados, límite de tareas en 10 y estadísticas activadas.
<img width="1219" height="582" alt="dev 10" src="https://github.com/user-attachments/assets/3d5e345e-df80-4468-b320-85ee182ad9b8" />

### Ejecución con Perfil prod
- Perfil Prod: Muestra mensajes simples, límite de tareas en 1000 y estadísticas desactivadas.
<img width="1204" height="569" alt="prod 1000" src="https://github.com/user-attachments/assets/f6c74794-dd78-4e63-90a1-014134463683" />


