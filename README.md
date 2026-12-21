# JuriTech Android — prototipo inicial

Diseño: tema oscuro azul/dorado, chat formal escrito, asistente jurídico orientado a Bolivia.

## Importante
Este proyecto es el código fuente Android, no un APK compilado. El entorno de creación no tiene Android SDK/Gradle instalado para generar y probar el APK final.

La app muestra una interfaz de chat y un aviso de que la IA aún no está conectada. **No contiene API key, no activa facturación y no puede generar cargos.**

## Cómo compilar
1. Instala Android Studio desde https://developer.android.com/studio
2. Clona este repositorio y abre su carpeta raíz en Android Studio.
3. Espera la sincronización de Gradle e instala los componentes SDK que Android Studio solicite.
4. Menú Build > Build APK(s). El APK de depuración aparecerá en `app/build/outputs/apk/debug/`.

También puedes iniciar el flujo **Build JuriTech APK** desde la pestaña Actions de GitHub. Al terminar correctamente, descarga el artefacto `JuriTech-APK`.

## Conexión segura a IA
Antes de compartirlo con otras personas, se necesita un backend proxy con:
- API key guardada como secreto del servidor (nunca en el APK).
- límite de solicitudes/tokens y presupuesto de $0.
- bloqueo cuando se agote la cuota gratuita.
- endpoint HTTPS y control de errores.

La cuota gratuita del proveedor puede cambiar y no garantiza servicio permanente. Para no endeudarse, no activar billing ni añadir tarjeta y configurar un bloqueo estricto en el backend.
