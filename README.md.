# N-cleo — Plantilla Android

Base reutilizable para iniciar aplicaciones Android nativas con Java y compilar un APK automáticamente en GitHub Actions.

## Entorno

- Java 17
- Android Gradle Plugin 8.2.2
- Gradle 8.2.1 (instalado automáticamente en GitHub Actions)
- Android SDK 34
- Android mínimo: API 23

## Compilación automática

Cada push a `main` o `master` ejecuta el workflow `.github/workflows/android.yml`:

1. Prepara Java y Android SDK.
2. Instala Gradle 8.2.1.
3. Ejecuta `gradle assembleDebug`.
4. Publica `app-debug.apk` como artefacto de Actions durante 14 días.

También puedes iniciarlo manualmente desde **Actions → Android CI → Run workflow**.

## Descargar el APK

Abre la ejecución más reciente en **Actions**, espera a que termine correctamente y descarga el artefacto **N-cleo-debug-apk**.

## Empezar una aplicación nueva

1. Usa este repositorio como base o crea una copia.
2. Sustituye el código de ejemplo dentro de `app/src/main`.
3. Cambia `namespace` y `applicationId` en `app/build.gradle` cuando la aplicación necesite una identidad propia.
4. Sube los cambios a GitHub. Actions compilará el APK automáticamente.

## Nota técnica

La compilación en GitHub no depende de un `gradlew` vacío ni de Java instalado en Termux: el workflow instala una distribución Gradle concreta en el runner de GitHub. Para compilar localmente se requiere tener Java 17 y Gradle 8.2.1 instalados.
