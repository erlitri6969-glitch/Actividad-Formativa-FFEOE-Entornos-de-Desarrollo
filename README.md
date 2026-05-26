# Gestión de Empleados - Pruebas y Verificación

Este proyecto implementa un sistema básico de gestión de empleados con Spring Boot y una base de datos H2.

## 1. Casos de Prueba Definidos

| ID | Caso de Prueba | Entrada | Resultado Esperado |
|----|----------------|---------|--------------------|
| 1 | Alta exitosa | `{ "nombre": "Juan", "departamento": "Ventas", "salario": 2000 }` | Código 200 OK y objeto con ID asignado. |
| 2 | Error en datos (Nombre vacío) | `{ "nombre": "", ... }` | Lanzamiento de `IllegalArgumentException`. |
| 3 | Error en datos (Salario negativo) | `{ "salario": -500 }` | Lanzamiento de `IllegalArgumentException`. |
| 4 | Consulta por ID | ID de un empleado existente | Datos del empleado correcto. |
| 5 | Borrado de registro | ID de un empleado | El registro se elimina de la base de datos. |

## 2. Pruebas Implementadas

### Pruebas Unitarias (`EmpleadoServiceTest.java`)
Se han implementado 3 pruebas sobre el servicio:
- `testGuardarEmpleadoCorrecto`: Verifica que un empleado válido se guarde correctamente.
- `testGuardarEmpleadoConErrorEnNombre`: Verifica que se lance excepción si el nombre es nulo o vacío.
- `testGuardarEmpleadoConSalarioNegativo`: Verifica que no se permitan salarios menores a cero.

### Pruebas de Integración (`EmpleadoControllerIntegrationTest.java`)
- `testFlujoCompletoCrearYConsultar`: Verifica el funcionamiento conjunto desde el controlador persistiendo en la base de datos H2.

## 3. Cómo ejecutar las pruebas

Ejecuta el siguiente comando en la terminal:

```bash
./mvnw test
```

Para ver la aplicación funcionando:
1. Ejecuta `./mvnw spring-boot:run`
2. La consola H2 estará disponible en: `http://localhost:8080/h2-console`
3. JDBC URL: `jdbc:h2:mem:empresadb`

## 4. Guía para Depuración (Debug)

Para cumplir con el punto 4 de la actividad:
1. Abre `EmpleadoService.java`.
2. Pon un **punto de ruptura (breakpoint)** en la línea `return empleadoRepository.save(empleado);`.
3. Ejecuta el test `testGuardarEmpleadoCorrecto` en modo **Debug**.
4. Usa **Step Over (F8)** para ir paso a paso.
5. Observa el valor de la variable `empleado` en la pestaña **Variables**.
