package casosDePrueba;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import excepciones.*;
import servidorcentral.*;
import types.*;

public class MergeControladorEventoTest {
	
	private IControladorEvento ice = Factory.getInstance().getIControladorEvento();
	private IControladorUsuario icu = Factory.getInstance().getIControladorUsuario();
	private ManejadorEvento me = ManejadorEvento.getInstance();
	
	
	@Test
	public void altaEventoCorrecto() throws EventoYaExistente {
		String nombre = "evento1";
		String desc = "desc1";
		LocalDate fecha = LocalDate.now();
		String sigla = "sigla1";
		ice.altaCategoria("cat");
		Categoria cat = me.getCategoria("cat");
		String imagen = "";
		ArrayList<Categoria> cats = new ArrayList<Categoria>();
		cats.add(cat);
		ice.altaEvento(nombre, desc, imagen, fecha, sigla, List.of("cat").toArray(new String[0]));
		
		Evento ev = me.getEvento(nombre);
		assertAll("ev",
				() -> assertEquals(nombre, ev.getNombre()),
				() -> assertEquals(desc, ev.getDescripcion()),
				() -> assertEquals(fecha, ev.getFechaAlta()),
				() -> assertEquals(sigla, ev.getSigla()),
				() -> assertEquals(cats, ev.getCategorias())
				);
	}
	
	@Test
	public void altaEventoIncorrecto() throws EventoYaExistente {
		String nombre = "evento2";
		String desc = "desc2";
		LocalDate fecha = LocalDate.now();
		String sigla = "sigla2";
		ice.altaCategoria("cat2");
		Categoria cat = me.getCategoria("cat2");
		String imagen = "imagen2";
		ArrayList<Categoria> cats = new ArrayList<Categoria>();
		cats.add(cat);
		ice.altaEvento(nombre, desc, imagen, fecha, sigla, List.of("cat2").toArray(new String[0]));
		
		assertThrows(EventoYaExistente.class, () -> {
			ice.altaEvento(nombre, desc, imagen, fecha, sigla, List.of("cat2").toArray(new String[0]));
		});
	}

	@Test
	public void altaEdicionCorrecto() throws EdicionYaExistente, EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, NombreTipoRegYaExistente, PatrocinioYaExistente, RegistrosSuperan20, DatosVacios, NombreInstitucionYaExistente, NoMasCupos, AsistenteYaRegistrado, EventoYaExistente{
		
		icu.altaOrganizador("nickname", "Organizador", "alguien@mail.com", "img", "pass", "desc", "web");
		ice.altaEvento("Evento", "desc", "img", LocalDate.now(), "sigla", new String[]{"cat"});
		LocalDate fecha = LocalDate.now();
		ice.altaEdicionEvento("Evento", "nickname", "edicion765", "sigla", "pais", "ciudad", fecha, fecha, fecha, "", "");
		Edicion ed = me.getEdicion("edicion765");
		assertNotNull(ed, "La edición 'edicion' debe existir para el test.");
		assertAll("ed",
				() -> assertEquals("edicion765", ed.getNombre()),
				() -> assertEquals("nickname", ed.getOrganizador().getNickname()),
				() -> assertEquals("sigla", ed.getSigla()),
				() -> assertEquals("pais", ed.getPais()),
				() -> assertEquals("ciudad", ed.getCiudad()),
				() -> assertEquals(fecha, ed.getFechaAlta()),
				() -> assertEquals(fecha, ed.getFechaFin()),
				() -> assertEquals(fecha, ed.getFechaIni())
				);
	}

