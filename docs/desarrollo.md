# Guía de desarrollo

## Requisitos

- Un JDK 17 o superior, solo para iniciar Gradle.
- Conexión a internet la primera vez: Gradle descarga su propia versión, JavaFX y los JDK que falten (21 para Gradle, 25 para el juego).

Las versiones de Java, JavaFX y JUnit están en `gradle.properties`.

## Comandos

En PowerShell se escribe `.\gradlew.bat`; en CMD, `gradlew.bat`; en Linux y macOS, `./gradlew`.

| Tarea | Qué hace |
| --- | --- |
| `desktop:run` | Inicia el juego |
| `build` | Compila y ejecuta todas las pruebas |
| `core:test` | Solo pruebas unitarias del modelo |
| `desktop:test` | Pruebas de la interfaz (abren ventanas unos segundos) |
| `desktop:distZip` | Zip en `desktop/build/distributions`; para jugar requiere JDK 25 |
| `desktop:jpackage` | Ejecutable con Java incluido en `desktop/build/jpackage` |
| `clean` | Borra lo compilado |

`jpackage` y `distZip` generan solo la versión del sistema donde se ejecutan.

## IntelliJ IDEA

Abre la carpeta raíz como proyecto y espera a que sincronice Gradle. Luego usa el panel de Gradle: `desktop > Tasks > application > run`.

## Flujo de trabajo

1. Crea una rama desde `master`.
2. Haz el cambio y agrega o ajusta sus pruebas.
3. Ejecuta `build`.
4. Sube la rama, espera a que el CI quede en verde y abre el Pull Request.
5. Si el cambio cierra o descubre una tarea, actualiza el [backlog](backlog.md).

## Problemas frecuentes

**`JAVA_HOME is not set and no 'java' command could be found`**

Gradle no encuentra Java. Si usas IntelliJ, probablemente ya tienes un JDK en la carpeta `.jdks` de tu usuario. En PowerShell:

```powershell
dir $env:USERPROFILE\.jdks
$env:JAVA_HOME = "$env:USERPROFILE\.jdks\NOMBRE_DE_LA_CARPETA"
```

Eso vale solo para la terminal abierta. Para dejarlo guardado:

```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME", $env:JAVA_HOME, "User")
```

**`gradlew.bat no se reconoce como nombre de un cmdlet`**

En PowerShell falta el `.\` inicial: `.\gradlew.bat`.

**`JavaFX no inicio` al probar en Linux sin pantalla**

Usa una pantalla virtual: `xvfb-run ./gradlew desktop:test`.
