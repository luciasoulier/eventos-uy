package casosDePrueba;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excepciones.*;
import servidorcentral.*;
import types.*;

public class MergeControladorInstitucionTest {
	
	private IControladorInstitucion ici = Factory.getInstance().getIControladorInstitucion();
	private IControladorUsuario icu = Factory.getInstance().getIControladorUsuario();
	private IControladorEvento ice = Factory.getInstance().getIControladorEvento();
	private ManejadorInstitucion mi = ManejadorInstitucion.getInstance();
	
	
	@Test
	public void altaInstitucionCorrecto() throws NombreInstitucionYaExistente {
		String nombre = "nombre1";
		String desc = "desc";
		String web = "web";
		String img ="imagen1";
		ici.altaInstitucion(nombre, desc, web, img);
		Institucion i = mi.getInstitucion(nombre);
		assertNotNull(i, "La institución 'nombre1' debe existir para el test.");
		assertAll("i",
				() -> assertEquals(nombre, i.getNombre()),
				() -> assertEquals(desc, i.getDesc()),
				() -> assertEquals(web, i.getWeb())
				);
	}
	
	@Test
	public void altaInstitucionIncorrecto() throws NombreInstitucionYaExistente {
		String nombre = "nombre";
		String desc = "desc";
		String web = "web";
		String img ="imagen1";
		ici.altaInstitucion(nombre, desc, web, img);
		assertThrows(NombreInstitucionYaExistente.class, () -> {
			ici.altaInstitucion(nombre, desc, web, img);
		});
	}
	
	
	@Test
	public void altaPatrocinioCorrecto() throws EdicionYaExistente, NombreTipoRegYaExistente, NombreInstitucionYaExistente,
	        PatrocinioYaExistente, RegistrosSuperan20, EventoYaExistente, EmailYNicknameYaExistentes,
	        NicknameYaExistente, EmailYaExistente, DatosVacios {

	    ice.altaEvento("Even", "desc", "img", LocalDate.now(), "sigla", new String[]{"cat"});
	    List<DTEvento> evs = ici.listarEventos();
	    for (DTEvento e : evs) {
	        assertNotNull(e.getNombre());
	        assertNotNull(e.getDescripcion());
	    }

	    icu.altaOrganizador("nicknameO", "nickOrg", "lalala@miseventos.com", "img", "contra", "descrip", "web");

	    ice.altaEdicionEvento("Even", "nicknameO", "edicion898", "siglaEd", "pais", "ciudad", LocalDate.of(2025, 12, 12), LocalDate.of(2025, 12, 15), LocalDate.of(2025, 8, 21), "", "");

	    List<DTEdicion> edis = ici.listarEdicionesEvento("Even");
	    for (DTEdicion ed : edis) {
	        assertNotNull(ed.getNombre());
	        assertNotNull(ed.getCiudad());
	        assertNotNull(ed.getFechaAlta());
	    }

	    
	    ice.altaTipoRegistro("edicion898", "Estudiante", "desc", 100, 100);

	    List<DTTipoRegistro> tipoRegs = ici.listarTiposRegistroEdicion("edicion898");
	    for (DTTipoRegistro tr : tipoRegs) {
	        assertNotNull(tr.getNombre());
	        assertNotNull(tr.getEdicion());
	        assertNotNull(tr.getCosto());
	        assertNotNull(tr.getCupos());
	        assertNotNull(tr.getDesc());
	    }

	    ici.altaInstitucion("in", "desc", "web", "img");

	    List<DTInstitucion> insts = ici.listarInstituciones();
	    for (DTInstitucion inst : insts) {
	        assertNotNull(inst.getNombre());
	        assertNotNull(inst.getDescripcion());
	        assertNotNull(inst.getWeb());
	    }

	    String nombreEdicion = "edicion898";
	    String nombreInstitucion = "in";
	    NivelPatrocinio nivel = NivelPatrocinio.ORO;
	    float monto = 20000;
	    String nombreTipoRegistro = "Estudiante";
	    int cant = 4;
	    String codigo = "TECHANTEL";

	    ici.altaPatrocinio(nombreEdicion, nombreInstitucion, nivel, monto, nombreTipoRegistro, cant, codigo, LocalDate.now());

	    Institucion i = mi.getInstitucion(nombreInstitucion);
	    Patrocinio p = i.getPatrocinioEdicion(nombreEdicion);

	    assertAll("p",
	            () -> assertEquals(nombreEdicion, p.getTipoRegistro().getEdicion().getNombre()),
	            () -> assertEquals(nombreInstitucion, p.getInstitucion().getNombre()),
	            () -> assertEquals(nivel, p.getNivel()),
	            () -> assertEquals(monto, p.getMonto()),
	            () -> assertEquals(nombreTipoRegistro, p.getTipoRegistro().getNombre()),
	            () -> assertEquals(cant, p.getCant()),
	            () -> assertEquals(codigo, p.getCodigo())
	    );

	    assertNotNull(p.toDT().toString());
	    assertNotNull(ici.consultaPatrocinio(nombreEdicion, codigo).toString());
	    assertNotNull(ici.consultaPatrocinio(nombreEdicion, codigo).getFecha());
	    assertNotNull(ici.consultaPatrocinio(nombreEdicion, codigo).getInstitucion());
	}

