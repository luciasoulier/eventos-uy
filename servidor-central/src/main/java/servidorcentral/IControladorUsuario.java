package servidorcentral;

import java.time.LocalDate;
import java.util.List;

import types.DTAsistente;
import types.DTDetalleUsuario;
import types.DTEdicion;
import types.DTEvento;
import types.DTInstitucion;
import types.DTOrganizador;
import types.DTRegistro;
import types.DTTipoRegistro;
import types.DTUsuario;
import excepciones.AsistenteYaRegistrado;
import excepciones.CodigoInvalido;
import excepciones.DatosVacios;
import excepciones.EmailYNicknameYaExistentes;
import excepciones.EmailYaExistente;
import excepciones.NicknameYaExistente;
import excepciones.NoMasCupos;
import excepciones.NoMasCuposPatrocinio;
import excepciones.UsuarioIncorrectoMovilExcepcion;
import excepciones.UsuarioNoExisteExcepcion;
import excepciones.UsuarioOrganizadorMovilExcepcion;


public interface IControladorUsuario {

	void altaOrganizador(String nickname, String nombre, String email, String imagen, String contr, String desc, String link) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios;
    
    void altaAsistente(String nickname, String nombre, String email, String imagen, String contr, String apellido, LocalDate fechaNac, String institucion) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios;
    
    void altaRegistro(String nombreEvento, String nombreEdicion, String nombreTipoRegistro, String nickname, LocalDate fecha, String codigo) throws NoMasCuposPatrocinio, AsistenteYaRegistrado, NoMasCupos, CodigoInvalido;
    
    List<DTEvento> listarEventos();
    
    List<DTEdicion> listarEdicionesEvento(String nombreEvento);
    
    List<DTTipoRegistro> listarTipoRegistroEdicion(String nombreEdicion);
    
    List<DTAsistente> listarAsistentes();
    
    List<DTUsuario> listarUsuarios();
    
    List<DTInstitucion> listarInstituciones();
    
    DTDetalleUsuario mostrarUsuario(String nickname);
    
    void modificarAsistente(String nickname, String nombre, String apellido, LocalDate fechaNac, String contr);
    
    void modificarOrganizador(String nickname, String nombre, String descripcion, String link, String contr);
    
    DTDetalleUsuario[] getUsuarios() throws UsuarioNoExisteExcepcion;
    
    DTOrganizador obtenerDTOrganizador(String nickname);
    
    DTAsistente obtenerDTAsistente(String nickname);
    
    DTRegistro getDTRegistroTipo(String nickname, String tipo);
    
    boolean esOrganizador(String nickname);
    
    List<DTRegistro> listarRegistrosUsuario(String nickname);
    
    DTDetalleUsuario validar(String usuario, String contraseña);
    
    DTAsistente validarMovil(String usuario, String contraseña) throws UsuarioOrganizadorMovilExcepcion, UsuarioIncorrectoMovilExcepcion;
    
    DTRegistro registroAsistente(String nickname, String nombre);
        
    DTDetalleUsuario getUsuario(String nickname);
    
    void cambiarImagen(String nickname, String img);
    
    void dejarSeguirUsuario(String nickSeguidor, String nickSeguido);
    
    void seguirUsuario(String nickSeguidor, String nickSeguido);
    
    void confirmarAsistencia(String nickname, String edicion);
    
    boolean nickValido(String nickname);
    
    boolean mailValido(String mail);
}
