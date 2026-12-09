package publicar;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/** Configuración del servidor central, leída de servidorcentral.properties (ver README).
 *  Los valores que faltan toman su valor por defecto. */
public final class Configuracion {

    private static final String ARCHIVO_CONFIG = "servidorcentral.properties";
    private static final Properties PROPS = cargar();

    private Configuracion() {
    }

    /** URL donde se publican los web services. Por defecto {@code http://localhost:9128/webservices}. */
    public static String urlPublicacion() {
        String ip = PROPS.getProperty("ws.ip", "localhost");
        String port = PROPS.getProperty("ws.port", "9128");
        String path = PROPS.getProperty("ws.path", "/webservices");
        return "http://" + ip + ":" + port + path;
    }

    /** Carpeta donde se guardan y desde donde se sirven las imágenes. Por defecto {@code files}. */
    public static Path carpetaArchivos() {
        return Paths.get(PROPS.getProperty("files.dir", "files"));
    }

    private static Properties cargar() {
        Properties props = new Properties();
        String dir = System.getProperty("eventosuy.config", System.getenv("EVENTOSUY_CONFIG"));
        if (dir != null) {
            Path archivo = Paths.get(dir, ARCHIVO_CONFIG);
            if (Files.isRegularFile(archivo)) {
                try (InputStream in = Files.newInputStream(archivo)) {
                    props.load(in);
                } catch (IOException e) {
                    throw new UncheckedIOException("No se pudo leer " + archivo, e);
                }
            }
        }
        return props;
    }
}
