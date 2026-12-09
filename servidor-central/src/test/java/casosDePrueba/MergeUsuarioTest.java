package casosDePrueba;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


import excepciones.AsistenteYaRegistrado;
import excepciones.CodigoInvalido;
import excepciones.DatosVacios;
import excepciones.EdicionYaExistente;
import excepciones.EmailYNicknameYaExistentes;
import excepciones.EmailYaExistente;
import excepciones.EventoYaExistente;
import excepciones.NicknameYaExistente;
import excepciones.NoMasCupos;
import excepciones.NoMasCuposPatrocinio;
import excepciones.NombreInstitucionYaExistente;
import excepciones.NombreTipoRegYaExistente;
import excepciones.PatrocinioYaExistente;
import excepciones.RegistrosSuperan20;
import excepciones.UsuarioNoExisteExcepcion;
import servidorcentral.Asistente;
import servidorcentral.CargaDatos;
import types.DTAsistente;
import types.DTDetalleEvento;
import types.DTDetalleUsuario;
import types.DTEvento;
import types.DTInstitucion;
import types.DTOrganizador;
import types.DTRegistro;
import types.DTTipoRegistro;
import types.DTUsuario;
import servidorcentral.IControladorUsuario;
import servidorcentral.Institucion;
import servidorcentral.ManejadorUsuario;
import servidorcentral.Organizador;
import servidorcentral.Factory;

class MergeUsuarioTest {
	
	
	 @BeforeAll public static void cargarDatos() throws Exception { 
		 CargaDatos cd = new CargaDatos(); cd.cargar(); }
	 
	
	private IControladorUsuario icu = Factory.getInstance().getIControladorUsuario();
	private ManejadorUsuario mu = ManejadorUsuario.getInstance();
	
	
	@Test
	public void AltaAsistenteCorrecto() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
	        LocalDate fecha = LocalDate.of(1990, 1, 1);
	        icu.altaAsistente("user1", "Ana", "ana@mail.com", "", "1234", "Perez", fecha, "");

