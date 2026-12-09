package servidorcentral;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import types.DTAsistente;
import types.DTDetalleEdicion;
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

public class ControladorUsuario implements IControladorUsuario {

		public ControladorUsuario() {
			super();
		}
		
		public void altaOrganizador(String nickname, String nombre, String email, String imagen, String contr, String desc, String link) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
			if (nickname.isEmpty() || nombre.isEmpty()||  email.isEmpty() || desc.isEmpty()) {
				throw new DatosVacios("No se aceptan campos vacios");
			}
			
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			boolean okN = manejadorUsuario.nicknameValido(nickname);
			boolean okE = manejadorUsuario.emailValido(email);
			if (!okN && !okE)
				throw new EmailYNicknameYaExistentes("El nickname y el email ya existen");
			else if (!okN)
				throw new NicknameYaExistente("El nickname ya existe");
			else if (!okE)
				throw new EmailYaExistente("El email ya existe");
			else {
				String img = (imagen.isEmpty()) ? "usuarioGral.jpg" : imagen;
				Organizador organizador = new Organizador(nickname, nombre, email, img, contr, desc, link);
				manejadorUsuario.agregarOrganizador(organizador);
			}
		}
	
		public void altaAsistente(String nickname, String nombre, String email, String imagen, String contr, String apellido, LocalDate fechaNac, String institucion) throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios{
			if (nickname.isEmpty() || nombre.isEmpty() ||  email.isEmpty() || apellido.isEmpty() || fechaNac == null) {
				throw new DatosVacios("No se aceptan campos vacios");
			}
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			boolean okN = manejadorUsuario.nicknameValido(nickname);
			boolean okE = manejadorUsuario.emailValido(email);
			if (!okN && !okE)
				throw new EmailYNicknameYaExistentes("El nickname y el email ya existen");
			else if (!okN)
				throw new NicknameYaExistente("El nickname ya existe");
			else if (!okE)
				throw new EmailYaExistente("El email ya existe");
			else {
				Institucion ins = null;
				if (institucion != null){
					ControladorInstitucion contrInstitucion = new ControladorInstitucion();
					ins = contrInstitucion.getInstitucion(institucion);	
				}
				String img = (imagen.isEmpty()) ? "usuarioGral.jpg" : imagen;
				Asistente asis = new Asistente(nickname, nombre, email, img, contr, apellido, fechaNac, ins);
				manejadorUsuario.agregarAsistente(asis);
			}
		}
		
		public void altaRegistro(String nombreEvento, String nombreEdicion, String nombreTipoRegistro, String nickname, LocalDate fecha, String codigo) throws CodigoInvalido, AsistenteYaRegistrado, NoMasCupos, NoMasCuposPatrocinio {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asis = manejadorUsuario.getAsistente(nickname);
			if (!asis.estaRegistradoEdicion(nombreEdicion)) {
				IControladorEvento contrEvento = Factory.getIControladorEvento();
				TipoRegistro tipoRegistro = contrEvento.getTipoRegistro(nombreEvento, nombreEdicion, nombreTipoRegistro);
				Edicion edicion = contrEvento.getEdicion(nombreEdicion);
				if (tipoRegistro.getVendidos() < tipoRegistro.getCupos()) {
					boolean tieneCodigo = false;
					if (!codigo.equals("")) {
						Patrocinio patrocinio = tipoRegistro.existePatrocinio(codigo);
						if (patrocinio == null || patrocinio.getInstitucion() != asis.getInstitucion()) {
							throw new CodigoInvalido("El codigo no es valido");
						}
						else if (patrocinio != null && patrocinio.getUsados() >= patrocinio.getCant()) {
							throw new NoMasCuposPatrocinio("No quedan más cupos para este código.");
						}
						tieneCodigo = true;
						patrocinio.setUsados(patrocinio.getUsados() + 1);
					}
					tipoRegistro.setVendidos(tipoRegistro.getVendidos() + 1);
					Registro reg = asis.altaRegistro(fecha, tipoRegistro, tieneCodigo, edicion);
					contrEvento.agregarRegistro(reg, nombreEvento, nombreEdicion);
				} else
					throw new NoMasCupos("No quedan cupos de este tipo");
			} else {
				throw new AsistenteYaRegistrado("El usuario ya se registro a la edicion");
			}
		}
		
		public DTRegistro registroAsistente(String nickname, String nombre) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asis = manejadorUsuario.getAsistente(nickname);
			DTRegistro reg = asis.getDTRegistroEdicion(nombre);
			return reg;
		}
		
		public List<DTEvento> listarEventos(){
			IControladorEvento contrEvento = Factory.getIControladorEvento();
			return contrEvento.listarEventos();
		}
		
		public List<DTEdicion> listarEdicionesEvento(String nombreEvento){
			IControladorEvento contrEvento = Factory.getIControladorEvento();
			return contrEvento.listarEdicionesEvento(nombreEvento);
		}
		
		public List<DTTipoRegistro> listarTipoRegistroEdicion(String nombreEdicion){
			IControladorEvento contrEvento = Factory.getIControladorEvento();
			return contrEvento.listarTiposRegistroEdicion(nombreEdicion);
		}
		
		public List<DTAsistente> listarAsistentes(){
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			List<DTAsistente> res = new ArrayList<DTAsistente>();
			
			Asistente[] asists = manejadorUsuario.getAsistentes();
			if (asists != null)	
				for (int i = 0; i < asists.length; i++) {
					res.add(asists[i].toDTDetalle());
				}
			return res;
		}
	
		public List<DTUsuario> listarUsuarios() {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			List<DTUsuario> res = new ArrayList<DTUsuario>();
			
			Asistente[] asists = manejadorUsuario.getAsistentes();
			for (int i = 0; i < asists.length; i++) {
				res.add(asists[i].toDTUsuario());
			}
			
			Organizador[] orgs = manejadorUsuario.getOrganizadores();
			for (int i = 0; i < orgs.length; i++) {
				res.add(orgs[i].toDTUsuario());
			}
			return res;
		}
		
		public List<DTUsuario> listarOrganizadores() throws UsuarioNoExisteExcepcion {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			List<DTUsuario> res = new ArrayList<DTUsuario>();
			Organizador[] orgs = manejadorUsuario.getOrganizadores();
			if (orgs == null) {
				throw new UsuarioNoExisteExcepcion("No hay organizadores");
			}

			for (int i = 0; i < orgs.length; i++) {
				res.add(orgs[i].toDTUsuario());
			}
			return res;
		}
		
		public List<DTRegistro> listarRegistrosUsuario(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asist = manejadorUsuario.getAsistente(nickname);
			return asist.listarRegistros();
		}
		
		public List<DTInstitucion> listarInstituciones() {
			ControladorInstitucion contrInstitucion = new ControladorInstitucion();
			return contrInstitucion.listarInstituciones();
		}
		
		public DTOrganizador mostrarOrganizador(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			return manejadorUsuario.getOrganizador(nickname).toDTDetalle();
		}
	
		public DTAsistente mostrarAsistente(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			return manejadorUsuario.getAsistente(nickname).toDTDetalle();
		}
	
		public DTDetalleEdicion detalleEdicionEvento(String nombreEdicion) {
			ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
			Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
			return edicion.detalle();
		}
		
		public DTRegistro getDTRegistroTipo(String nickname, String tipo) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asi = manejadorUsuario.getAsistente(nickname);
			return asi.getDTRegistroTipo(tipo);
		}
		
		public DTDetalleUsuario mostrarUsuario(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			if (manejadorUsuario.esOrganizador(nickname))
				return manejadorUsuario.getOrganizador(nickname).toDTDetalle();
			else
				return manejadorUsuario.getAsistente(nickname).toDTDetalle();
		}
		
		public void modificarAsistente(String nickname, String nombre, String apellido, LocalDate fechaNac, String contr) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asi = manejadorUsuario.getAsistente(nickname);
			if (!asi.getNombre().equals(nombre)) {
				asi.setNombre(nombre);
			}
			if (!asi.getApellido().equals(apellido)) {
				asi.setApellido(apellido);
			}
			if (!asi.getNacimiento().equals(fechaNac)) {
				asi.setNacimiento(fechaNac);
			}
			if (!asi.getContr().equals(contr) && !contr.equals("")) {
				asi.setContr(contr);
			}
		}
		public void modificarOrganizador(String nickname, String nombre, String descripcion, String link, String contr) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Organizador org = manejadorUsuario.getOrganizador(nickname);
			if (!org.getNombre().equals(nombre)) {
				org.setNombre(nombre);
			}
			if (!org.getDescripcion().equals(descripcion)) {
				org.setDescripcion(descripcion);
			}
			if (!org.getLink().equals(link)) {
				org.setLink(link);
			}
			if (!org.getContr().equals(contr) && !contr.equals("")) {
				org.setContr(contr);
			}
		}
		
		public DTDetalleUsuario[] getUsuarios() throws UsuarioNoExisteExcepcion{
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente[] asis = manejadorUsuario.getAsistentes();
			Organizador[] org = manejadorUsuario.getOrganizadores();
			
			if ((asis == null || asis.length == 0) && (org == null || org.length == 0))
				throw new UsuarioNoExisteExcepcion("No hay usuarios registrados");
			
			// Si falta un tipo de usuario, se usa un array vacío.
			if (asis == null) asis = new Asistente[0];
			if (org == null) org = new Organizador[0];
			
			DTDetalleUsuario[] usuario = new DTDetalleUsuario[asis.length + org.length ];
			int indice = 0;
			for (; indice < asis.length; indice++) {
				usuario[indice] = asis[indice].toDTDetalle();
			}
			for (int j = 0; j < org.length; indice++, j++) {
				usuario[indice] = org[j].toDTDetalle();
			}
			
			return usuario;
		}
		
		public Organizador getOrganizador(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			return manejadorUsuario.getOrganizador(nickname);
		}
		
		public DTOrganizador obtenerDTOrganizador(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Organizador org = manejadorUsuario.getOrganizador(nickname);
			if (org == null) {
				return null;
			} else {
				return org.toDTDetalle();				
			}
		}
		
		public DTAsistente obtenerDTAsistente(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asi = manejadorUsuario.getAsistente(nickname);
			if (asi == null) {
				return null;
			} else {
				return asi.toDTDetalle();				
			}
		}
		
		public boolean esOrganizador(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			return manejadorUsuario.esOrganizador(nickname);
		}
		
		public DTDetalleUsuario validar(String usuario, String contr) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistente(usuario);
			if (usu == null) {
				usu = manejadorUsuario.getOrganizador(usuario);
			}
			if (usu == null) {
				usu = manejadorUsuario.getAsistenteMail(usuario);
			}
			if (usu == null) {
				usu = manejadorUsuario.getOrganizadorMail(usuario);
			}
			if (usu != null && usu.getContr().equals(contr)) {
				return usu.toDTDetalle();
			} else {
				return null;
			}
		}
		
		public DTAsistente validarMovil(String usuario, String contraseña) throws UsuarioOrganizadorMovilExcepcion, UsuarioIncorrectoMovilExcepcion {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistente(usuario);
			
			if (usu == null) {
				usu = manejadorUsuario.getAsistenteMail(usuario);
			}
			if (usu != null && usu.getContr().equals(contraseña)) {
				return (DTAsistente) usu.toDTDetalle();
			}
			else {
				if ((manejadorUsuario.getOrganizador(usuario) != null) || (manejadorUsuario.getOrganizadorMail(usuario) != null)) {
					throw new UsuarioOrganizadorMovilExcepcion("Los organizadores no pueden acceder mediante el móvil");
				}
				else {
					throw new UsuarioIncorrectoMovilExcepcion("Usuario y/o contraseña incorrecto");
				}
			}
		}
		
		public boolean nickValido(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistente(nickname);
			if (usu == null) {
				usu = manejadorUsuario.getOrganizador(nickname);
			}
			return usu == null;
		}
		
		public boolean mailValido(String mail) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistenteMail(mail);
			if (usu == null) {
				usu = manejadorUsuario.getOrganizadorMail(mail);
			}
			return usu == null;
		}

		
		public DTDetalleUsuario getUsuario(String nickname) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistente(nickname);
			if (usu == null) {
				usu = manejadorUsuario.getOrganizador(nickname);
			}
			return usu.toDTDetalle();
		}

		
		public void cambiarImagen(String nickname, String img) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario usu = manejadorUsuario.getAsistente(nickname);
			if (usu == null) {
				usu = manejadorUsuario.getOrganizador(nickname);
			}
			usu.setImagen(img);	
			
		}
		
		public void seguirUsuario(String nickSeguidor, String nickSeguido) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario seguido = null;
			if (manejadorUsuario.esOrganizador(nickSeguido))
				seguido = manejadorUsuario.getOrganizador(nickSeguido);
			else
				seguido = manejadorUsuario.getAsistente(nickSeguido);
			
			Usuario seguidor = null;
			if (manejadorUsuario.esOrganizador(nickSeguidor))
				seguidor = manejadorUsuario.getOrganizador(nickSeguidor);
			else
				seguidor = manejadorUsuario.getAsistente(nickSeguidor);
			
			seguido.agregarSeguidor(seguidor);
			seguidor.agregarSeguido(seguido);
		}
		
		public void dejarSeguirUsuario(String nickSeguidor, String nickSeguido) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Usuario seguido = null;
			if (manejadorUsuario.esOrganizador(nickSeguido))
				seguido = manejadorUsuario.getOrganizador(nickSeguido);
			else
				seguido = manejadorUsuario.getAsistente(nickSeguido);
			
			Usuario seguidor = null;
			if (manejadorUsuario.esOrganizador(nickSeguidor))
				seguidor = manejadorUsuario.getOrganizador(nickSeguidor);
			else
				seguidor = manejadorUsuario.getAsistente(nickSeguidor);
			
			seguido.eliminarSeguidor(nickSeguidor);
			seguidor.eliminarSeguido(nickSeguido);
		}
		
		public void confirmarAsistencia(String nickname, String edicion) {
			ManejadorUsuario manejadorUsuario = ManejadorUsuario.getInstance();
			Asistente asistente = manejadorUsuario.getAsistente(nickname);
			Registro registro = asistente.getRegistro(edicion);
			registro.setAsistio(true);
		}	
		
}