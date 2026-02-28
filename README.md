# Acceso a Datos — Cars App

App de consola Java 17 + Maven + Hibernate 6 contra MySQL (`CARS`).

## Requisitos

- Java 17+
- Maven 3.8+
- MySQL corriendo en `localhost:3306` con la base de datos `CARS` y las tablas con sufijo `_BH09` ya creadas.

## Configuración

Edita `src/main/resources/hibernate.cfg.xml` y ajusta usuario/contraseña:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

Para **reiniciar con los datos iniciales** (seed), cambia `hbm2ddl.auto` a `create`:

```xml
<property name="hibernate.hbm2ddl.auto">create</property>
```

## Ejecución

```bash
mvn exec:java
```

## Estructura

```
com.cars
├── Main.java
├── config/       HibernateUtil, DataSeeder
├── model/        Person, Car, Accident, Policy
├── repository/   interfaces + impl/
├── service/      PersonService, CarService, AccidentService, PolicyService
└── ui/           MainMenu, PersonMenu, CarMenu, AccidentMenu, PolicyMenu
```

## Restricciones de borrado

| Operación | Restricción |
|---|---|
| Borrar `Car` | Falla si tiene `Policy` |
| Borrar `Person` | Falla si algún coche suyo tiene `Policy` |
| Borrar `Accident` | Elimina entradas en `PARTICIPATED_BH09` |
| Borrar `Person` | Elimina entradas en `PARTICIPATED_BH09` de sus coches |

## Filtros disponibles

| Menú | Filtro | Implementación |
|---|---|---|
| Personas | Persona con más coches | HQL |
| Coches | Coches sin póliza | HQL |
| Coches | Por localización de accidente + año del coche | Criteria API |
| Accidentes | Por localización | Criteria API |
