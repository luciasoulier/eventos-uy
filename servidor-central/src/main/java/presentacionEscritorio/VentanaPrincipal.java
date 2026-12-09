package presentacionEscritorio;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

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
import servidorcentral.Factory;
import servidorcentral.IControladorEvento;
import servidorcentral.IControladorInstitucion;
import servidorcentral.IControladorUsuario;
import servidorcentral.CargaDatos;
import publicar.Configuracion;
import publicar.WebServices;

public class VentanaPrincipal {
	
	private JFrame ventana;
	private JDesktopPane desktopPane;
	
	
	private AltaUsuario AltaUsuarioIFrame;
	private ConsultaDeUsuario ConsultaUsuarioIFrame;
	private registroEdicionEvento RegEdEventoIFrame;
	private AltaEdicionEvento AltaEdicionEventoIFrame;
	private ConsultaDeEdicion ConsultaDeEdicionIFrame;
	private AltaEvento AltaEventoIFrame;
	private ConsultaDeEvento ConsultaEventoIFrame;
	private AltaTipoRegistro AltaTipoRegIFrame;	
	private AltaPatrocinio AltaPatrocinioIFrame;
	private AltaInstitucion AltaInstitucionIFrame;

	private modificarUsuario modificarUsuarioIFrame;

	private ConsultaRegistro ConsultaRegistroIFrame;
	private ConsultaPatrocinio ConsultaPatrocinioIFrame;
	private ConsultaTipoRegistro ConsultaTipoRegistroIFrame;
	private ConsultaDeSolicitud ConsultaDeSolicitudIFrame;
	private ConsultaMasVisitados ConsultaMasVisitadosIFrame;

	
	private boolean datosCargados;
	
	private IControladorUsuario icu;
	private IControladorEvento ice;
	private IControladorInstitucion ici;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
					frame.ventana.setVisible(true);
					