	@Test
	public void altaPatrocinioIncorrecto() throws PatrocinioYaExistente, RegistrosSuperan20 {
		// Chequeo que cuando liste los eventos no haya ningún atributo vacío.
		List<DTEvento> evs = ici.listarEventos();
		for (int i = 0; i < evs.size(); i++) {
			assertNotNull(evs.get(i).getNombre());
			assertNotNull(evs.get(i).getDescripcion());
		}
		// Chequeo que cuando liste las ediciones no haya ningún atributo vacío.
		List<DTEdicion> edis = ici.listarEdicionesEvento("Expointer Uruguay");
		for (int i = 0; i < edis.size(); i++) {
			assertNotNull(edis.get(i).getNombre());
			assertNotNull(edis.get(i).getCiudad());
			assertNotNull(edis.get(i).getFechaAlta());
		}
		// Chequeo que cuando liste los tipos de registro no haya ningún atributo vacío.
		List<DTTipoRegistro> tipoRegs = ici.listarTiposRegistroEdicion("Expointer Uruguay 2025");
		for (int i = 0; i < tipoRegs.size(); i++) {
			assertNotNull(tipoRegs.get(i).getNombre());
			assertNotNull(tipoRegs.get(i).getEdicion());
			assertNotNull(tipoRegs.get(i).getCosto());
			assertNotNull(tipoRegs.get(i).getCupos());
			assertNotNull(tipoRegs.get(i).getDesc());
		}
				
		// Chequeo que cuando liste las instituciones no haya ningún atributo vacío.
		List<DTInstitucion> insts = ici.listarInstituciones();
		for (int i = 0; i < insts.size(); i++) {
			assertNotNull(insts.get(i).getNombre());
			assertNotNull(insts.get(i).getDescripcion());
			assertNotNull(insts.get(i).getWeb());
		}
		
		// Intento crear un patrocinio repetido y exceder el 20% de monto disponible.
		String nombreEdicion = "Expointer Uruguay 2025";
		String nombreEdicion2 = "Montevideo Comics 2024";
		String nombreInstitucion = "Universidad Católica del Uruguay";
		NivelPatrocinio nivel = NivelPatrocinio.BRONCE;
		float monto = 200;
		String nombreTipoRegistro = "General";
		int cant = 4;
		String codigo = "EXPUCU";
		assertThrows(PatrocinioYaExistente.class, () -> {
			ici.altaPatrocinio(nombreEdicion, nombreInstitucion, nivel, monto, nombreTipoRegistro, cant, codigo, LocalDate.of(2025, 8, 21));
		});
		assertThrows(RegistrosSuperan20.class, () -> {
			ici.altaPatrocinio(nombreEdicion2, nombreInstitucion, nivel, monto, nombreTipoRegistro, 1000, codigo, LocalDate.of(2025, 8, 21));
		});
		
	}
		 
	
	
	@Test
	public void consultaPatrocinioCorrecto() {
		// Chequeo que cuando liste los eventos no haya ningún atributo vacío.
		
		List<DTEvento> evs = ici.listarEventos();
		for (int i = 0; i < evs.size(); i++) {
			assertNotNull(evs.get(i).getNombre());
			assertNotNull(evs.get(i).getDescripcion());
		}
		// Chequeo que cuando liste las ediciones no haya ningún atributo vacío.
		List<DTEdicion> edis = ici.listarEdicionesEvento("Maratón de Montevideo");
		for (int i = 0; i < edis.size(); i++) {
			assertNotNull(edis.get(i).getNombre());
			assertNotNull(edis.get(i).getCiudad());
			assertNotNull(edis.get(i).getFechaAlta());
		}
		// Chequeo que cuando liste los patrocinios no haya ningún atributo vacío.
		List<DTPatrocinio> patrs = ici.listarPatrociniosEdicion("Maratón de Montevideo 2025");
		for (int i = 0; i < patrs.size(); i++) {
			assertNotNull(patrs.get(i).getCodigo());
			assertNotNull(patrs.get(i).getInstitucion());
			assertNotNull(patrs.get(i).getMonto());
		}
		
		// Chequeo que los datos del patrocinio sean correctos.
		DTDetallePatrocinio dtp = ici.consultaPatrocinio("Tecnología Punta del Este 2026", "TECHUDELAR");
		Institucion i = mi.getInstitucion(dtp.getNombreInstitucion());
		Patrocinio p = i.getPatrocinioEdicion("Tecnología Punta del Este 2026");
		assertAll("p",
				() -> assertEquals("Tecnología Punta del Este 2026", p.getTipoRegistro().getEdicion().getNombre()),
				() -> assertEquals(dtp.getNombreInstitucion(), p.getInstitucion().getNombre()),
				() -> assertEquals(dtp.getNivel(), p.getNivel()),
				() -> assertEquals(dtp.getMonto(), p.getMonto()),
				() -> assertEquals(dtp.getNombreTipoRegistro(), p.getTipoRegistro().getNombre()),
				() -> assertEquals(dtp.getCantidad(), p.getCant()),
				() -> assertEquals(dtp.getCodigo(), p.getCodigo())
				);
	}
	 
	
}