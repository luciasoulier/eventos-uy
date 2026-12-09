package publicar;

/** @author efviodo */

import types.*;
import servidorcentral.*;
import excepciones.AsistenteYaRegistrado;
import excepciones.CodigoInvalido;
import excepciones.DatosVacios;
import excepciones.EdicionYaExistente;
import excepciones.EmailYNicknameYaExistentes;
import excepciones.EmailYaExistente;
import excepciones.EventoYaExistente;
import excepciones.Fault;
import excepciones.NicknameYaExistente;
import excepciones.NoMasCupos;
import excepciones.NoMasCuposPatrocinio;
import excepciones.NombreInstitucionYaExistente;
import excepciones.NombreTipoRegYaExistente;
import excepciones.PatrocinioYaExistente;
import excepciones.RegistrosSuperan20;
import excepciones.UsuarioIncorrectoMovilExcepcion;
import excepciones.UsuarioOrganizadorMovilExcepcion;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.List;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.ws.Endpoint;

@WebService(targetNamespace = "http://publicar.java.main/")
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
public class WebServices {

    private Endpoint endpoint = null;
    
    private IControladorUsuario icu;
	private IControladorEvento ice;
	private IControladorInstitucion ici;
	
    public WebServices(){
    	icu = Factory.getIControladorUsuario();
    	ice = Factory.getIControladorEvento();
    	ici = Factory.getIControladorInstitucion();
    }

    // No se publican como operaciones.
    @WebMethod(exclude = true)
    public void publicar(String url){
         endpoint = Endpoint.publish(url, this);
    }

    @WebMethod(exclude = true)
    public Endpoint getEndpoint() {
            return endpoint;
    }
    
    // Servlet home.
    @WebMethod
    public String[] getCategorias() {
    	return ice.getCategorias();
    }
    
    @WebMethod
    public DTUsuarioArray listarUsuarios() {
        DTUsuarioArray array = new DTUsuarioArray();
        array.getItem().addAll(icu.listarUsuarios());
        return array;
    }
    
    @WebMethod
    public DTEventoArray listarEventosCategorias(String categoria) {
        DTEventoArray array = new DTEventoArray();
        array.getItem().addAll(ice.listarEventosCategorias(categoria));
        return array;
    }
    
    
    // Servlet institucion
    @WebMethod
    public DTInstitucionArray listarInstituciones() {
    	DTInstitucionArray array = new DTInstitucionArray();
    	array.getItem().addAll(ici.listarInstituciones());
    	return array;
    }
    
    @WebMethod
    public void altaInstitucion(String nombre, String desc, String web, String img) throws NombreInstitucionYaExistente {
    	try {
    		ici.altaInstitucion(nombre,desc, web, img);    		
    	} catch(NombreInstitucionYaExistente e) {
    		throw e;
    	}
    }
    
    @WebMethod
    public DTDetallePatrocinio consultaPatrocinio(String nombreEdicion, String codigoPatrocinio) {
    	return ici.consultaPatrocinio(nombreEdicion, codigoPatrocinio);
    }
    
    @WebMethod
    public void altaPatrocinio(String nombreEdicion, String nombreInstitucion, NivelPatrocinio nivel, float monto, String nombreTipoRegistro, int cant, String codigo, String fecha) throws PatrocinioYaExistente, RegistrosSuperan20 {
    	ici.altaPatrocinio(nombreEdicion, nombreInstitucion, nivel, monto, nombreTipoRegistro, cant, codigo, LocalDate.parse(fecha));
    }
        
    @WebMethod
    public DTEventoArray listarEventosNoFinalizados() {
        DTEventoArray array = new DTEventoArray();
        array.getItem().addAll(ice.listarEventosNoFinalizados());
        return array;
    }
    
    @WebMethod
    public void darDeBajaEvento(String nombreEvento) {
    	ice.darDeBajaEvento(nombreEvento);
    }
    
    @WebMethod
    public DTDetalleUsuario validar(String usuario, String contra) throws Fault {
    	DTDetalleUsuario usu = icu.validar(usuario, contra);
    	if (usu != null) {
    		return usu;
    	} else {
    		throw new Fault("Usuario o contraseña incorrectos");
    	}
    }
    