	@Test
	public void altaEdicionIncorrecto() throws Exception {
	    icu.altaOrganizador("org", "Organizador", "miseventos@mail.com", "img", "pass", "desc", "web");

	    ice.altaEvento("Conferencia", "desc", "img", LocalDate.now(), "sigla", new String[]{"cat"});

	    LocalDate fecha = LocalDate.now();

	    // Primero se crea la edición correctamente
	    ice.altaEdicionEvento("Conferencia", "org", "edicion", "sigla", "pais", "ciudad", fecha, fecha, fecha, "", "");

	    // Crear la misma edición otra vez debe fallar.
	    assertThrows(EdicionYaExistente.class, () -> {
	        ice.altaEdicionEvento("Conferencia", "org", "edicion", "sigla", "pais", "ciudad", fecha, fecha, fecha, "", "");
	    });
	}

	
	@Test
	public void altaTipoRegistroCorrecto() throws NombreTipoRegYaExistente, EventoYaExistente {
		ice.altaTipoRegistro("Montevideo Rock 2025", "tipo", "desc", 10, 10);
		TipoRegistro tr = ice.getTipoRegistro("Montevideo Rock", "Montevideo Rock 2025", "tipo");
		
		assertAll("tr",
				() -> assertEquals("tipo", tr.getNombre()),
				() -> assertEquals("desc", tr.getDesc()),
				() -> assertEquals("Montevideo Rock 2025", tr.getEdicion().getNombre()),
				() -> assertEquals(10, tr.getCosto()),
				() -> assertEquals(10, tr.getCupos()),
				() -> assertEquals(0, tr.getVendidos())
				);
	}
	@Test
	public void altaTipoRegistroIncorrecto() throws NombreTipoRegYaExistente {
		ice.altaTipoRegistro("Montevideo Rock 2025", "tipo2", "desc", 10, 10);
		assertThrows(NombreTipoRegYaExistente.class, () -> {
			ice.altaTipoRegistro("Montevideo Rock 2025", "tipo2", "desc", 10, 10);
		});
	}
	
	@Test
	public void listarEventosTamanoCorrecto() {
		Evento[] eventosManejador = me.getEventos();
		List<DTEvento> eventosListar = ice.listarEventos();
		assertEquals(eventosManejador.length ,eventosListar.size() );
		
	}

	
	@Test
	public void listarEdiciones() {
		Evento[] eventos = me.getEventos();
		assertNotNull(eventos, "No hay eventos cargados en el manejador");
		for(int i = 0; i < eventos.length; i++) {
			for(DTEdicion edi: ice.listarEdicionesEvento(eventos[i].getNombre())) {
				edi.setOrganizador("miseventos");
				edi.setFin(LocalDate.now());
				assertAll("ev",
						() -> assertTrue(me.existeEdicion(edi.getNombre())),
						() -> assertNotNull(edi.getOrganizador()),
						() -> assertNotNull(edi.getFin()),
						() -> assertNotNull(edi.getEstado())					
						);
				
			}	
		}
	};
	
	@Test
	public void categoriaRepetidaIncorrecto() {
		String[] categorias = ice.getCategorias();
		for(int i = 0; i<categorias.length; i++) {
			assertFalse(ice.altaCategoria(categorias[i]));
		}
	}
	
	@Test
	public void listarOrganizadoresCorrecto() throws UsuarioNoExisteExcepcion {
		List<DTUsuario> ListaOrg = ice.listarOrganizadores();
		assertNotNull(ListaOrg);
	}
	
	@Test
	public void listarEventosCategoriasCorrecto() {
		String[] categorias = ice.getCategorias();
		for(int i = 0; i<categorias.length; i++) {
			List<DTEvento> eventosCat = ice.listarEventosCategorias(categorias[i]);
			assertNotNull(eventosCat);
			for(DTEvento ev: eventosCat) {
				assertTrue(me.existeEvento(ev.getNombre()));
				boolean tieneCat = false;
				for(Categoria c: me.getEvento(ev.getNombre()).getCategorias()) {
					if(c.getNombre().equals(categorias[i])) {
						tieneCat = true;
					}
				}
				assertTrue(tieneCat);
			}
		}
	}

	@Test
	public void detalles() throws Exception {
		assertNotNull(ice.detalleEvento("Montevideo Rock"));
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025"));
		assertTrue(ice.nombreEventoValido("Montevideo Rock"));
		assertNotNull(ice.toDTDetalleTipoRegistro("General", "Montevideo Rock 2025"));
		assertNotNull(ice.listarSolIngresadaEvento("Expointer Uruguay"));
	}


