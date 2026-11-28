# mantenimiento-software-actividad4
Actividad 4 - Mantenimiento de Software. Control de versiones colaborativo con Git y GitHub

## Sistema de biblioteca (Java)

Aplicación de consola que administra usuarios, libros, préstamos (grafo) y el catálogo (árbol binario de búsqueda).

### Historias implementadas

| Historia | Responsable | Tipo de mantenimiento | Cambio realizado |
|---|---|---|---|
| HU-2: Eliminar el libro también del árbol | Alejandro Martínez | Correctivo | Se agregó el método `EliminarNodo` (ABB) y la opción 6 ahora elimina el libro de la lista, del grafo y del árbol. |
| HU-3: Buscar libros por título o autor | Alejandro Martínez | Perfectivo | Nueva opción 12 del menú: búsqueda parcial por título o autor, sin distinguir mayúsculas y con mensaje cuando no hay resultados. |

### Cómo compilar y ejecutar

```bash
javac -encoding UTF-8 -d out src/actividad6grafos/Actividad6Grafos.java
java -cp out actividad6grafos.Actividad6Grafos
```

### Evidencias de Git

Las capturas de los comandos (`clone`, `branch`, `status`, `add`, `commit`, `push`, `log`, `remote` y `.gitignore`) se encuentran en el documento PDF de la entrega.
