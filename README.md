# El cine antiguo: simulación de taquillas

## Descripción

Un cine de 200 asientos que vende las entradas solo en taquilla. Las colas reciben clientes y las taquillas los van quitando.

- Las taquillas abren 30 minutos antes de la película.
- Llegan 10-15 clientes por minuto.
- Vender una entrada cuesta 20-30 segundos.
- Un cliente se pone en la cola más corta; si está llena, se va.
- La taquilla vende de la cola más larga.
- Al empezar la película se paran las taquillas.

La simulación va acelerada: los 30 minutos duran 1 minuto y medio.

## Configuración

Se cambia en las constantes de `Configuracion.java`.

| Versión | `COLAS` | `MAXIMO_POR_COLA` |
|---|---|---|
| 1 (una cola infinita) | `1` | `Integer.MAX_VALUE` |
| 2 (varias colas limitadas) | `4` | `10` |

## Resultados

Los números cambian un poco en cada ejecución.

| Configuración | Vieron la película | Sin entrada | Última venta |
|---|---|---|---|
| 2 taquillas | unas 140 | unas 230 | al final (no se llena) |
| 3 taquillas | 200 | unas 170 | antes de la película (agotadas) |

**Hacen falta 3 taquillas** para vender las 200 entradas antes de la película.

## Estructura

```text
src/main/java/org/cuatrovientos/
├── componentes/              Biblioteca reutilizable
└── cine/
    ├── Main.java                  Crea las colas y los hilos, y cuenta los 30 minutos
    ├── Configuracion.java         Todos los parámetros de la simulación
    ├── Cola.java                  Un AtomicInteger con los clientes: anadirCliente / quitarCliente
    ├── Cine.java                  Asientos libres, clientes y entradas vendidas (AtomicInteger)
    ├── HiloClientesLlegando.java  Calcula cuándo llega cada cliente y lo mete en la cola más corta
    └── HiloTaquilla.java          Calcula lo que tarda en vender y saca de la cola más larga
```

No hay semáforos: todo lo compartido son `AtomicInteger`. Si dos taquillas eligen la misma cola a la vez,
`quitarCliente` (con `compareAndSet`) hace que solo una se lleve al cliente.

## Ejecución

En Eclipse: File > Import > Maven > Existing Maven Projects, y ejecutar `cine/Main.java` como Java Application.