	@Test
	public void detallesEdicion() throws Exception {		
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getNombre());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getSigla());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getPais());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getCiudad());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaAlta());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaIni());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaFin());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getEstado());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getOrganizador());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getTiposRegistro());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getRegistros());
		assertNotNull(ice.detalleEdicionEvento("Montevideo Rock 2025").getPatrocinios());
		
		assertNotNull(ice.detalleEvento("Montevideo Rock").getSigla());
		assertNotNull(ice.detalleEvento("Montevideo Rock").getFechaAlta());
		assertNotNull(ice.detalleEvento("Montevideo Rock").getCategorias());
		assertNotNull(ice.detalleEvento("Montevideo Rock").getEdicionesAprobadas());
		assertNotNull(ice.detalleEvento("Montevideo Rock").getEdicionesTodas());
		
		
	}
	
	@Test
	public void eventoNoFinalizadoCorrecto() throws EventoYaExistente {
		ice.altaEvento("nombre", "desc", "img", LocalDate.now(), "sigla", new String[]{"cat"});
		List<DTEvento> eventos = ice.listarEventosNoFinalizados();
		assertNotNull(eventos);
	}
	
	@Test
	public void getCategoriasNoVacias() {
		ice.altaCategoria("categ1");
		ice.altaCategoria("categ2");
		String[] cats = ice.getCategorias();
		assertNotNull(cats);
	}
	
	@Test
	public void  DTDetalleEdicion() throws Exception {
		 DTDetalleEdicion Detalle = new DTDetalleEdicion();
		Detalle.setPais(ice.detalleEdicionEvento("Montevideo Rock 2025").getPais());
		Detalle.setEvento(ice.detalleEdicionEvento("Montevideo Rock 2025").getEvento());
		Detalle.setNombre(ice.detalleEdicionEvento("Montevideo Rock 2025").getNombre());
		Detalle.setSigla(ice.detalleEdicionEvento("Montevideo Rock 2025").getSigla());
		
		Detalle.setCiudad(ice.detalleEdicionEvento("Montevideo Rock 2025").getCiudad());
		Detalle.setFechaAlta(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaAlta());
		Detalle.setFechaIni(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaIni());
		Detalle.setFechaFin(ice.detalleEdicionEvento("Montevideo Rock 2025").getFechaFin());
		Detalle.setEstado(ice.detalleEdicionEvento("Montevideo Rock 2025").getEstado());
	
		Detalle.setOrganizador(ice.detalleEdicionEvento("Montevideo Rock 2025").getOrganizador());
		Detalle.setTiposRegistro(ice.detalleEdicionEvento("Montevideo Rock 2025").getTiposRegistro());
		Detalle.setRegistros(ice.detalleEdicionEvento("Montevideo Rock 2025").getRegistros());
		Detalle.setPatrocinios(ice.detalleEdicionEvento("Montevideo Rock 2025").getPatrocinios());

		
		
	}
	
	@Test
	public void  DTDetalleEvento() throws Exception {
		DTDetalleEvento Detalle = new DTDetalleEvento();
		Detalle.setDescripcion(ice.detalleEvento("Montevideo Rock").getDescripcion());
		Detalle.setNombre(ice.detalleEvento("Montevideo Rock").getNombre());
		Detalle.setSigla(ice.detalleEvento("Montevideo Rock").getSigla());
		
		Detalle.setCategorias(ice.detalleEvento("Montevideo Rock").getCategorias());
		Detalle.setFechaAlta(ice.detalleEvento("Montevideo Rock").getFechaAlta());
		Detalle.setEdicionesAprobadas(ice.detalleEvento("Montevideo Rock").getEdicionesAprobadas());
		Detalle.setEdicionesTodas(ice.detalleEvento("Montevideo Rock").getEdicionesTodas());
		Detalle.setImagen(ice.detalleEvento("Montevideo Rock").getImagen());
	
		Detalle.getNombre();
		Detalle.getDescripcion();
		Detalle.getImagen();		
		Detalle.setFinalizado(false);
		Detalle.getFinalizado();
		
		
	}
	
	@Test
	public void  DTEvento() throws Exception {
		DTEvento Evento = new DTEvento();
		Evento.setDescripcion(ice.detalleEvento("Montevideo Rock").getDescripcion());
		Evento.setNombre(ice.detalleEvento("Montevideo Rock").getNombre());

		Evento.setFechaAlta(ice.detalleEvento("Montevideo Rock").getFechaAlta());

		Evento.setImagen(ice.detalleEvento("Montevideo Rock").getImagen());
	
		Evento.getNombre();
		Evento.getDescripcion();
		Evento.getImagen();		
		Evento.toString();
		Evento.getFechaAlta();	
		Evento.setVisitas(6);
		Evento.getVisitas();
		
		
	}
	
}