package presentacionEscritorio;

import javax.swing.JInternalFrame;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ListModel;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import java.awt.Component;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import types.DTDetalleEdicion;
import types.DTEdicion;
import types.DTEvento;
import types.DTPatrocinio;
import types.DTRegistro;
import types.DTTipoRegistro;
import servidorcentral.Factory;
import servidorcentral.IControladorEvento;

import java.awt.Dimension;
import javax.swing.JList;
import javax.swing.JButton;
import javax.swing.JSeparator;

@SuppressWarnings("serial")
public class ConsultaDeSolicitud extends JInternalFrame {
	
	private IControladorEvento ice;
	private JComboBox<String> comboBoxEventos;
	private JComboBox<String> comboBoxSolicitudes;
	private JPanel panelDeInformacion;
	private JLabel lblMostrarNombre;
	private JLabel lblMostrarSigla;
	private JLabel lblMostrarPais;
	private JLabel lblMostrarCiudad; 
	private JLabel lblMostrarFechaAlta;
	private JLabel lblMostrarFechaDeInicio;
	private JLabel lblMostrarFechaDeFin;
	private JLabel lblMostrarOrganizador;
	private JLabel lblTitulo2;
	private JButton btnConfirmar;
	
	
	
	private boolean escucha = true;
	
	
	public ConsultaDeSolicitud(IControladorEvento c) {
		
		ice = c;
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setTitle("Consulta de Solicitud");
        setBounds(100, 100, 600, 400);
		getContentPane().setLayout(new GridLayout(3, 1, 0, 0));
		
		JPanel panelEventos = new JPanel();
		getContentPane().add(panelEventos);
		panelEventos.setLayout(new BoxLayout(panelEventos, BoxLayout.Y_AXIS));
		
		Component verticalGlue = Box.createVerticalGlue();
		panelEventos.add(verticalGlue);
		
		JLabel lblTitulo1 = new JLabel("Selecciona un evento para consultar sus solicitudes");
		lblTitulo1.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo1.setAlignmentX(0.5f);
		panelEventos.add(lblTitulo1);
		
		comboBoxEventos = new JComboBox<String>();
		comboBoxEventos.setMaximumSize(new Dimension(400, 25));
		comboBoxEventos.setAlignmentX(0.5f);
		panelEventos.add(comboBoxEventos);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		panelEventos.add(verticalGlue_1);
		
		lblTitulo2 = new JLabel("Selecciona la solicitud ingresada");
		lblTitulo2.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo2.setAlignmentX(0.5f);
		panelEventos.add(lblTitulo2);
		lblTitulo2.setVisible(false);
		
		comboBoxSolicitudes = new JComboBox<String>();
		comboBoxSolicitudes.setMaximumSize(new Dimension(400, 25));
		comboBoxSolicitudes.setAlignmentX(0.5f);
		panelEventos.add(comboBoxSolicitudes);
		comboBoxSolicitudes.setVisible(false);
		
		panelDeInformacion = new JPanel();
        getContentPane().add(panelDeInformacion);
        panelDeInformacion.setLayout(new BoxLayout(panelDeInformacion, BoxLayout.Y_AXIS));
        panelDeInformacion.setVisible(false);
        
        JPanel panelNombre = new JPanel();
        panelDeInformacion.add(panelNombre);
        panelNombre.setLayout(new BoxLayout(panelNombre, BoxLayout.X_AXIS));
        panelNombre.add(Box.createHorizontalGlue());
        JLabel lblEtiquetaNombre = new JLabel("Nombre :  ");
        panelNombre.add(lblEtiquetaNombre);
        lblMostrarNombre = new JLabel("New Label");
        panelNombre.add(lblMostrarNombre);
        panelNombre.add(Box.createHorizontalGlue());
        
        JPanel panelSigla = new JPanel();
        panelDeInformacion.add(panelSigla);
        panelSigla.setLayout(new BoxLayout(panelSigla, BoxLayout.X_AXIS));
        panelSigla.add(Box.createHorizontalGlue());
        JLabel lblSigla = new JLabel("Sigla :  ");
        panelSigla.add(lblSigla);
        lblMostrarSigla = new JLabel("New Label");
        panelSigla.add(lblMostrarSigla);
        panelSigla.add(Box.createHorizontalGlue());
        
        JPanel panelPais = new JPanel();
        panelDeInformacion.add(panelPais);
        panelPais.setLayout(new BoxLayout(panelPais, BoxLayout.X_AXIS));
        panelPais.add(Box.createHorizontalGlue());
        JLabel lblPais = new JLabel("Pais :  ");
        panelPais.add(lblPais);
        lblMostrarPais = new JLabel("New Label");
        panelPais.add(lblMostrarPais);
        panelPais.add(Box.createHorizontalGlue());
        
        JPanel panelCiudad = new JPanel();
        panelDeInformacion.add(panelCiudad);
        panelCiudad.setLayout(new BoxLayout(panelCiudad, BoxLayout.X_AXIS));
        panelCiudad.add(Box.createHorizontalGlue());
        JLabel lblCiudad = new JLabel("Ciudad :  ");
        panelCiudad.add(lblCiudad);
        lblMostrarCiudad = new JLabel("New Label");
        panelCiudad.add(lblMostrarCiudad);
        panelCiudad.add(Box.createHorizontalGlue());
        
        JPanel panelFechaAlta = new JPanel();
        panelDeInformacion.add(panelFechaAlta);
        panelFechaAlta.setLayout(new BoxLayout(panelFechaAlta, BoxLayout.X_AXIS));
        panelFechaAlta.add(Box.createHorizontalGlue());
        JLabel lblFechaAlta = new JLabel("Fecha de Alta :  ");
        panelFechaAlta.add(lblFechaAlta);
        lblMostrarFechaAlta = new JLabel("New Label");
        panelFechaAlta.add(lblMostrarFechaAlta);
        panelFechaAlta.add(Box.createHorizontalGlue());
        
        JPanel panelFechaInicio = new JPanel();
        panelDeInformacion.add(panelFechaInicio);
        panelFechaInicio.setLayout(new BoxLayout(panelFechaInicio, BoxLayout.X_AXIS));
        panelFechaInicio.add(Box.createHorizontalGlue());
        JLabel lblFechaInicio = new JLabel("Fecha de Inicio :  ");
        panelFechaInicio.add(lblFechaInicio);
        lblMostrarFechaDeInicio = new JLabel("New Label");
        panelFechaInicio.add(lblMostrarFechaDeInicio);
        panelFechaInicio.add(Box.createHorizontalGlue());
        
        JPanel panelFechaFin = new JPanel();
        panelDeInformacion.add(panelFechaFin);
        panelFechaFin.setLayout(new BoxLayout(panelFechaFin, BoxLayout.X_AXIS));
        panelFechaFin.add(Box.createHorizontalGlue());
        JLabel lblFechaFin = new JLabel("Fecha de Fin :  ");
        panelFechaFin.add(lblFechaFin);
        lblMostrarFechaDeFin = new JLabel("New Label");
        panelFechaFin.add(lblMostrarFechaDeFin);
        panelFechaFin.add(Box.createHorizontalGlue());
        
        JPanel panelOrganizador= new JPanel();
        panelDeInformacion.add(panelOrganizador);
        panelOrganizador.setLayout(new BoxLayout(panelOrganizador, BoxLayout.X_AXIS));
        panelOrganizador.add(Box.createHorizontalGlue());
        JLabel lblOrganizador = new JLabel("Organizador :  ");
        panelOrganizador.add(lblOrganizador);
        lblMostrarOrganizador = new JLabel("New Label");
        panelOrganizador.add(lblMostrarOrganizador);
        panelOrganizador.add(Box.createHorizontalGlue());
        
        JPanel panel = new JPanel();
        panelDeInformacion.add(panel);
        
        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setHorizontalAlignment(SwingConstants.TRAILING);
        panel.add(btnConfirmar);
        
        Component SeparadorBotones = Box.createHorizontalStrut(50);
        panel.add(SeparadorBotones);
        
        JButton btnNewButton_1 = new JButton("Rechazar");
        btnNewButton_1.setHorizontalAlignment(SwingConstants.TRAILING);
        panel.add(btnNewButton_1);
        
        comboBoxEventos.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(!escucha || comboBoxEventos.getSelectedIndex() == -1)return;
        		comboBoxSolicitudes.setVisible(true);
        		lblTitulo2.setVisible(true);
        		String evento = comboBoxEventos.getSelectedItem().toString();
        		cargarSolicitudes(evento);
        	}
        });
        
        comboBoxSolicitudes.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e ) {
        		if(!escucha)return;
        		panelDeInformacion.setVisible(true);
        		String solicitud = comboBoxSolicitudes.getSelectedItem().toString();
        		mostrarInfo(solicitud);
        	}
        });
	
 
        btnNewButton_1.addActionListener( new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(!escucha)return;
        		String evento = comboBoxEventos.getSelectedItem().toString();
        		String solicitud = comboBoxSolicitudes.getSelectedItem().toString();
        		ice.rechazarSolicitud(evento , solicitud);
        		limpiar();
        		setVisible(false);
        	}
        });
        
        btnConfirmar.addActionListener( new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(!escucha)return;
        		String evento = comboBoxEventos.getSelectedItem().toString();
        		String solicitud = comboBoxSolicitudes.getSelectedItem().toString();
        		ice.confirmarSolicitud(evento , solicitud);
        		limpiar();
        		setVisible(false);
        	}
        });
        
	
	}
	
	
	
	
	public void cargarEventos() {
		escucha = false;
		DefaultComboBoxModel<String> eventos;
    	List<DTEvento> listaEventos = ice.listarEventos();
    	String[] listaNombres = new String[listaEventos.size()];
    	for(int i = 0; i < listaNombres.length; i++) {
    		listaNombres[i] = listaEventos.get(i).getNombre();
    	}
    	eventos = new DefaultComboBoxModel<String>(listaNombres);
    	comboBoxEventos.setModel(eventos);
    	comboBoxEventos.setSelectedIndex(-1);
    	escucha = true;
	}
	
	public void cargarSolicitudes(String evento) {
		escucha = false;
		DefaultComboBoxModel<String> pendientes;
    	List<DTEdicion> listaSolicitudes = ice.listarSolIngresadaEvento(evento);
    	if(listaSolicitudes == null)return;
    	String[] listaNombres = new String[listaSolicitudes.size()];
    	for(int i = 0; i < listaNombres.length; i++) {
    		listaNombres[i] = listaSolicitudes.get(i).getNombre();
    	}
    	pendientes = new DefaultComboBoxModel<String>(listaNombres);
    	comboBoxSolicitudes.setModel(pendientes);
    	comboBoxSolicitudes.setSelectedIndex(-1);
    	escucha = true;
	}
	
	public void limpiar() {
		escucha = false;
		lblTitulo2.setVisible(false);
		comboBoxEventos.setSelectedIndex(-1);
		comboBoxSolicitudes.setVisible(false);
		panelDeInformacion.setVisible(false);
		btnConfirmar.setVisible(false);
		escucha = true;
	}

	public void mostrarInfo(String seleccion) {
		DTDetalleEdicion dt =  ice.detalleEdicionEvento(seleccion);
		
		panelDeInformacion.setVisible(true);
		lblMostrarNombre.setText(dt.getNombre());
		lblMostrarSigla.setText(dt.getSigla());
		lblMostrarPais.setText(dt.getPais());
		lblMostrarCiudad.setText(dt.getCiudad());
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		lblMostrarFechaAlta.setText(dt.getFechaAlta().format(formatter));
		lblMostrarFechaDeInicio.setText(dt.getFechaIni().format(formatter));
		lblMostrarFechaDeFin.setText(dt.getFechaFin().format(formatter));
		lblMostrarOrganizador.setText(dt.getOrganizador().toString());
		
		btnConfirmar.setVisible(true);  
		
	}
	
	
}