    @WebMethod
    public boolean esOrganizador(String nickname) {
    	return icu.esOrganizador(nickname);
    }
    
    @WebMethod
    public void altaAsistente(String nickname, String nombre, String email, String imagen, String contr, String apellido, String fechaNac, String institucion) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
    	LocalDate fecha = LocalDate.parse(fechaNac);
    	icu.altaAsistente(nickname, nombre, email, imagen, contr, apellido, fecha, institucion);
    }
    
    @WebMethod
	public void altaOrganizador(String nickname, String nombre, String email, String imagen, String contr, String desc, String link) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
    	icu.altaOrganizador(nickname, nombre, email, imagen, contr, desc, link);
    }
    
    @WebMethod
    public void seguirUsuario(String nickSeguidor, String nickSeguido) {
    	icu.seguirUsuario(nickSeguidor, nickSeguido);
    }
    
    @WebMethod
    public DTDetalleUsuario getUsuario(String nickname) {
    	return icu.getUsuario(nickname);
    }
    
    @WebMethod
    public void dejarSeguirUsuario(String nickSeguidor, String nickSeguido) {
    	icu.dejarSeguirUsuario(nickSeguidor, nickSeguido);
    }
    
    // Servlet evento
    @WebMethod
    public DTDetalleEvento detalleEvento(String nombre) {
    	return ice.detalleEvento(nombre);
    }
    
    @WebMethod
    public DTDetalleEdicion detalleEdicionEvento(String nombre) {
    	return ice.detalleEdicionEvento(nombre);
    }
    
    @WebMethod
    public DTRegistro registroAsistente(String nickname, String nombre) throws Fault {
    	DTRegistro reg = icu.registroAsistente(nickname, nombre);
    	if (reg != null) {
    		return reg;
    	} else {
    		throw new Fault("No está registrado");
    	}
    }
    
    @WebMethod
    public void archivarEdicion(String nombreEdicion) {
    	ice.archivarEdicion(nombreEdicion);
    }
    
    @WebMethod
    public DTEdicionArray obtenerEdicionesArchivadasOrg(String nicknameOrg){
    	DTEdicionArray array = new DTEdicionArray();
        array.getItem().addAll(ice.obtenerEdicionesArchivadasOrg(nicknameOrg));
    	return array;
    }
    
    @WebMethod 
    public DTAsistente obtenerDTAsistente(String nickname) {
    	return icu.obtenerDTAsistente(nickname);
    }
    
    @WebMethod 
	public void altaEvento(String nombre, String desc, String imagen, String fecha, String sigla, String[] cats) throws EventoYaExistente {
    	LocalDate fechaEnLocalDate = LocalDate.parse(fecha);
    	ice.altaEvento(nombre, desc, imagen, fechaEnLocalDate, sigla, cats);
    }
    
    @WebMethod
    public void altaEdicionEvento(String nombreEvento, String nickname, String nombreEdicion, String sigla, String pais, String ciudad, String fechaIni, String fechaFin, String fechaAlta, String imagen, String video) throws EdicionYaExistente {
    	LocalDate fechaInicioEnLocalDate = LocalDate.parse(fechaIni);
    	LocalDate fechaFinEnLocalDate = LocalDate.parse(fechaFin);
    	LocalDate fechaAltaEnLocalDate = LocalDate.parse(fechaAlta);
    	ice.altaEdicionEvento(nombreEvento, nickname, nombreEdicion, sigla, pais, ciudad, fechaInicioEnLocalDate, fechaFinEnLocalDate, fechaAltaEnLocalDate, imagen, video);
    }
    
    @WebMethod
    public void altaRegistro(String nombreEvento, String nombreEdicion, String nombreTipoRegistro, String nickname, String fecha, String codigo) throws NoMasCuposPatrocinio, AsistenteYaRegistrado, NoMasCupos, CodigoInvalido {
    	LocalDate fechaEnLocalDate = LocalDate.parse(fecha);
    	icu.altaRegistro(nombreEvento, nombreEdicion, nombreTipoRegistro, nickname, fechaEnLocalDate, codigo);
    }
    
    @WebMethod
    public void altaTipoRegistro(String nombreEdicion, String nombreTipoRegistro, String desc, float costo, int cupos) throws NombreTipoRegYaExistente {
    	ice.altaTipoRegistro(nombreEdicion, nombreTipoRegistro, desc, costo, cupos);
    }
    
    @WebMethod
    public DTOrganizador obtenerDTOrganizador(String nickname) {
    	return icu.obtenerDTOrganizador(nickname);
    }
    
    @WebMethod
    public void cambiarImagen(String nickname, String rutaImagen) {
    	icu.cambiarImagen(nickname, rutaImagen);
    }
    
    @WebMethod
    public void modificarAsistente(String nickname, String nombre, String apellido, String fechaNac, String contr) {
    	LocalDate fecha = LocalDate.parse(fechaNac);
    	icu.modificarAsistente(nickname, nombre, apellido, fecha, contr);
    }
    
    @WebMethod
    public void modificarOrganizador(String nickname, String nombre, String descripcion, String sitioWeb, String contr) {
    	icu.modificarOrganizador(nickname, nombre, descripcion, sitioWeb, contr);
    }
    
    // Servlet ajax.
    @WebMethod
    public boolean nickValido(String nick) {
    	return icu.nickValido(nick);
    }
    
    @WebMethod
    public boolean mailValido(String mail) {
    	return icu.mailValido(mail);
    }
    
    @WebMethod
    public DTEventoArray listarEventosTexto(String texto) {
    	DTEventoArray array = new DTEventoArray();
        array.getItem().addAll(ice.listarEventosTexto(texto));
    	return array;
    }
    
    @WebMethod
    public DTEdicionArray listarEdicionesTexto(String texto) {
    	DTEdicionArray array = new DTEdicionArray();
        array.getItem().addAll(ice.listarEdicionesTexto(texto));
    	return array;
    }
    
    // Servlet movil.
    @WebMethod
    public DTAsistente validarMovil(String usuario, String contraseña) throws UsuarioOrganizadorMovilExcepcion, UsuarioIncorrectoMovilExcepcion {
    	return icu.validarMovil(usuario, contraseña);
    }
    
    @WebMethod
    public void confirmarAsistencia(String nick, String edi) {
    	icu.confirmarAsistencia(nick, edi);
    }
    
    // Imágenes: se leen y se guardan en la carpeta configurada (ver Configuracion.carpetaArchivos()).
    // Solo se usa el nombre del archivo, para no permitir rutas como "../otro/archivo".
    @WebMethod
    public byte[] getFile(@WebParam(name = "fileName") String name) throws IOException {
        String safeName = Paths.get(name).getFileName().toString();
        Path file = Configuracion.carpetaArchivos().resolve(safeName);
        if (!Files.exists(file)) {
            throw new FileNotFoundException("No existe el archivo: " + name);
        }
        return Files.readAllBytes(file);
    }

    
    @WebMethod
    public void setFile(
            @WebParam(name = "fileName") String name,
            @WebParam(name = "content") byte[] data
    ) throws IOException {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("fileName no puede ser nulo o vacío");
        }
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("content no puede ser nulo o vacío");
        }

        String safeName = Paths.get(name).getFileName().toString();

        Path target = Configuracion.carpetaArchivos().resolve(safeName);

        try (OutputStream os = Files.newOutputStream(
                target,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {
            os.write(data);
        }
    }
    
    @WebMethod
    public void incrementarVisitaEvento(String nombreEvento) {
    	ice.incrementarVisitasEvento(nombreEvento);
    }
    
    // No se usan: existen para que se generen los DT restantes.    
    @WebMethod
    public DTDetalleTipoRegistro generarDTDetalleTipoRegistro() {
    	return null;
    }
    
    @WebMethod
    public DTEdicion generarDTEdicion() {
    	return null;
    }
    
    @WebMethod
    public DTEvento generarDTEvento() {
    	return null;
    }
    
    @WebMethod
    public DTInstitucion generarDTInstitucion() {
    	return null;
    }
    
    @WebMethod
    public DTPatrocinio generarDTPatrocinio() {
    	return null;
    }
    
    @WebMethod
    public DTTipoRegistro generarDTTipoRegistro() {
    	return null;
    }
}

