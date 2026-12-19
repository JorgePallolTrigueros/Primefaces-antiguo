# Novela · Aplicación histórica con PrimeFaces

Proyecto Java EE de 2021 para publicar y consultar novelas. Incluye vistas de capítulos, personajes, galerías, votaciones, usuarios y compras, además de ejemplos de carrito. El paquete `com.pallol.novela` reúne los componentes JSF, el acceso a datos y las entidades.

**Conservación de código fuente.** Esta revisión separa la configuración privada y los archivos generados. Quedan pendientes la modernización y las pruebas de integración antes de plantear un despliegue.

## Qué contiene esta versión

- El [POM](pom.xml) configura un WAR con destino Java 8 con PrimeFaces 6.2, JSF 2.2.7, Hibernate Core 4.3.11.Final y MySQL Connector/J 5.1.47.
- Las [39 vistas XHTML](src/main/webapp) incluyen la portada, la zona de autores y la administración. El descriptor de [JSF](src/main/webapp/WEB-INF/web.xml) selecciona ahora la etapa `Production`.
- Hay 14 mapeos `.hbm.xml`, [configuración de Hibernate](src/main/resources/hibernate.cfg.xml) y [12 clases de pruebas históricas](src/test/java).

Los árboles originales de esta versión (`472a132`) y de [spring-nuevo](https://github.com/JorgePallolTrigueros/spring-nuevo) (`5cfccac`) compartían las mismas 44 clases bajo `src/main/java/com`. Aquí se conserva la aplicación web. La otra variante añade una prueba JPA independiente con diferentes dependencias, sin las vistas ni los recursos de Hibernate.

## Cómo revisarlo

1. Abre `pom.xml` como proyecto Maven en un entorno aislado. Revisa primero [index.xhtml](src/main/webapp/index.xhtml), los [componentes](src/main/java/com/pallol/novela/bean) y los [DAO](src/main/java/com/pallol/novela/dao).
2. Ejecuta `mvn -DskipTests test-compile` desde la raíz en una copia limpia. Se retiraron la opción obsoleta `-endorseddirs` y el repositorio HTTP heredado. Las dependencias se resolvieron desde Maven Central.
3. Con JDK 21 y Maven 3.9.16 se comprobó la compilación de 45 fuentes principales y 12 de prueba. Maven advierte de referencias antiguas a `tools.jar` en los POM de JAXB 2.2.11. Esta comprobación deja pendientes la ejecución de las pruebas, el empaquetado y el despliegue. Algunas pruebas históricas escriben en la base de datos.

El repositorio carece de una migración completa con datos de muestra. Para estudiar la persistencia, prepara una base MySQL desechable y una cuenta específica con permisos limitados. Evita usar bases o destinatarios reales.

| Variables de entorno | Uso |
| --- | --- |
| `NOVELA_DB_URL`, `NOVELA_DB_USER`, `NOVELA_DB_PASSWORD` | URL JDBC y credenciales que lee [HibernateUtil](src/main/java/com/pallol/novela/util/HibernateUtil.java). |
| `NOVELA_SMTP_USER`, `NOVELA_SMTP_PASSWORD`, `NOVELA_BASE_URL` | Remitente, clave y URL base de la aplicación sin barra final. Se consultan al preparar el correo de recuperación. |
| `NOVELA_TEST_USER`, `NOVELA_TEST_PASSWORD` | Datos de prueba del método manual de inicio de sesión de `AutorTest`. |

Configura solo las variables del flujo que vayas a revisar. [ConfiguracionLocal](src/main/java/com/pallol/novela/util/ConfiguracionLocal.java) rechaza valores ausentes o en blanco. La aplicación lee el entorno del proceso. Conserva las credenciales fuera del repositorio y rota las que aparecieran en revisiones anteriores, incluidas las de correo.

## Recuperar los recursos originales en privado

El WAR original contiene 68 rutas de imágenes, incluidas las 28 que también estaban en la carpeta de despliegue. El directorio `target/` se ha retirado del índice. Las imágenes antiguas, las copias del WAR y los datos de configuración de revisiones anteriores pueden incluir información personal. **Mantén este material fuera del despliegue y de cualquier publicación.**

Si tienes la copia local en `preservacion-local/Novela-1.0-SNAPSHOT.war`, puedes abrirla como archivo ZIP sin ejecutarla. Para recuperar el WAR en otra copia del repositorio que conserve el historial original, ejecuta desde la raíz en PowerShell y elige un nombre de salida libre.

```powershell
New-Item -ItemType Directory -Force -Path preservacion-local | Out-Null
git archive --format=zip --output=preservacion-local/novela-historica.zip 472a132 -- target/Novela-1.0-SNAPSHOT.war
```

Abre el ZIP y después el WAR con un lector de archivos. Extrae solo los recursos necesarios dentro de `preservacion-local/`, que está ignorado por Git. Revisa su procedencia y sus metadatos antes de darles otro uso.

## Antes de retomar el desarrollo

Actualiza el entorno Java EE y sus dependencias, define migraciones reproducibles y aísla las pruebas. Revisa la gestión de contraseñas y su recuperación, los permisos sobre cada operación, la parametrización de las consultas y la validación de archivos subidos. Los artefactos antiguos y las credenciales de su historial siguen requiriendo tratamiento privado.
