package servidorcentral;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

public class CargaDatos {
	public CargaDatos() {
		super();
	}
	
	public void cargar() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, NombreTipoRegYaExistente, PatrocinioYaExistente, RegistrosSuperan20, DatosVacios, EdicionYaExistente, NombreInstitucionYaExistente, NoMasCupos, AsistenteYaRegistrado, EventoYaExistente, CodigoInvalido, NoMasCuposPatrocinio {
		ControladorUsuario contrUsu = new ControladorUsuario();
		IControladorEvento contrEv = Factory.getInstance().getIControladorEvento();
		ControladorInstitucion contrInst = new ControladorInstitucion();
		// Instituciones.
		contrInst.altaInstitucion("Facultad de Ingeniería", "Facultad de Ingeniería de la Universidad de la República", "https://www.fing.edu.uy", "");
		contrInst.altaInstitucion("ORT Uruguay", "Universidad privada enfocada en tecnología y gestión", "https://ort.edu.uy", "");
		contrInst.altaInstitucion("Universidad Católica del Uruguay", "Institución de educación superior privada", "https://ucu.edu.uy", "");
		contrInst.altaInstitucion("Antel", "Empresa estatal de telecomunicaciones", "https://antel.com.uy", "");
		contrInst.altaInstitucion("Agencia Nacional de Investigación e Innovación (ANII)", "Fomenta la investigación y la innovación en Uruguay", "https://anii.org.uy", "");
		// Asistentes.
		contrUsu.altaAsistente("atorres", "Ana", "atorres@gmail.com", "IMG-US01.jpg", "123.torres" , "Torres", LocalDate.of(1990, 5, 12), "Facultad de Ingeniería");
		contrUsu.altaAsistente("msilva", "Martin", "martin.silva@fing.edu.uy", "usuarioGral.jpg", "msilva2025" , "Silva", LocalDate.of(1987, 8, 21), "Facultad de Ingeniería");
		contrUsu.altaAsistente("sofirod", "Sofia", "srodriguez@outlook.com", "IMG-US03.jpeg", "srod.abc1", "Rodriguez", LocalDate.of(1995, 2, 3), "Universidad Católica del Uruguay	");
		contrUsu.altaAsistente("vale23", "Valentina", "valentina.costa@mail.com", "IMG-US07.jpeg", "valen11c", "Costa", LocalDate.of(1992, 12, 1), "");
		contrUsu.altaAsistente("luciag", "Lucía", "lucia.garcia@mail.com", "IMG-US08.jpeg", "garcia.22l" , "García", LocalDate.of(1993, 11, 9), "");
		contrUsu.altaAsistente("andrearod", "Andrea", "andrea.rod@mail.com", "IMG-US09.jpeg", "rod77and", "Rodríguez", LocalDate.of(2000, 6, 10), "Agencia Nacional de Investigación e Innovación (ANII)");
		contrUsu.altaAsistente("AnaG", "Ana", "ana.gomez@hotmail.com", "IMG-US12.png", "gomez88a", "Gómez", LocalDate.of(1998, 3, 15), "");
		contrUsu.altaAsistente("JaviL", "Javier", "javier.lopez@outlook.com", "IMG-US13.jpeg", "jl99lopez", "López", LocalDate.of(1995, 7, 22), "");
		contrUsu.altaAsistente("MariR", "María", "maria.rodriguez@gmail.com", "IMG-US14.jpeg", "maria55r", "Rodríguez", LocalDate.of(2000, 11, 10), "");
		contrUsu.altaAsistente("SofiM", "Sofía", "sofia.martinez@yahoo.com", "IMG-US15.jpeg", "smarti99z", "Martínez", LocalDate.of(1997, 2, 5), "");
		// Organizadores.

		contrUsu.altaOrganizador("miseventos", "MisEventos", "contacto@miseventos.com", "IMG-US04.jpeg", "22miseventos", "Empresa de organización de eventos.", "https://miseventos.com");
		contrUsu.altaOrganizador("techcorp", "Corporación Tecnológica", "info@techcorp.com", "usuarioGral.jpg", "tech25corp", "Empresa líder en tecnologías de la información.", "");
		contrUsu.altaOrganizador("imm", "Intendencia de Montevideo", "contacto@imm.gub.uy", "IMG-US06.png", "imm2025", "Gobierno departamental de Montevideo.", "https://montevideo.gub.uy");
		contrUsu.altaOrganizador("udelar", "Universidad de la República", "contacto@udelar.edu.uy", "usuarioGral.jpg", "25udelar", "Universidad pública de Uruguay.", "https://udelar.edu.uy");
		contrUsu.altaOrganizador("mec", "Ministerio de Educación y Cultura", "mec@mec.gub.uy", "IMG-US11.png", "mec2025ok", "Institución pública promotora de cultura.", "https://mec.gub.uy");
		// Seguidores.
		contrUsu.seguirUsuario("atorres", "sofirod");
		contrUsu.seguirUsuario("atorres", "imm");
		contrUsu.seguirUsuario("sofirod", "imm");
		contrUsu.seguirUsuario("sofirod", "atorres");
		contrUsu.seguirUsuario("udelar", "techcorp");
		contrUsu.seguirUsuario("udelar", "mec");
		contrUsu.seguirUsuario("techcorp", "sofirod");
		// Categorías.
		contrEv.altaCategoria("Tecnología");
		contrEv.altaCategoria("Innovación");
		contrEv.altaCategoria("Literatura");
		contrEv.altaCategoria("Cultura");
		contrEv.altaCategoria("Música");
		contrEv.altaCategoria("Deporte");
		contrEv.altaCategoria("Salud");
		contrEv.altaCategoria("Entretenimiento");
		contrEv.altaCategoria("Agro");
		contrEv.altaCategoria("Negocios");
		contrEv.altaCategoria("Moda");
		contrEv.altaCategoria("Investigación");
		// Eventos.
		contrEv.altaEvento("Conferencia de Tecnología", "Evento sobre innovación tecnológica", "registroGral.png", LocalDate.of(2025, 1, 10), "CONFTEC", new String[]{"Tecnología", "Innovación"});
		contrEv.setVisitasEvento("Conferencia de Tecnología", 2);
		contrEv.altaEvento("Feria del Libro", "Encuentro anual de literatura", "IMG-EV02.jpeg", LocalDate.of(2025, 2, 1), "FERLIB", new String[]{"Literatura", "Cultura"});
		contrEv.setVisitasEvento("Feria del Libro", 10);
		contrEv.altaEvento("Montevideo Rock", "Festival de rock con artistas nacionales e internacionales", "IMG-EV03.jpeg", LocalDate.of(2023, 3, 15), "MONROCK", new String[]{"Cultura", "Música"});
		contrEv.setVisitasEvento("Montevideo Rock", 25);
		contrEv.altaEvento("Maratón de Montevideo", "Competencia deportiva anual en la capital", "IMG-EV04.png", LocalDate.of(2022, 1, 1), "MARATON", new String[]{"Deporte", "Salud"});
		contrEv.setVisitasEvento("Maratón de Montevideo", 13);
		contrEv.altaEvento("Montevideo Comics", "Convención de historietas, cine y cultura geek", "IMG-EV05.png", LocalDate.of(2024, 4, 10), "COMICS", new String[]{"Cultura", "Entretenimiento"});
		contrEv.setVisitasEvento("Montevideo Comics", 5);
		contrEv.altaEvento("Expointer Uruguay", "Exposición internacional agropecuaria y ganadera", "IMG-EV06.png", LocalDate.of(2024, 12, 12), "EXPOAGRO", new String[]{"Agro", "Negocios"});
		contrEv.setVisitasEvento("Expointer Uruguay", 10);
		contrEv.altaEvento("Montevideo Fashion Week", "Pasarela de moda uruguaya e internacional", "registroGral.png", LocalDate.of(2025, 7, 20), "MFASHION", new String[]{"Cultura", "Moda"});
		contrEv.setVisitasEvento("Montevideo Fashion Week", 8);
		contrEv.altaEvento("Global", "Aventureros en grupo", "media/img/IMG-EV08.jpeg", LocalDate.of(2025, 1, 1), "GBL", new String[]{"Cultura"});
		contrEv.setVisitasEvento("Global", 20);
		// Ediciones.
		contrEv.altaEdicionEvento("Montevideo Rock", "imm", "Montevideo Rock 2025", "MONROCK25", "Uruguay", "Montevideo", LocalDate.of(2025, 11, 20), LocalDate.of(2025, 11, 22), LocalDate.of(2025, 3, 12), "IMG-EDEV01.jpeg", "YFbRrUX04tU");
		contrEv.altaEdicionEvento("Maratón de Montevideo", "imm", "Maratón de Montevideo 2025", "MARATON25", "Uruguay", "Montevideo", LocalDate.of(2025, 9, 14), LocalDate.of(2025, 9, 14), LocalDate.of(2025, 2, 5), "IMG-EDEV02.png", "Pg7Jw787MgE");
		contrEv.altaEdicionEvento("Maratón de Montevideo", "imm", "Maratón de Montevideo 2024", "MARATON24", "Uruguay", "Montevideo", LocalDate.of(2024, 9, 14), LocalDate.of(2024, 9, 14), LocalDate.of(2024, 4, 21), "IMG-EDEV03.jpeg", "hxDn4EEMank");
		contrEv.altaEdicionEvento("Maratón de Montevideo", "imm", "Maratón de Montevideo 2022", "MARATON22", "Uruguay", "Montevideo", LocalDate.of(2022, 9, 14), LocalDate.of(2022, 9, 14), LocalDate.of(2022, 5, 21), "IMG-EDEV04.jpeg", "");
		contrEv.altaEdicionEvento("Montevideo Comics", "miseventos", "Montevideo Comics 2024", "COMICS24", "Uruguay", "Montevideo", LocalDate.of(2024, 7, 18), LocalDate.of(2024, 7, 21), LocalDate.of(2024, 6, 20), "IMG-EDEV05.jpeg", "4n0itnXxCMg");
		contrEv.altaEdicionEvento("Montevideo Comics", "miseventos", "Montevideo Comics 2025", "COMICS25", "Uruguay", "Montevideo", LocalDate.of(2025, 8, 4), LocalDate.of(2025, 8, 6), LocalDate.of(2025, 7, 4), "IMG-EDEV06.jpeg", "jRJt4i7G-SY");
		contrEv.altaEdicionEvento("Expointer Uruguay", "miseventos", "Expointer Uruguay 2025", "EXPOAGRO25", "Uruguay", "Durazno", LocalDate.of(2025, 9, 11), LocalDate.of(2025, 9, 17), LocalDate.of(2025, 2, 1), "IMG-EDEV07.jpeg", "NFjb-JujCCY");
		contrEv.altaEdicionEvento("Conferencia de Tecnología", "udelar", "Tecnología Punta del Este 2026", "CONFTECH26", "Uruguay", "Punta del Este", LocalDate.of(2026, 4, 6), LocalDate.of(2026, 4, 10), LocalDate.of(2025, 8, 1), "IMG-EDEV08.jpeg", "IPukuYb9xWw");
		contrEv.altaEdicionEvento("Conferencia de Tecnología", "techcorp", "Mobile World Congress 2025", "MWC", "España", "Barcelona", LocalDate.of(2025, 12, 12), LocalDate.of(2025, 12, 15), LocalDate.of(2025, 8, 21), "registroGral.png", "zNVbgEJfgz8");
		contrEv.altaEdicionEvento("Conferencia de Tecnología", "techcorp", "Web Summit 2026", "WS26", "Portugal", "Lisboa", LocalDate.of(2026, 1, 13), LocalDate.of(2026, 2, 1), LocalDate.of(2025, 6, 4), "registroGral.png", "");
		contrEv.altaEdicionEvento("Montevideo Fashion Week", "mec", "Montevideo Fashion Week 2026", "MFW26", "Estados Unidos", "Nueva York", LocalDate.of(2026, 2, 16), LocalDate.of(2026, 2, 20), LocalDate.of(2025, 10, 2), "IMG-EDEV11.jpeg", "");
		contrEv.altaEdicionEvento("Global", "miseventos", "Descubre la Magia de Machu Picchu", "MAPI25", "Perú", "Cusco", LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 30), LocalDate.of(2025, 8, 7), "IMG-EDEV12.jpeg", "cnMa-Sm9H4k");
		// Finalizar evento.
		contrEv.darDeBajaEvento("Global");
		// Ediciones aceptadas y rechazadas.
		contrEv.confirmarSolicitud("Montevideo Rock", "Montevideo Rock 2025");
		contrEv.confirmarSolicitud("Maratón de Montevideo", "Maratón de Montevideo 2025");
		contrEv.confirmarSolicitud("Maratón de Montevideo", "Maratón de Montevideo 2024");
		contrEv.rechazarSolicitud("Maratón de Montevideo", "Maratón de Montevideo 2022");
		contrEv.confirmarSolicitud("Montevideo Comics", "Montevideo Comics 2024");
		contrEv.confirmarSolicitud("Montevideo Comics", "Montevideo Comics 2025");
		contrEv.confirmarSolicitud("Conferencia de Tecnología", "Tecnología Punta del Este 2026");
		contrEv.confirmarSolicitud("Conferencia de Tecnología", "Mobile World Congress 2025");
		contrEv.confirmarSolicitud("Conferencia de Tecnología", "Web Summit 2026");
		contrEv.confirmarSolicitud("Global", "Descubre la Magia de Machu Picchu");
		// Tipos de Registro.
		contrEv.altaTipoRegistro("Montevideo Rock 2025", "General", "Acceso general a Montevideo Rock (2 días)", 1500, 2000);
		contrEv.altaTipoRegistro("Montevideo Rock 2025", "VIP", "Incluye backstage + acceso preferencial", 4000, 200);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2025", "Corredor 42K", "Inscripción a la maratón completa", 1200, 499);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2025", "Corredor 21K", "Inscripción a la media maratón", 800, 700);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2025", "Corredor 10K", "Inscripción a la carrera 10K", 500, 1000);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2024", "Corredor 42K", "Inscripción a la maratón completa", 1000, 300);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2024", "Corredor 21K", "Inscripción a la media maratón", 500, 500);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2022", "Corredor 42K", "Inscripción a la maratón completa", 1100, 450);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2022", "Corredor 21K", "Inscripción a la media maratón", 900, 750);
		contrEv.altaTipoRegistro("Maratón de Montevideo 2022", "Corredor 10K", "Inscripción a la carrera 10K", 650, 1400);
		contrEv.altaTipoRegistro("Montevideo Comics 2024", "General", "Entrada para los 4 días de Montevideo Comics", 600, 1500);
		contrEv.altaTipoRegistro("Montevideo Comics 2024", "Cosplayer", "Entrada especial con acreditación para concurso cosplay", 300, 50);
		contrEv.altaTipoRegistro("Montevideo Comics 2025", "General", "Entrada para los 4 días de Montevideo Comics", 800, 1000);
		contrEv.altaTipoRegistro("Montevideo Comics 2025", "Cosplayer", "Entrada especial con acreditación para concurso cosplay", 500, 100);
		contrEv.altaTipoRegistro("Expointer Uruguay 2025", "General", "Acceso a la exposición agropecuaria", 300, 5000);
		contrEv.altaTipoRegistro("Expointer Uruguay 2025", "Empresarial", "Acceso para empresas + networking", 2000, 5);
		contrEv.altaTipoRegistro("Tecnología Punta del Este 2026", "Full", "Acceso ilimitado + Cena de gala", 1800, 300);
		contrEv.altaTipoRegistro("Tecnología Punta del Este 2026", "General", "Acceso general", 1500, 500);
		contrEv.altaTipoRegistro("Tecnología Punta del Este 2026", "Estudiante", "Acceso para estudiantes", 1000, 50);
		contrEv.altaTipoRegistro("Mobile World Congress 2025", "Full", "Acceso ilimitado + Cena de gala", 750, 550);
		contrEv.altaTipoRegistro("Mobile World Congress 2025", "General", "Acceso general", 500, 400);
		contrEv.altaTipoRegistro("Mobile World Congress 2025", "Estudiante", "Acceso para estudiantes", 250, 400);
		contrEv.altaTipoRegistro("Web Summit 2026", "Full", "Acceso ilimitado + Cena de gala", 900, 30);
		contrEv.altaTipoRegistro("Web Summit 2026", "General", "Acceso general", 650, 5);
		contrEv.altaTipoRegistro("Web Summit 2026", "Estudiante", "Acceso para estudiantes", 300, 1);
		contrEv.altaTipoRegistro("Montevideo Fashion Week 2026", "Full", "Acceso a todos los eventos de la semana", 450, 50);
		contrEv.altaTipoRegistro("Montevideo Fashion Week 2026", "Visitante", "Acceso parcial a los eventos de la semana", 150, 25);
		contrEv.altaTipoRegistro("Descubre la Magia de Machu Picchu", "plus50", "Viaje para personas con más de 50 años", 250, 10);
		contrEv.altaTipoRegistro("Descubre la Magia de Machu Picchu", "Mayores", "Viaje para personas con más de 50 años", 300, 20);
		// Patrocinios.
		contrInst.altaPatrocinio("Tecnología Punta del Este 2026", "Facultad de Ingeniería", NivelPatrocinio.ORO, 20000, "Estudiante", 4, "TECHUDELAR", LocalDate.of(2025, 8, 21));
		contrInst.altaPatrocinio("Tecnología Punta del Este 2026", "Agencia Nacional de Investigación e Innovación (ANII)", NivelPatrocinio.PLATA, 10000, "General", 1, "TECHANII", LocalDate.of(2025, 8, 20));
		contrInst.altaPatrocinio("Maratón de Montevideo 2025", "Antel", NivelPatrocinio.PLATINO, 25000, "Corredor 10K", 10, "CORREANTEL", LocalDate.of(2025, 3, 4));
		contrInst.altaPatrocinio("Expointer Uruguay 2025", "Universidad Católica del Uruguay", NivelPatrocinio.BRONCE, 15000, "General", 10, "EXPOCAT", LocalDate.of(2025, 5, 5));
		// Registros.
		contrUsu.altaRegistro("Montevideo Rock", "Montevideo Rock 2025", "VIP", "sofirod", LocalDate.of(2025, 5, 14), "");
		contrUsu.altaRegistro("Maratón de Montevideo", "Maratón de Montevideo 2024", "Corredor 21K", "sofirod", LocalDate.of(2024, 7, 30), "");
		contrUsu.altaRegistro("Conferencia de Tecnología", "Web Summit 2026", "Estudiante", "andrearod", LocalDate.of(2025, 8, 21), "");
		contrUsu.altaRegistro("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 42K", "sofirod", LocalDate.of(2025, 3, 3), "");
		contrUsu.altaRegistro("Conferencia de Tecnología", "Mobile World Congress 2025", "Full", "vale23", LocalDate.of(2025, 8, 22), "");
		contrUsu.altaRegistro("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 10K", "AnaG", LocalDate.of(2025, 4, 9), "");
		contrUsu.altaRegistro("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 21K", "JaviL", LocalDate.of(2025, 4, 10), "");
		contrUsu.altaRegistro("Montevideo Comics", "Montevideo Comics 2025", "Cosplayer", "MariR", LocalDate.of(2025, 8, 3), "");
		contrUsu.altaRegistro("Montevideo Comics", "Montevideo Comics 2024", "General", "SofiM", LocalDate.of(2024, 7, 16), "");
		contrUsu.altaRegistro("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Estudiante", "msilva", LocalDate.of(2025, 10, 1), "TECHUDELAR");
		contrUsu.altaRegistro("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "General", "andrearod", LocalDate.of(2025, 10, 6), "TECHANII");
		contrUsu.altaRegistro("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "General", "MariR", LocalDate.of(2025, 10, 10), "");
		contrUsu.altaRegistro("Global", "Descubre la Magia de Machu Picchu", "Mayores", "atorres", LocalDate.of(2025, 11, 7), "");
		contrUsu.altaRegistro("Global", "Descubre la Magia de Machu Picchu", "Mayores", "msilva", LocalDate.of(2025, 8, 10), "");
		contrUsu.altaRegistro("Global", "Descubre la Magia de Machu Picchu", "plus50", "AnaG", LocalDate.of(2025, 9, 30), "");
		// Asistencia.
		contrUsu.confirmarAsistencia("sofirod", "Maratón de Montevideo 2025");
		contrUsu.confirmarAsistencia("AnaG", "Maratón de Montevideo 2025");
		contrUsu.confirmarAsistencia("SofiM", "Montevideo Comics 2024");
		contrUsu.confirmarAsistencia("atorres", "Descubre la Magia de Machu Picchu");
		contrUsu.confirmarAsistencia("AnaG", "Descubre la Magia de Machu Picchu");
	}
}