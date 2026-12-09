package cliente;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import javax.xml.namespace.QName;

import servidorcentral.WebServices;
import servidorcentral.WebServicesService;

/** Acceso a los web services del servidor central.
 *  La URL del WSDL se lee de cliente.properties (ver README). */
public final class ServidorCentral {

    public static final String WSDL_POR_DEFECTO = "http://localhost:9128/webservices?wsdl";

    private static final String ARCHIVO_CONFIG = "cliente.properties";
    private static final QName SERVICIO = new QName("http://publicar.java.main/", "WebServicesService");

    private ServidorCentral() {
    }

    public static WebServices getPort() throws IOException {
        URL wsdl = new URL(cargarConfiguracion().getProperty("ws.url", WSDL_POR_DEFECTO));
        return new WebServicesService(wsdl, SERVICIO).getWebServicesPort();
    }

    private static Properties cargarConfiguracion() throws IOException {
        Properties props = new Properties();
        String dir = System.getProperty("eventosuy.config", System.getenv("EVENTOSUY_CONFIG"));
        if (dir != null) {
            Path archivo = Paths.get(dir, ARCHIVO_CONFIG);
            if (Files.isRegularFile(archivo)) {
                try (InputStream in = Files.newInputStream(archivo)) {
                    props.load(in);
                }
            }
        }
        return props;
    }
}
