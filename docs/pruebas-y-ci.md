# Pruebas y CI/CD

## Pruebas

| Tipo | Ubicación | Qué revisa |
| --- | --- | --- |
| Unitarias | `core/src/test` | Reglas del modelo: razas, personajes, daño, drops y generación de enemigos |
| Funcionales | `desktop/src/test` | El juego abierto de verdad: navegación, creación de personaje y mapa |

`GameViewportTest` es unitaria, pero está en `desktop` porque prueba una clase de la interfaz.

### Pruebas funcionales

`JuegoDePrueba` abre la ventana real y la maneja con teclas y clics. Las pruebas leen los textos en pantalla, no el interior de las clases, así que siguen sirviendo aunque cambie el código.

```java
juego.presionar(KeyCode.ENTER);
assertTrue(juego.muestra("RITUAL DE REENCARNACION"));
```

No cubren el aspecto visual ni las acciones que cierran el juego, porque cerrarían también las demás pruebas.

### Al corregir un error

Escribe primero una prueba que falle por ese error y después corrígelo. Ejemplo: `elClicEligeLaCasillaBajoElMouse` cuida el desfase de media casilla que tenía el mapa.

## CI/CD

El archivo es `.github/workflows/ci.yml`.

| Etapa | Cuándo | Qué hace |
| --- | --- | --- |
| Pruebas | Cada push, y los PR desde otros forks | Compila y ejecuta todo en Linux y Windows |
| Ejecutable | Si las pruebas pasan | Crea el juego para Linux y Windows; se descarga desde la página de la ejecución durante 14 días |
| Publicar | Al subir una etiqueta `v*` | Crea una Release con ambos ejecutables |

Si una prueba falla, su reporte queda en la misma página, en Artifacts.

GitHub trae Actions desactivado en los forks. Se activa una vez en la pestaña **Actions** del repositorio.

### Publicar una versión

1. Actualiza `projectVersion` en `gradle.properties` y súbelo a `master`.
2. Crea y sube la etiqueta:

```
git tag v1.0.0
git push origin v1.0.0
```

Antes de la primera versión pública, resuelve los pendientes de licencia e imágenes ([TG-31 y TG-32](backlog.md#proyecto)).