	        Asistente a = mu.getAsistente("user1");
	        assertNotNull(a, "El asistente 'user1' debe existir para el test.");
	        assertAll("a",
	            () -> assertEquals("user1", a.getNickname()),
	            () -> assertEquals("Ana", a.getNombre()),
	            () -> assertEquals("Perez", a.getApellido()),
	            () -> assertEquals("ana@mail.com", a.getEmail()),
	            () -> assertEquals(fecha, a.getNacimiento())
	        );
	    }
	
	@Test
	public void AltaOrganizadorCorrecto() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
	    icu.altaOrganizador("org1", "org", "contacto@org.com", "imagen", "1234",  "Empresa", "https://org.com");
	    Organizador o = mu.getOrganizador("org1");

	    assertAll("Organizador",
	        () -> assertEquals("org1", o.getNickname()),
	        () -> assertEquals("org", o.getNombre()),
	        () -> assertEquals("contacto@org.com", o.getEmail()),
	        () -> assertEquals("Empresa", o.getDescripcion()),
	        () -> assertEquals("https://org.com", o.getLink())
	    );
	}
	
	@Test
    public void ModificarAsistente() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
        LocalDate fechaOriginal = LocalDate.of(1995, 5, 5);
        icu.altaAsistente("user2", "Luis", "luis@mail.com", "imagen", "1234",  "Perez", fechaOriginal, "");

        LocalDate fechaMod = LocalDate.of(1995, 6, 6);
        icu.modificarAsistente("user2", "LuisMod", "PerezMod", fechaMod, "1234");

        Asistente a = mu.getAsistente("user2");
        assertAll("a",
            () -> assertEquals("LuisMod", a.getNombre()),
            () -> assertEquals("PerezMod", a.getApellido()),
            () -> assertEquals(fechaMod, a.getNacimiento()),
            () -> assertEquals("luis@mail.com", a.getEmail()),
            () -> assertEquals("user2", a.getNickname())        
        );
    }

	@Test
	public void ModificarOrganizador() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
	    icu.altaOrganizador("org2", "Org", "org2@mail.com", "", "1234", "Descripcion", "link.com");

	    icu.modificarOrganizador("org2", "OrgMod", "DescripcionMod", "linkMod.com", "1234");

	    Organizador o = mu.getOrganizador("org2");

	    assertAll("Organizador",
	        () -> assertEquals("org2", o.getNickname()),
	        () -> assertEquals("OrgMod", o.getNombre()),
	        () -> assertEquals("DescripcionMod", o.getDescripcion()),
	        () -> assertEquals("linkMod.com", o.getLink()),
	        () -> assertEquals("org2@mail.com", o.getEmail()) 
	    );
	}

	@Test
    public void AltaOrganizadorIncorrecto() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios{
        
        icu.altaOrganizador("orgX", "OrganizadorX", "orgX@mail.com", "", "1234", "DescX",  "linkX.com");

        // Mismo nickname 
        assertThrows(NicknameYaExistente.class, () -> {
            icu.altaOrganizador("orgX", "OtroOrg", "otro@mail.com", "", "1234", "DescNuevo", "linkNuevo.com");
        });

        // Mismo email 
        assertThrows(EmailYaExistente.class, () -> {
            icu.altaOrganizador("orgNuevo", "OtroOrg", "orgX@mail.com", "", "1234", "DescNuevo", "linkNuevo.com");
        });

        // Mismo nickname y email
        assertThrows(EmailYNicknameYaExistentes.class, () -> {
            icu.altaOrganizador("orgX", "OtroOrg", "orgX@mail.com", "", "1234", "DescNuevo", "linkNuevo.com");
        });
    }

	@Test
    public void AltaAsistenteIncorrecto() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios{
        
		LocalDate fecha = LocalDate.of(1995, 5, 5);

       
		icu.altaAsistente("userA1", "Martina", "martina123@mail.com", "", "1234", "Rojas", fecha, "");

		// Mismo nickname
		assertThrows(NicknameYaExistente.class, () -> {
		    icu.altaAsistente("userA1", "MartinaNueva", "nuevo@mail.com", "", "1234", "RojasNueva", fecha, "");
		});

		// Mismo email 
		assertThrows(EmailYaExistente.class, () -> {
		    icu.altaAsistente("userA2", "MartinaNueva", "martina123@mail.com", "", "1234", "RojasNueva", fecha, "");
		});

		// Mismo nickname y email
		assertThrows(EmailYNicknameYaExistentes.class, () -> {
		    icu.altaAsistente("userA1", "MartinaNueva", "martina123@mail.com", "", "1234", "RojasNueva", fecha, "");
		});
    }

	@Test
	public void AltaRegistroCorrecto() throws Exception {
	    LocalDate fechaNacimiento = LocalDate.of(1999, 5, 15);
	    icu.altaAsistente("nuevoAsis", "Lucas", "lucas@mail.com", "", "1234", "Gomez", fechaNacimiento, "");

	    LocalDate fechaRegistro = LocalDate.now();

	    String nombreEvento = "Maratón de Montevideo";
	    String nombreEdicion = "Maratón de Montevideo 2022";
	    String nombreTipoRegistro = "Corredor 10K";

	    icu.altaRegistro(nombreEvento, nombreEdicion, nombreTipoRegistro, "nuevoAsis", fechaRegistro, "");
	}

	
	@Test
	public void AltaRegistroIncorrectoYaRegistrado() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios, AsistenteYaRegistrado, NoMasCupos, CodigoInvalido, NoMasCuposPatrocinio {
	    LocalDate fechaNacimiento = LocalDate.of(2000, 3, 20);
	    icu.altaAsistente("userDup", "Carlos", "carlos@mail.com", "", "1234", "Perez", fechaNacimiento, "");

	    LocalDate fechaReg = LocalDate.now();
	    String evento = "Montevideo Rock";
	    String edicion = "Montevideo Rock 2025";
	    String tipoReg = "General";

	    icu.altaRegistro(evento, edicion, tipoReg, "userDup", fechaReg, "");

	    assertThrows(AsistenteYaRegistrado.class, () -> {
	        icu.altaRegistro(evento, edicion, tipoReg, "userDup", fechaReg, "");
	    });
	}

	
	@Test
	public void AltaRegistroIncorrectoNoMasCupos() throws Exception {
	    LocalDate fechaNacimiento = LocalDate.of(2000, 3, 20);
	    icu.altaAsistente("userCupos1", "Mariana", "mariana1@mail.com", "", "1234", "Lopez", fechaNacimiento, "");
	    
	    String evento = "Conferencia de Tecnología";
	    String edicion = "Web Summit 2026";
	    String tipoReg = "Estudiante";
	    LocalDate fechaReg = LocalDate.now();

	    assertThrows(NoMasCupos.class, () -> {
	        icu.altaRegistro(evento, edicion, tipoReg, "userCupos1", fechaReg, "");
	    });
	}
	
	@Test
	    public void testListarAsistentes() {
		 	List<DTAsistente> asistentes = icu.listarAsistentes();

	        assertNotNull(asistentes);
	        assertFalse(asistentes.isEmpty());

	        DTAsistente asis = asistentes.get(0);
	        asis.setApellido("gonzalez");
	        asis.setFechaNac(LocalDate.of(1998, 4, 12));
	        asis.setRegistros(null);
	        asis.setInstitucion(null);
	        assertAll("Asistente",
	            () -> assertNotNull(asis.getNickname()),
	            () -> assertNotNull(asis.getNombre()),
	            () -> assertNotNull(asis.getEmail()),
	            () -> assertNotNull(asis.getApellido()),
	            () -> assertNotNull(asis.getFechaNac()),
	            () -> assertNull(asis.getRegistros())
	        );
	    }
	 @Test
	    public void testListarUsuarios() {
	        List<DTUsuario> usuarios = icu.listarUsuarios();

	        assertNotNull(usuarios);
	        assertFalse(usuarios.isEmpty());

	        DTUsuario u = usuarios.get(0);
	        assertAll("Usuario",
	            () -> assertNotNull(u.getNickname()),
	            () -> assertNotNull(u.getNombre())
	        );
	    }
	 
	 @Test
	    public void testListarTiposRegistroEdicion() {
	        String nombreEdicion = "Web Summit 2026";
	        List<DTTipoRegistro> tipos = icu.listarTipoRegistroEdicion(nombreEdicion);

	        assertNotNull(tipos);
	        assertFalse(tipos.isEmpty());

	        DTTipoRegistro tr = tipos.get(0);
	        assertAll("Tipo de registro",
	            () -> assertNotNull(tr.getNombre()),
	            () -> assertNotNull(tr.getDesc()),
	            () -> assertNotNull(tr.getCupos()),
	            () -> assertNotNull(tr.getCosto()),
	            () -> assertNotNull(tr.getEdicion())            
	 
	        );
	    }
	 
	 @Test
	 public void testListarRegistrosUsuario() throws Exception {
	     LocalDate fechaNacimiento = LocalDate.of(1998, 4, 12);
	     icu.altaAsistente("nickReg", "Juan", "juan@mail.com", "", "1234", "Lopez", fechaNacimiento, "");

	     LocalDate fechaRegistro = LocalDate.now();
	     icu.altaRegistro("Montevideo Comics", "Montevideo Comics 2024", "Cosplayer", "nickReg", fechaRegistro, "");

	     List<DTRegistro> registros = icu.listarRegistrosUsuario("nickReg");
	     assertFalse(registros.isEmpty());
	 }

	 
	 @Test
	    public void testObtenerDTOrganizadorExistente() {
	     
	        Organizador org = new Organizador("orgNick", "Carlos", "carlos@mail.com", "imagen", "1234","ggg", "www.link.com");
	        mu.agregarOrganizador(org);

	       
	        DTOrganizador dto = icu.obtenerDTOrganizador("orgNick");

	        assertNotNull(dto, "El DTO no debe ser null");
	        assertAll("DTO Organizador",
	            () -> assertEquals("orgNick", dto.getNickname()),
	            () -> assertEquals("Carlos", dto.getNombre()),
	            () -> assertEquals("ggg", dto.getDescripcion()),
	            () -> assertNotNull(dto.getLink()),
	            () -> assertNotNull(dto.getEdicionesAprobadas()),
	            () -> assertNotNull(dto.getEdicionesTodas())
	            
	        );
	    }
	 
	 @Test
	    public void testMostrarUsuarioOrganizador() {
	        Organizador org = new Organizador("orgNick2", "Carlos2", "carlos2@mail.com", "imagen", "1234","ggg2", "");
	        mu.agregarOrganizador(org);

	        DTDetalleUsuario dto = icu.mostrarUsuario("orgNick2");

	        assertNotNull(dto);
	        assertTrue(dto instanceof DTOrganizador);
	        DTOrganizador dtoOrg = (DTOrganizador) dto;

	        assertAll("DTO Organizador",
	            () -> assertEquals("orgNick2", dtoOrg.getNickname()),
	            () -> assertEquals("Carlos2", dtoOrg.getNombre())
	        );
	    }
	 
	 @Test
	 public void testMostrarUsuarioAsistente() {
	     LocalDate fecha = LocalDate.of(1998, 3, 25);
	     Asistente asi = new Asistente("asiNick", "Lucia", "lu@mail.com", "imagen", "1234", "Martinez", fecha, null);
	     mu.agregarAsistente(asi);

	    
	     DTDetalleUsuario dto = icu.mostrarUsuario("asiNick");
	     DTAsistente dtas = icu.obtenerDTAsistente("asiNick");

	     assertNotNull(dto);
	     assertTrue(dto instanceof DTAsistente);
	     DTAsistente dtoAsi = (DTAsistente) dto;

	  
	     assertFalse(icu.esOrganizador("asiNick"));

	     assertAll("DTO Asistente",
	         () -> assertEquals("asiNick", dtoAsi.getNickname()),
	         () -> assertEquals("Lucia", dtoAsi.getNombre()),
	         () -> assertEquals("Martinez", dtoAsi.getApellido()),
	         () -> assertEquals("lu@mail.com", dtoAsi.getEmail()),
	         () -> assertEquals(fecha, dtoAsi.getFechaNac()),
	         () -> assertNotNull(dtoAsi.toString())
	     );
	 }
	 
	 @Test
	 public void testRegistro() {
		 Asistente asis = mu.getAsistente("sofirod");
		 assertNotNull(asis.getRegistro("Montevideo Rock 2025"));
		 assertFalse(icu.listarRegistrosUsuario("sofirod").isEmpty());

		 
	 }
	 
	 @Test
	 public void testgetconemail() {
		 Asistente a= mu.getAsistenteMail("atorres@gmail.com");
		 Organizador o= mu.getOrganizadorMail("contacto@miseventos.com");
		 Institucion i= a.getInstitucion();
		 a.setInstitucion(i);
		 assertNotNull(a.getInstitucion()); 
		 assertNotNull(a);
		 assertNotNull(a.toDTDetalle().getInstitucion());
		 assertNotNull(a.toDTDetalle().getInstitucion().toString());
		 assertNotNull(o);
		 
	 }
	 
	 @Test
	 public void testregistro2()throws Exception {
		 icu.altaAsistente("asii1234", "asi1234", "asi1234@mail.com", "", "1234", "Martinez", LocalDate.of(1998, 3, 25), "");
		 icu.altaRegistro("Montevideo Rock" , "Montevideo Rock 2025", "General", "asii1234", LocalDate.of(2024, 3, 3), "");
		 DTRegistro reg = icu.registroAsistente("asii1234", "Montevideo Rock 2025");	
		 assertNotNull(icu.mostrarUsuario("asii1234"));
		 assertNotNull(reg);
		 assertNotNull(icu.getDTRegistroTipo("asii1234","General"));
		 assertNotNull(icu.validar("asii1234", "1234"));
		 assertNotNull(reg.getAsistente());
		 assertNotNull(reg.getFecha());
		 assertNotNull(reg.getTipo());
		 assertNotNull(reg.getCosto());
		 assertNotNull(reg.getEdicion());
		 assertNotNull(reg.toString());
		 assertNotNull(icu.getDTRegistroTipo("asii1234", "General").getAsistente());
		 assertNotNull(icu.getDTRegistroTipo("asii1234", "General").getFecha());
		 assertNotNull(icu.getDTRegistroTipo("asii1234", "General").getTipo());
		 assertNotNull(icu.getDTRegistroTipo("asii1234", "General").getCosto());

		 
	 }
	 
	 @Test
	 public void testregistro3()throws Exception {
		 icu.altaOrganizador("orgg1234", "org", "contacto@orgg1234.com", "", "1234",  "Empresa", "https://org.com");
		 assertNotNull(icu.mostrarUsuario("orgg1234"));
		 assertNotNull(icu.validar("contacto@orgg1234.com", "1234"));
	 }
	 
	 @Test
	 public void organizadorVacio()throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, DatosVacios {
		 assertThrows(DatosVacios.class, () ->{
		 icu.altaOrganizador("", "org", "crdgd@orgg1234.com", "", "1234",  "Empresa", "https://org.com");
		 });
		 assertThrows(DatosVacios.class, () ->{
			 icu.altaOrganizador("rgregre", "", "crdgd2@orgg1234.com", "", "1234",  "Empresa", "https://org.com");
			 });
		 assertThrows(DatosVacios.class, () ->{
			 icu.altaOrganizador("gregerhy", "gdrge", "", "", "1234",  "Empresa", "https://org.com");
			 });
		 assertThrows(DatosVacios.class, () ->{
			 icu.altaOrganizador("gregegtrhy", "gdrhtge", "crdgd3@orgg1234.com", "", "1234",  "", "https://org.com");
			 });
		 assertThrows(DatosVacios.class, () ->{
			 icu.altaAsistente("", "asi1234", "asi1trtr234@mail.com", "", "1234", "Martinez", LocalDate.of(1998, 3, 25), "");
			 });
	
	 }
	 
	 @Test
	    public void testListar()throws Exception {
	        assertNotNull(icu.listarEventos());
	        assertFalse(icu.listarEventos().isEmpty());
	        assertNotNull(icu.listarEdicionesEvento("Montevideo Rock"));
	        assertFalse(icu.listarEdicionesEvento("Montevideo Rock").isEmpty());
	        assertNotNull(icu.listarInstituciones());
	        assertFalse(icu.listarInstituciones().isEmpty());
	        
	        assertNotNull(icu.listarUsuarios());
	        assertFalse(icu.listarUsuarios().isEmpty());
	    
	        assertNotNull(icu.getUsuarios());
	        assertTrue(icu.getUsuarios().length > 0);
	        
	        assertNotNull(icu.listarTipoRegistroEdicion("Montevideo Rock 2025"));
	        assertFalse(icu.listarTipoRegistroEdicion("Montevideo Rock 2025").isEmpty());
	        
	        assertNotNull(icu.listarRegistrosUsuario("sofirod"));
	        assertFalse(icu.listarRegistrosUsuario("sofirod").isEmpty());
	        
	        
	        
	    }
	 
	 @Test
		public void  DTUsuario() throws Exception {
		 DTUsuario Usuario = new DTUsuario();
		 Usuario.setNickname("lelo27");
		 Usuario.setNombre(icu.getUsuario("atorres").getNombre());
		 Usuario.setImagen(icu.getUsuario("atorres").getImagen());
		
		 Usuario.getNombre();
		 Usuario.getImagen();		
		 Usuario.toString();
			
		}
	 
	 @Test
		public void  DTDetalleUsuario() throws Exception {
		 DTDetalleUsuario Usuario = new DTDetalleUsuario();
		 Usuario.setNickname("lelo247");
		 Usuario.setNombre(icu.getUsuario("atorres").getNombre());
		 Usuario.setImagen(icu.getUsuario("atorres").getImagen());
			
		 Usuario.setEmail("lelo@gmail.com");
		 Usuario.setSeguidores(icu.getUsuario("atorres").getSeguidores());
		 Usuario.setSeguidos(icu.getUsuario("atorres").getSeguidos());
		 Usuario.setImagen(icu.getUsuario("atorres").getImagen());
		
		 Usuario.getNombre();
		 Usuario.getImagen();		
						
		}
}
