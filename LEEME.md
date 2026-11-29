# Ventas Polos – app Android

App para anotar la venta diaria de polos por bloques de tallas:
Foid (2-4-6-8 S/ 13 · 10-12-14 S/ 15) y Pedrería (10-12-14 S/ 18 · 16-S-M-L S/ 20),
ver el acumulado de la semana y generar un reporte en Excel.

- Funciona **sin internet**. Las ventas se guardan **en el celular**.
- **Excel:** pestaña *Semana* → "Descargar esta semana" o "Descargar todo".
  El archivo queda en **Descargas/VentasPolos** y se puede **Abrir** o **Compartir** (WhatsApp, Gmail, Drive).
- **Copia de seguridad:** pestaña *Semana y Excel* → *Cambiar precios* → "Guardar copia" (archivo .json en Descargas/VentasPolos).
  Si cambias de celular, instala la app y usa "Restaurar desde una copia".
- Requiere Android 7.0 o superior.

## Cómo sacar el APK con Android Studio (unos 10 minutos)

1. Instala **Android Studio** (gratis): https://developer.android.com/studio
2. Descomprime este ZIP. En Android Studio: **File → Open** y elige la carpeta `VentasPolos`.
3. Espera a que termine de cargar (abajo dice "Gradle sync"). La primera vez descarga cosas y tarda.
4. Menú **Build → Generate App Bundles or APKs → Generate APKs** (en versiones antiguas: Build → Build APK(s)).
5. Cuando termine, toca **locate** en el aviso. El archivo es:
   `app/build/outputs/apk/debug/app-debug.apk`
6. Pásalo al celular (WhatsApp, cable o Drive) y ábrelo. Android pedirá permiso para
   "instalar apps de origen desconocido": acéptalo para esa app.

## Opción sin Android Studio: GitHub (gratis)

1. Crea una cuenta en github.com y un repositorio nuevo.
2. Sube el contenido de esta carpeta (incluida la carpeta oculta `.github`).
3. En la pestaña **Actions**, abre "Construir APK" y toca **Run workflow**.
4. Cuando termine (unos 5 min), descarga **VentasPolos-apk** al final de la página.

## Cambiar precios o tallas

- Precios: desde la misma app (Semana y Excel → Cambiar precios).
- Bloques de tallas: en `app/src/main/assets/index.html`, en `DEFAULT_MODELOS`.

## Nota
Este APK es de tipo "debug": sirve para instalarlo directo en los celulares que quieras.
Para publicarlo en Google Play habría que firmarlo con una llave propia (Build → Generate Signed Bundle / APK).
La librería de Excel incluida es xlsx-js-style (licencia Apache 2.0, ver assets/xlsx-LICENSE.txt).