			        WebServices p = new WebServices();
			        p.publicar(Configuracion.urlPublicacion());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public VentanaPrincipal() throws EmailYNicknameYaExistentes, NicknameYaExistente, EmailYaExistente, NombreTipoRegYaExistente, PatrocinioYaExistente, RegistrosSuperan20, DatosVacios, NombreInstitucionYaExistente, NoMasCupos, AsistenteYaRegistrado, EdicionYaExistente {
		
		icu = Factory.getIControladorUsuario();
		ice = Factory.getIControladorEvento();
		ici = Factory.getIControladorInstitucion();
		
		datosCargados = false;
		
		ventana = new JFrame();
        ventana.setBounds(100, 100, 529, 428);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        desktopPane = new JDesktopPane();
        desktopPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        ventana.setContentPane(desktopPane);
        desktopPane.setLayout(null);
        
		
		this.ventana.setTitle("Interfaz de administrador");
		this.ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.ventana.setBounds(100, 100, 450, 300);
		
        ConsultaUsuarioIFrame = new ConsultaDeUsuario();
        ConsultaUsuarioIFrame.setVisible(false);
        desktopPane.add(ConsultaUsuarioIFrame);
        ConsultaUsuarioIFrame.setBounds(225, 11, 600, 300);
        
        AltaUsuarioIFrame = new AltaUsuario(icu);
        AltaUsuarioIFrame.setVisible(false);
        desktopPane.add(AltaUsuarioIFrame);
        AltaUsuarioIFrame.setBounds(162, 50, 400, 475);
        
        modificarUsuarioIFrame = new modificarUsuario(icu);
        modificarUsuarioIFrame.setVisible(false);
        desktopPane.add(modificarUsuarioIFrame);
        modificarUsuarioIFrame.setBounds(50, 50, 450, 600);
        
        AltaEventoIFrame = new AltaEvento(ice);
        AltaEventoIFrame.setVisible(false);
        desktopPane.add(AltaEventoIFrame);
        AltaEventoIFrame.setBounds(50, 50, 400, 300);
        
        ConsultaEventoIFrame = new ConsultaDeEvento(ice);
        ConsultaEventoIFrame.setVisible(false);
        desktopPane.add(ConsultaEventoIFrame);
        ConsultaEventoIFrame.setBounds(50, 50, 400, 300);
        
        AltaEdicionEventoIFrame = new AltaEdicionEvento(ice);
        AltaEdicionEventoIFrame.setVisible(false);
        desktopPane.add(AltaEdicionEventoIFrame);
        AltaEdicionEventoIFrame.setBounds(50, 50, 600, 600);
        
        ConsultaDeEdicionIFrame = new ConsultaDeEdicion();
        ConsultaDeEdicionIFrame.setVisible(false);
        desktopPane.add(ConsultaDeEdicionIFrame);
        ConsultaDeEdicionIFrame.setBounds(50,50,400,300);
        
        RegEdEventoIFrame = new registroEdicionEvento(icu);
        RegEdEventoIFrame.setVisible(false);
        desktopPane.add(RegEdEventoIFrame);
        RegEdEventoIFrame.setBounds(50, 50, 400, 300);
        
        AltaTipoRegIFrame = new AltaTipoRegistro(ice);
        AltaTipoRegIFrame.setVisible(false);
        desktopPane.add(AltaTipoRegIFrame);
        AltaTipoRegIFrame.setBounds(50, 50, 400, 300);
        
        AltaPatrocinioIFrame = new AltaPatrocinio(ici);
        AltaPatrocinioIFrame.setVisible(false);
        desktopPane.add(AltaPatrocinioIFrame);
        AltaPatrocinioIFrame.setBounds(50, 50, 500, 400);
        
        AltaInstitucionIFrame = new AltaInstitucion();
        AltaInstitucionIFrame.setVisible(false);
        desktopPane.add(AltaInstitucionIFrame);
        AltaInstitucionIFrame.setBounds(50, 50, 500, 400);
        
        ConsultaRegistroIFrame = new ConsultaRegistro();
        ConsultaRegistroIFrame.setVisible(false);
        desktopPane.add(ConsultaRegistroIFrame);
        ConsultaRegistroIFrame.setBounds(50, 50, 500, 400);		
        
        ConsultaPatrocinioIFrame = new ConsultaPatrocinio();
        ConsultaPatrocinioIFrame.setVisible(false);
        desktopPane.add(ConsultaPatrocinioIFrame);
        ConsultaPatrocinioIFrame.setBounds(50, 50, 750, 500);
        
        ConsultaTipoRegistroIFrame = new ConsultaTipoRegistro(ice);
        ConsultaTipoRegistroIFrame.setVisible(false);
        desktopPane.add(ConsultaTipoRegistroIFrame);
        ConsultaTipoRegistroIFrame.setBounds(50, 50, 500, 400);
        
        ConsultaDeSolicitudIFrame = new ConsultaDeSolicitud(ice);
        ConsultaDeSolicitudIFrame.setVisible(false);
        desktopPane.add(ConsultaDeSolicitudIFrame);
        ConsultaDeSolicitudIFrame.setBounds(50,50,500,500);
        
        ConsultaMasVisitadosIFrame = new ConsultaMasVisitados(ice);
        ConsultaMasVisitadosIFrame.setVisible(false);
        desktopPane.add(ConsultaMasVisitadosIFrame);
        ConsultaMasVisitadosIFrame.setBounds(50,50,500,400);
		
		JMenuBar menuBar = new JMenuBar();
		ventana.setJMenuBar(menuBar);
		
		JMenu MenuSistema = new JMenu("Sistema");
		MenuSistema.setFont(new Font("Tahoma", Font.PLAIN, 12));
		menuBar.add(MenuSistema);
		
		JMenuItem OpcionMenuSalir = new JMenuItem("Salir");
		OpcionMenuSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
            	ventana.setVisible(false);
                ventana.dispose();
            }
        });
		MenuSistema.add(OpcionMenuSalir);
		
		JMenuItem MenuItemCargarDatos = new JMenuItem("CargarDatos");
		MenuItemCargarDatos.addActionListener(e -> {
			try {
				if (datosCargados) {
					JOptionPane.showMessageDialog(null, "Datos cargados previamente", "Error", JOptionPane.ERROR_MESSAGE);
				}
				else {
					datosCargados = true;
			    	CargaDatos cd = new CargaDatos();
			    	cd.cargar();
					JOptionPane.showMessageDialog(null, "Datos cargados correctamente");
				}
		    } catch (EmailYNicknameYaExistentes | NoMasCuposPatrocinio | NicknameYaExistente | EmailYaExistente | NombreTipoRegYaExistente | PatrocinioYaExistente| RegistrosSuperan20| DatosVacios |EdicionYaExistente| NombreInstitucionYaExistente| NoMasCupos| AsistenteYaRegistrado | EventoYaExistente | CodigoInvalido ex) {
		    	JOptionPane.showMessageDialog(null, "Error al cargar datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		MenuSistema.add(MenuItemCargarDatos);
		
		JMenu UsuariosMenu = new JMenu("Usuarios");
		UsuariosMenu.setFont(new Font("Tahoma", Font.PLAIN, 12));
		menuBar.add(UsuariosMenu);
		
		JMenuItem MenuItemADU = new JMenuItem("Alta de Usuario");
		MenuItemADU.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	AltaUsuarioIFrame.listarInstituciones();
            	AltaUsuarioIFrame.setVisible(true);
            	AltaUsuarioIFrame.toFront();
            }
		});
		UsuariosMenu.add(MenuItemADU);
		
		JMenuItem MenuItemCDU = new JMenuItem("Consulta de Usuario");
		MenuItemCDU.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ConsultaUsuarioIFrame.limpiar();
            	ConsultaUsuarioIFrame.cargarUsuarios();
                ConsultaUsuarioIFrame.setVisible(true);
                ConsultaUsuarioIFrame.toFront();
            }
		});
		UsuariosMenu.add(MenuItemCDU);
		
		JMenuItem MenuItemMDU = new JMenuItem("Modificar Datos de Usuario");
		MenuItemMDU.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	modificarUsuarioIFrame.limpiar();
            	modificarUsuarioIFrame.cargarUsuarios();
            	modificarUsuarioIFrame.setVisible(true);
            	modificarUsuarioIFrame.toFront();
            }
		});
		UsuariosMenu.add(MenuItemMDU);
		
		JMenuItem MenuItemREE = new JMenuItem("Registro Edicion de Evento");
		MenuItemREE.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	RegEdEventoIFrame.cargarDatos();
            	RegEdEventoIFrame.setVisible(true);
            	RegEdEventoIFrame.toFront();
            }
		});
		UsuariosMenu.add(MenuItemREE);
		
		JMenuItem MenuItemCr = new JMenuItem("Consulta de Registro");
		MenuItemCr.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ConsultaRegistroIFrame.listarAsistentes();
            	ConsultaRegistroIFrame.limpiar();
            	ConsultaRegistroIFrame.setVisible(true);
            	ConsultaRegistroIFrame.toFront();
            }
		});
		UsuariosMenu.add(MenuItemCr);
		
		JMenu EventosMenu = new JMenu("Eventos");
		EventosMenu.setFont(new Font("Tahoma", Font.PLAIN, 12));
		menuBar.add(EventosMenu);
		
		JMenuItem MenuItemADE = new JMenuItem("Alta de Evento");
		MenuItemADE.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	AltaEventoIFrame.cargarCategorias();
            	AltaEventoIFrame.setVisible(true);
            	AltaEventoIFrame.toFront();
            }
		});
		EventosMenu.add(MenuItemADE);
		
		JMenuItem MenuItemCDE = new JMenuItem("Consulta de Evento");
		MenuItemCDE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultaEventoIFrame.limpiar();
				ConsultaEventoIFrame.cargarEventos();
				ConsultaEventoIFrame.setVisible(true);
				ConsultaEventoIFrame.toFront();
			}
		});
		EventosMenu.add(MenuItemCDE);
	
		
		JMenuItem MenuItemADEdiDE = new JMenuItem("Alta de Edicion de Evento");
		MenuItemADEdiDE.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	AltaEdicionEventoIFrame.limpiar();
            	AltaEdicionEventoIFrame.listarEventos();
            	AltaEdicionEventoIFrame.listarOrganizadores();
            	AltaEdicionEventoIFrame.setVisible(true);
            	AltaEdicionEventoIFrame.toFront();
            }
		});
		EventosMenu.add(MenuItemADEdiDE);
				
		JMenuItem MenuItemCDEdiDE = new JMenuItem("Consulta de Edicion de Evento");
		MenuItemCDEdiDE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultaDeEdicionIFrame.limpiar();
				ConsultaDeEdicionIFrame.cargarEventos();
				ConsultaDeEdicionIFrame.setVisible(true);
				ConsultaDeEdicionIFrame.toFront();
			}
		});
		EventosMenu.add(MenuItemCDEdiDE);
		
		JMenuItem MenuItemATR = new JMenuItem("Alta de Tipo de Registro");
		MenuItemATR.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AltaTipoRegIFrame.limpiar();
				AltaTipoRegIFrame.cargarEventos();
				AltaTipoRegIFrame.setVisible(true);
				AltaTipoRegIFrame.toFront();
			}
		});
		EventosMenu.add(MenuItemATR);
		
		JMenuItem MenuItemCTR = new JMenuItem("Consulta de Tipo de Registro");
		MenuItemCTR.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ConsultaTipoRegistroIFrame.listarEventos();
            	ConsultaTipoRegistroIFrame.limpiar();
            	ConsultaTipoRegistroIFrame.setVisible(true);
            	ConsultaTipoRegistroIFrame.toFront();
            }
		});
		EventosMenu.add(MenuItemCTR);
		
		JMenuItem MenuItemCDS = new JMenuItem("Consulta de Solicitud");
		MenuItemCDS.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultaDeSolicitudIFrame.cargarEventos();
				ConsultaDeSolicitudIFrame.limpiar();
				ConsultaDeSolicitudIFrame.setVisible(true);
				ConsultaDeSolicitudIFrame.toFront();
			}
		});
		EventosMenu.add(MenuItemCDS);
		
		JMenuItem MenuItemCMV = new JMenuItem("Consultar Mas Visitados");
		MenuItemCMV.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultaMasVisitadosIFrame.cargar();
				ConsultaMasVisitadosIFrame.setVisible(true);
				ConsultaMasVisitadosIFrame.toFront();
			}
		});
		EventosMenu.add(MenuItemCMV);
		
		JMenu InstitucionesMenu = new JMenu("Instituciones");
		InstitucionesMenu.setFont(new Font("Tahoma", Font.PLAIN, 12));
		menuBar.add(InstitucionesMenu);
		
		JMenuItem MenuItemADI = new JMenuItem("Alta de Institucion");
		MenuItemADI.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	AltaInstitucionIFrame.setVisible(true);
            	AltaInstitucionIFrame.toFront();
            }
		});
		InstitucionesMenu.add(MenuItemADI);
		
		JMenuItem MenuItemADP = new JMenuItem("Alta de Patrocinio");
		MenuItemADP.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AltaPatrocinioIFrame.limpiar();
				AltaPatrocinioIFrame.cargarDatos();
				AltaPatrocinioIFrame.setVisible(true);
				AltaPatrocinioIFrame.toFront();
			}
		});
		InstitucionesMenu.add(MenuItemADP);
		
		JMenuItem MenuItemConsultaDePatrocinio = new JMenuItem("Consulta de Patrocinio");
		MenuItemConsultaDePatrocinio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultaPatrocinioIFrame.listarEventos();
				ConsultaPatrocinioIFrame.limpiar();
				ConsultaPatrocinioIFrame.setVisible(true);
				ConsultaPatrocinioIFrame.toFront();
			}
		});
		InstitucionesMenu.add(MenuItemConsultaDePatrocinio);
		
	}

}