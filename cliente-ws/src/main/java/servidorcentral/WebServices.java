// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.ws.Action;
import jakarta.xml.ws.FaultAction;

@WebService(name = "WebServices", targetNamespace = "http://publicar.java.main/")
@SOAPBinding(style = SOAPBinding.Style.RPC)
@XmlSeeAlso({
    ObjectFactory.class
})
public interface WebServices {

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarUsuariosRequest", output = "http://publicar.java.main/WebServices/listarUsuariosResponse")
    public DTUsuarioArray listarUsuarios();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/obtenerDTOrganizadorRequest", output = "http://publicar.java.main/WebServices/obtenerDTOrganizadorResponse")
    public DtOrganizador obtenerDTOrganizador(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/validarRequest", output = "http://publicar.java.main/WebServices/validarResponse", fault = {
        @FaultAction(className = Fault_Exception.class, value = "http://publicar.java.main/WebServices/validar/Fault/Fault")
    })
    public DtDetalleUsuario validar(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1)
        throws Fault_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/obtenerEdicionesArchivadasOrgRequest", output = "http://publicar.java.main/WebServices/obtenerEdicionesArchivadasOrgResponse")
    public DTEdicionArray obtenerEdicionesArchivadasOrg(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarEventosNoFinalizadosRequest", output = "http://publicar.java.main/WebServices/listarEventosNoFinalizadosResponse")
    public DTEventoArray listarEventosNoFinalizados();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/esOrganizadorRequest", output = "http://publicar.java.main/WebServices/esOrganizadorResponse")
    public boolean esOrganizador(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/validarMovilRequest", output = "http://publicar.java.main/WebServices/validarMovilResponse", fault = {
        @FaultAction(className = UsuarioOrganizadorMovilExcepcion_Exception.class, value = "http://publicar.java.main/WebServices/validarMovil/Fault/UsuarioOrganizadorMovilExcepcion"),
        @FaultAction(className = UsuarioIncorrectoMovilExcepcion_Exception.class, value = "http://publicar.java.main/WebServices/validarMovil/Fault/UsuarioIncorrectoMovilExcepcion")
    })
    public DtAsistente validarMovil(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1)
        throws UsuarioIncorrectoMovilExcepcion_Exception, UsuarioOrganizadorMovilExcepcion_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/registroAsistenteRequest", output = "http://publicar.java.main/WebServices/registroAsistenteResponse", fault = {
        @FaultAction(className = Fault_Exception.class, value = "http://publicar.java.main/WebServices/registroAsistente/Fault/Fault")
    })
    public DtRegistro registroAsistente(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1)
        throws Fault_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/getUsuarioRequest", output = "http://publicar.java.main/WebServices/getUsuarioResponse")
    public DtDetalleUsuario getUsuario(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/cambiarImagenRequest", output = "http://publicar.java.main/WebServices/cambiarImagenResponse")
    public void cambiarImagen(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/dejarSeguirUsuarioRequest", output = "http://publicar.java.main/WebServices/dejarSeguirUsuarioResponse")
    public void dejarSeguirUsuario(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/seguirUsuarioRequest", output = "http://publicar.java.main/WebServices/seguirUsuarioResponse")
    public void seguirUsuario(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/confirmarAsistenciaRequest", output = "http://publicar.java.main/WebServices/confirmarAsistenciaResponse")
    public void confirmarAsistencia(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/nickValidoRequest", output = "http://publicar.java.main/WebServices/nickValidoResponse")
    public boolean nickValido(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/mailValidoRequest", output = "http://publicar.java.main/WebServices/mailValidoResponse")
    public boolean mailValido(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarEventosCategoriasRequest", output = "http://publicar.java.main/WebServices/listarEventosCategoriasResponse")
    public DTEventoArray listarEventosCategorias(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/darDeBajaEventoRequest", output = "http://publicar.java.main/WebServices/darDeBajaEventoResponse")
    public void darDeBajaEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarEdicionesTextoRequest", output = "http://publicar.java.main/WebServices/listarEdicionesTextoResponse")
    public DTEdicionArray listarEdicionesTexto(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarEventosTextoRequest", output = "http://publicar.java.main/WebServices/listarEventosTextoResponse")
    public DTEventoArray listarEventosTexto(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/archivarEdicionRequest", output = "http://publicar.java.main/WebServices/archivarEdicionResponse")
    public void archivarEdicion(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTDetalleTipoRegistroRequest", output = "http://publicar.java.main/WebServices/generarDTDetalleTipoRegistroResponse")
    public DtDetalleTipoRegistro generarDTDetalleTipoRegistro();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTInstitucionRequest", output = "http://publicar.java.main/WebServices/generarDTInstitucionResponse")
    public DtInstitucion generarDTInstitucion();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTPatrocinioRequest", output = "http://publicar.java.main/WebServices/generarDTPatrocinioResponse")
    public DtPatrocinio generarDTPatrocinio();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTTipoRegistroRequest", output = "http://publicar.java.main/WebServices/generarDTTipoRegistroResponse")
    public DtTipoRegistro generarDTTipoRegistro();

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/setFileRequest", output = "http://publicar.java.main/WebServices/setFileResponse", fault = {
        @FaultAction(className = IOException_Exception.class, value = "http://publicar.java.main/WebServices/setFile/Fault/IOException")
    })
    public void setFile(
        @WebParam(name = "fileName", partName = "fileName")
        String fileName,
        @WebParam(name = "content", partName = "content")
        byte[] content)
        throws IOException_Exception
    ;

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/incrementarVisitaEventoRequest", output = "http://publicar.java.main/WebServices/incrementarVisitaEventoResponse")
    public void incrementarVisitaEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTEdicionRequest", output = "http://publicar.java.main/WebServices/generarDTEdicionResponse")
    public DtEdicion generarDTEdicion();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/generarDTEventoRequest", output = "http://publicar.java.main/WebServices/generarDTEventoResponse")
    public DtEvento generarDTEvento();

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/getFileRequest", output = "http://publicar.java.main/WebServices/getFileResponse", fault = {
        @FaultAction(className = IOException_Exception.class, value = "http://publicar.java.main/WebServices/getFile/Fault/IOException")
    })
    public byte[] getFile(
        @WebParam(name = "fileName", partName = "fileName")
        String fileName)
        throws IOException_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/obtenerDTAsistenteRequest", output = "http://publicar.java.main/WebServices/obtenerDTAsistenteResponse")
    public DtAsistente obtenerDTAsistente(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaEdicionEventoRequest", output = "http://publicar.java.main/WebServices/altaEdicionEventoResponse", fault = {
        @FaultAction(className = EdicionYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaEdicionEvento/Fault/EdicionYaExistente")
    })
    public void altaEdicionEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        String arg5,
        @WebParam(name = "arg6", partName = "arg6")
        String arg6,
        @WebParam(name = "arg7", partName = "arg7")
        String arg7,
        @WebParam(name = "arg8", partName = "arg8")
        String arg8,
        @WebParam(name = "arg9", partName = "arg9")
        String arg9,
        @WebParam(name = "arg10", partName = "arg10")
        String arg10)
        throws EdicionYaExistente_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/getCategoriasRequest", output = "http://publicar.java.main/WebServices/getCategoriasResponse")
    public StringArray getCategorias();

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaEventoRequest", output = "http://publicar.java.main/WebServices/altaEventoResponse", fault = {
        @FaultAction(className = EventoYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaEvento/Fault/EventoYaExistente")
    })
    public void altaEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        StringArray arg5)
        throws EventoYaExistente_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/detalleEventoRequest", output = "http://publicar.java.main/WebServices/detalleEventoResponse")
    public DtDetalleEvento detalleEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/modificarAsistenteRequest", output = "http://publicar.java.main/WebServices/modificarAsistenteResponse")
    public void modificarAsistente(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4);

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/listarInstitucionesRequest", output = "http://publicar.java.main/WebServices/listarInstitucionesResponse")
    public DTInstitucionArray listarInstituciones();

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaOrganizadorRequest", output = "http://publicar.java.main/WebServices/altaOrganizadorResponse", fault = {
        @FaultAction(className = EmailYNicknameYaExistentes_Exception.class, value = "http://publicar.java.main/WebServices/altaOrganizador/Fault/EmailYNicknameYaExistentes"),
        @FaultAction(className = NicknameYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaOrganizador/Fault/NicknameYaExistente"),
        @FaultAction(className = EmailYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaOrganizador/Fault/EmailYaExistente"),
        @FaultAction(className = DatosVacios_Exception.class, value = "http://publicar.java.main/WebServices/altaOrganizador/Fault/DatosVacios")
    })
    public void altaOrganizador(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        String arg5,
        @WebParam(name = "arg6", partName = "arg6")
        String arg6)
        throws DatosVacios_Exception, EmailYNicknameYaExistentes_Exception, EmailYaExistente_Exception, NicknameYaExistente_Exception
    ;

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaAsistenteRequest", output = "http://publicar.java.main/WebServices/altaAsistenteResponse", fault = {
        @FaultAction(className = EmailYNicknameYaExistentes_Exception.class, value = "http://publicar.java.main/WebServices/altaAsistente/Fault/EmailYNicknameYaExistentes"),
        @FaultAction(className = NicknameYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaAsistente/Fault/NicknameYaExistente"),
        @FaultAction(className = EmailYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaAsistente/Fault/EmailYaExistente"),
        @FaultAction(className = DatosVacios_Exception.class, value = "http://publicar.java.main/WebServices/altaAsistente/Fault/DatosVacios")
    })
    public void altaAsistente(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        String arg5,
        @WebParam(name = "arg6", partName = "arg6")
        String arg6,
        @WebParam(name = "arg7", partName = "arg7")
        String arg7)
        throws DatosVacios_Exception, EmailYNicknameYaExistentes_Exception, EmailYaExistente_Exception, NicknameYaExistente_Exception
    ;

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/modificarOrganizadorRequest", output = "http://publicar.java.main/WebServices/modificarOrganizadorResponse")
    public void modificarOrganizador(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaPatrocinioRequest", output = "http://publicar.java.main/WebServices/altaPatrocinioResponse", fault = {
        @FaultAction(className = PatrocinioYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaPatrocinio/Fault/PatrocinioYaExistente"),
        @FaultAction(className = RegistrosSuperan20_Exception.class, value = "http://publicar.java.main/WebServices/altaPatrocinio/Fault/RegistrosSuperan20")
    })
    public void altaPatrocinio(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        NivelPatrocinio arg2,
        @WebParam(name = "arg3", partName = "arg3")
        float arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        int arg5,
        @WebParam(name = "arg6", partName = "arg6")
        String arg6,
        @WebParam(name = "arg7", partName = "arg7")
        String arg7)
        throws PatrocinioYaExistente_Exception, RegistrosSuperan20_Exception
    ;

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaInstitucionRequest", output = "http://publicar.java.main/WebServices/altaInstitucionResponse", fault = {
        @FaultAction(className = NombreInstitucionYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaInstitucion/Fault/NombreInstitucionYaExistente")
    })
    public void altaInstitucion(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3)
        throws NombreInstitucionYaExistente_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/consultaPatrocinioRequest", output = "http://publicar.java.main/WebServices/consultaPatrocinioResponse")
    public DtDetallePatrocinio consultaPatrocinio(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1);

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaTipoRegistroRequest", output = "http://publicar.java.main/WebServices/altaTipoRegistroResponse", fault = {
        @FaultAction(className = NombreTipoRegYaExistente_Exception.class, value = "http://publicar.java.main/WebServices/altaTipoRegistro/Fault/NombreTipoRegYaExistente")
    })
    public void altaTipoRegistro(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        float arg3,
        @WebParam(name = "arg4", partName = "arg4")
        int arg4)
        throws NombreTipoRegYaExistente_Exception
    ;

    @WebMethod
    @Action(input = "http://publicar.java.main/WebServices/altaRegistroRequest", output = "http://publicar.java.main/WebServices/altaRegistroResponse", fault = {
        @FaultAction(className = NoMasCuposPatrocinio_Exception.class, value = "http://publicar.java.main/WebServices/altaRegistro/Fault/NoMasCuposPatrocinio"),
        @FaultAction(className = AsistenteYaRegistrado_Exception.class, value = "http://publicar.java.main/WebServices/altaRegistro/Fault/AsistenteYaRegistrado"),
        @FaultAction(className = NoMasCupos_Exception.class, value = "http://publicar.java.main/WebServices/altaRegistro/Fault/NoMasCupos"),
        @FaultAction(className = CodigoInvalido_Exception.class, value = "http://publicar.java.main/WebServices/altaRegistro/Fault/CodigoInvalido")
    })
    public void altaRegistro(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0,
        @WebParam(name = "arg1", partName = "arg1")
        String arg1,
        @WebParam(name = "arg2", partName = "arg2")
        String arg2,
        @WebParam(name = "arg3", partName = "arg3")
        String arg3,
        @WebParam(name = "arg4", partName = "arg4")
        String arg4,
        @WebParam(name = "arg5", partName = "arg5")
        String arg5)
        throws AsistenteYaRegistrado_Exception, CodigoInvalido_Exception, NoMasCuposPatrocinio_Exception, NoMasCupos_Exception
    ;

    @WebMethod
    @WebResult(partName = "return")
    @Action(input = "http://publicar.java.main/WebServices/detalleEdicionEventoRequest", output = "http://publicar.java.main/WebServices/detalleEdicionEventoResponse")
    public DtDetalleEdicion detalleEdicionEvento(
        @WebParam(name = "arg0", partName = "arg0")
        String arg0);

}
