# Gestión hospitalaria

Aplicación de consola en **Java** para gestionar un hospital, desarrollada como práctica de *Programación Orientada a Objetos* (Grado en Ingeniería Informática, curso 2023-2024).

Se accede con distintos **roles** y cada uno tiene sus propias operaciones:

- **Médico**: alta de pacientes y alumnos en prácticas, actualización de expedientes, calendario de citas, ingresos y altas.
- **Enfermero**: consulta y seguimiento de pacientes.
- **Gerente**: alta y baja de trabajadores y alumnos, y búsqueda de empleados.

## Diseño

El modelo aplica herencia, polimorfismo, clases abstractas y encapsulación:

- `personas/`: jerarquía de personas (`Persona` → `Staff` → `Sanitario` / `NoSanitario` → `Medico`, `Enfermero`, `Auxiliar`…, además de `Paciente`, `Alumno` y `Cita`).
- `unidades/`: unidades del hospital (`Urgencias`, `UCI`, `Hospitalizacion`, `ConsultasExternas`, `RecursosHumanos`…), todas derivadas de `Unidad`.
- `Hospital.java`: punto de entrada y menús.

## Ejecución

Requiere **Java 8 o superior**:

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin Hospital
```

**Tecnologías:** Java · POO · UML
