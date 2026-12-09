<p align="center">
  <img src="docs/logo.png" alt="eventos.uy" width="420">
</p>

# eventos.uy

Plataforma para gestionar eventos y sus ediciones: usuarios (asistentes y organizadores), instituciones, tipos de registro, inscripciones y patrocinios.

Es el trabajo final de **Taller de Programación** (Facultad de Ingeniería, UdelaR). Es un sistema distribuido en Java con tres aplicaciones que se comunican por web services SOAP.

## Arquitectura

```
                 ┌─────────────────────────────────────────┐
                 │            servidor-central             │
                 │  Lógica + JPA (EclipseLink / HSQLDB)    │
                 │  Interfaz de administración (Swing)     │
                 │  Web services SOAP (JAX-WS) :9128       │
                 └───────────────▲─────────────▲───────────┘
                                 │  SOAP       │  SOAP
                    ┌────────────┴───┐   ┌─────┴──────────┐
                    │      web       │   │     movil      │
                    │ Servlets + JSP │   │ Servlets + JSP │
                    │   (Tomcat)     │   │   (Tomcat)     │
                    └────────────────┘   └────────────────┘
```

- **servidor-central**: contiene toda la lógica de negocio (controladores, manejadores y entidades), persiste las ediciones archivadas con JPA y publica la funcionalidad como web services. También trae una interfaz de escritorio para el administrador.
- **web**: sitio web principal. Tiene registro e inicio de sesión, búsqueda, consulta y alta de eventos, ediciones, instituciones y patrocinios, inscripciones, seguidores, edición del perfil y generación de constancias en PDF.
- **movil**: versión reducida para celulares. Los asistentes pueden consultar ediciones y registros y confirmar su asistencia.
- **cliente-ws**: clases cliente generadas con `wsimport` a partir del WSDL del servidor. Las usan `web` y `movil`.

## Tecnologías

Java 21 / 11 · Maven · JAX-WS (SOAP) · JAXB · Jakarta Persistence (EclipseLink) · HSQLDB · Swing · Jakarta Servlets + JSP · Tomcat 10.1 · Bootstrap 5 · iText (PDF) · JUnit 5

## Estructura del repositorio

```
.
├── pom.xml                      # Proyecto Maven raíz: compila todos los módulos
├── config/                      # Archivos .properties de ejemplo
├── docs/
├── servidor-central/
│   ├── files/                   # Imágenes de los datos de prueba
│   └── src/
│       ├── main/java/
│       │   ├── servidorcentral/       # Lógica: controladores, manejadores, entidades
│       │   ├── types/                 # DataTypes (DT*) que se intercambian
│       │   ├── excepciones/
│       │   ├── publicar/              # Web services y configuración del servidor
│       │   └── presentacionEscritorio/# Interfaz Swing del administrador
│       ├── main/resources/META-INF/persistence.xml
│       └── test/java/casosDePrueba/   # Tests JUnit
├── cliente-ws/src/main/java/
│   ├── servidorcentral/         # Stubs generados (wsimport)
│   └── cliente/                 # Conexión al servidor central (lee la configuración)
├── web/src/main/
│   ├── java/servlet/            # Servlets
│   └── webapp/                  # JSP, CSS y web.xml
└── movil/src/main/
    ├── java/servlet/
    └── webapp/
```

## Cómo ejecutarlo

### Requisitos

- JDK 21
- Maven 3.9 o superior
- Apache Tomcat 10.1 (para `web` y `movil`)

### 1. Compilar

```bash
mvn clean package
```

Se generan:

| Módulo | Artefacto |
|---|---|
| servidor-central | `servidor-central/target/servidor-central-jar-with-dependencies.jar` |
| web | `web/target/web.war` |
| movil | `movil/target/movil.war` |

Para correr solo los tests: `mvn -pl servidor-central test`

### 2. Levantar el servidor central

Ejecutarlo desde la carpeta `servidor-central`, que es donde están las imágenes (`files/`):

```bash
cd servidor-central
java -jar target/servidor-central-jar-with-dependencies.jar
```

Se abre la ventana de administración y quedan publicados los web services en `http://localhost:9128/webservices?wsdl`. Desde **Sistema → CargarDatos** se cargan los datos de prueba.

### 3. Desplegar las aplicaciones web

Copiar los `.war` a la carpeta `webapps/` de Tomcat:

- `web.war` como **`ROOT.war`**, porque la página de inicio redirige a `/home`. Queda en `http://localhost:8080/`.
- `movil.war` tal cual. Queda en `http://localhost:8080/movil/`.

### Configuración (opcional)

Sin configuración, todo funciona en una misma máquina con los valores por defecto. Para cambiarlos (por ejemplo, si el servidor central corre en otro equipo), copiar los archivos de [`config/`](config) a una carpeta e indicarla con la propiedad de sistema `eventosuy.config` o con la variable de entorno `EVENTOSUY_CONFIG`:

| Archivo | Lo usa | Propiedades | Valor por defecto |
|---|---|---|---|
| `servidorcentral.properties` | servidor-central | `ws.ip`, `ws.port`, `ws.path` | `localhost`, `9128`, `/webservices` |
| | | `files.dir` (carpeta de imágenes) | `files` |
| `cliente.properties` | web y movil | `ws.url` (WSDL del servidor) | `http://localhost:9128/webservices?wsdl` |

```bash
# servidor central
java -Deventosuy.config=/ruta/a/config -jar target/servidor-central-jar-with-dependencies.jar
# Tomcat (antes de iniciarlo)
export CATALINA_OPTS="-Deventosuy.config=/ruta/a/config"
```

## Datos de prueba

Algunos usuarios que crea **CargarDatos**:

| Usuario | Contraseña | Tipo |
|---|---|---|
| `msilva` | `msilva2025` | Asistente |
| `techcorp` | `tech25corp` | Organizador |
| `udelar` | `25udelar` | Organizador |
