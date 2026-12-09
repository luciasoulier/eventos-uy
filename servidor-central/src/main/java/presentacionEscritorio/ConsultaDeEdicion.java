package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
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

@SuppressWarnings("serial")
public class ConsultaDeEdicion extends JInternalFrame {
	
	private IControladorEvento ice;
	private JComboBox<String> comboBoxEventos;
	private JComboBox<String> comboBoxEdiciones;
	private JPanel panelDeInformacion;
	private JPanel panelDeListas;
	private JLabel lblMostrarNombre;
	private JLabel lblMostrarSigla;
	private JLabel lblMostrarPais;
	private JLabel lblMostrarCiudad; 
	private JLabel lblMostrarFechaAlta;
	private JLabel lblMostrarFechaDeInicio;
	private JLabel lblMostrarFechaDeFin;
	private JLabel lblMostrarOrganizador;
	private JLabel lblMostrarEstado;
	private JList<DTTipoRegistro> listaTipoDeRegistro;
	private JList<DTRegistro> listaRegistro;
	private JList<DTPatrocinio> listaPatrocinio;
	private JLabel lblTitulo2;
	private boolean escucha = true;
	
	
	public ConsultaDeEdicion() {
		
		ice = Factory.getIControladorEvento();
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setTitle("Consulta de Edicion de Evento");
        setBounds(100, 100, 600, 400);
		getContentPane().setLayout(new GridLayout(3, 1, 0, 0));
		
		JPanel panelEventos = new JPanel();
		getContentPane().add(panelEventos);
		panelEventos.setLayout(new BoxLayout(panelEventos, BoxLayout.Y_AXIS));
		
		Component verticalGlue = Box.createVerticalGlue();
		panelEventos.add(verticalGlue);
		
		JLabel lblTitulo1 = new JLabel("Selecciona el evento a consultar");
		lblTitulo1.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo1.setAlignmentX(0.5f);
		panelEventos.add(lblTitulo1);
		
		comboBoxEventos = new JComboBox<String>();
		comboBoxEventos.setMaximumSize(new Dimension(400, 25));
		comboBoxEventos.setAlignmentX(0.5f);
		panelEventos.add(comboBoxEventos);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		panelEventos.add(verticalGlue_1);
		
		lblTitulo2 = new JLabel("Selecciona la edicion a consultar");
		lblTitulo2.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo2.setAlignmentX(0.5f);
		panelEventos.add(lblTitulo2);
		lblTitulo2.setVisible(false);
		
		comboBoxEdiciones = new JComboBox<String>();
		comboBoxEdiciones.setMaximumSize(new Dimension(400, 25));
		comboBoxEdiciones.setAlignmentX(0.5f);
		panelEventos.add(comboBoxEdiciones);
		comboBoxEdiciones.setVisible(false);
		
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
        
        JPanel panelEstado= new JPanel();
        panelDeInformacion.add(panelEstado);
        panelEstado.setLayout(new BoxLayout(panelEstado, BoxLayout.X_AXIS));
        panelEstado.add(Box.createHorizontalGlue());
        JLabel lblEstado = new JLabel("Estado :  ");
        panelEstado.add(lblEstado);
        lblMostrarEstado = new JLabel("New Label");
        panelEstado.add(lblMostrarEstado);
        panelEstado.add(Box.createHorizontalGlue());
        
        panelDeListas = new JPanel();
        getContentPane().add(panelDeListas);
        panelDeListas.setLayout(new GridLayout(1, 3, 0, 0));
        
        JPanel panelListaTipoDeRegistro = new JPanel();
        panelDeListas.add(panelListaTipoDeRegistro);
        panelListaTipoDeRegistro.setLayout(new BorderLayout(0, 0));
        
        JTextField tituloTipoDeRegistro = new JTextField();
        tituloTipoDeRegistro.setText("Tipos de Registros : ");
        tituloTipoDeRegistro.setEditable(false);
        panelListaTipoDeRegistro.add(tituloTipoDeRegistro, BorderLayout.NORTH);
        tituloTipoDeRegistro.setColumns(10);
        
        listaTipoDeRegistro = new JList<>();
        panelListaTipoDeRegistro.add(listaTipoDeRegistro);
        
        JPanel panelListaRegistro = new JPanel();
        panelDeListas.add(panelListaRegistro);
        panelListaRegistro.setLayout(new BorderLayout(0, 0));
        
        JTextField tituloRegistro = new JTextField();
        tituloRegistro.setText("Registros : ");
        tituloRegistro.setEditable(false);
        panelListaRegistro.add(tituloRegistro, BorderLayout.NORTH);
        tituloRegistro.setColumns(10);
        
        listaRegistro = new JList<>();
        panelListaRegistro.add(listaRegistro);
        
        JPanel panelListaPatrocinio = new JPanel();
        panelDeListas.add(panelListaPatrocinio);
        panelListaPatrocinio.setLayout(new BorderLayout(0, 0));
        
        JTextField tituloPatrocinio = new JTextField();
        tituloPatrocinio.setText("Patrocinio : ");
        tituloPatrocinio.setEditable(false);
        panelListaPatrocinio.add(tituloPatrocinio, BorderLayout.NORTH);
        tituloPatrocinio.setColumns(10);
        
        listaPatrocinio = new JList<>();
        panelListaPatrocinio.add(listaPatrocinio);
        
        panelDeListas.setVisible(false);
        
        comboBoxEventos.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(!escucha || comboBoxEventos.getSelectedIndex() == -1)return;
        		comboBoxEdiciones.setVisible(true);
        		lblTitulo2.setVisible(true);
        		String evento = comboBoxEventos.getSelectedItem().toString();
        		cargarEdiciones(evento);
        	}
        });
        
        comboBoxEdiciones.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e ) {
        		if(!escucha)return;
        		panelDeInformacion.setVisible(true);
        		String edicion = comboBoxEdiciones.getSelectedItem().toString();
        		DTDetalleEdicion dt = ice.detalleEdicionEvento(edicion);
        		lblMostrarNombre.setText(dt.getNombre());
        		lblMostrarSigla.setText(dt.getSigla());
        		lblMostrarPais.setText(dt.getPais());
        		lblMostrarCiudad.setText(dt.getCiudad());
        		lblMostrarEstado.setText(dt.getEstado().toString());
        		
        		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        		lblMostrarFechaAlta.setText(dt.getFechaAlta().format(formatter));
        		lblMostrarFechaDeInicio.setText(dt.getFechaIni().format(formatter));
        		lblMostrarFechaDeFin.setText(dt.getFechaFin().format(formatter));
        		lblMostrarOrganizador.setText(dt.getOrganizador().toString());
        		
        		panelDeListas.setVisible(true);
        		
        		DefaultListModel<DTTipoRegistro> modeloTipoDeRegistro = new DefaultListModel<>();
        		List<DTTipoRegistro> listaTipoRegistros = dt.getTiposRegistro();
        		if (listaTipoRegistros != null) {
        			for(DTTipoRegistro dtTR: listaTipoRegistros){
        				modeloTipoDeRegistro.addElement(dtTR);
        			}
        			listaTipoDeRegistro.setModel(modeloTipoDeRegistro);
        		}

        		DefaultListModel<DTRegistro> modeloRegistro = new DefaultListModel<>();
        		List<DTRegistro> listaRegistros = dt.getRegistros();
        		if (listaRegistros != null) {
        			for(DTRegistro dtR: listaRegistros){
        				modeloRegistro.addElement(dtR);
        			}
        			listaRegistro.setModel(modeloRegistro);
        		}
        		
        		DefaultListModel<DTPatrocinio> modeloPatrocinio = new DefaultListModel<>();
        		List<DTPatrocinio> listaPatrocinios = dt.getPatrocinios();
        		if (listaPatrocinios != null) {
        			for(DTPatrocinio dtP: listaPatrocinios){
        				modeloPatrocinio.addElement(dtP);
        			}
        			listaPatrocinio.setModel(modeloPatrocinio);
        		}
        		listaPatrocinio.setSelectedIndex(-1);
        		
        	}
        });
      
        
        listaTipoDeRegistro.addListSelectionListener(new ListSelectionListener() {
        	public void valueChanged(ListSelectionEvent e) {
        		if(!e.getValueIsAdjusting()) {
        	        DTTipoRegistro seleccionado = listaTipoDeRegistro.getSelectedValue();        			
        	        ConsultaTipoRegistro ctr = new ConsultaTipoRegistro(ice);
        	        getDesktopPane().add(ctr);
        			ctr.mostrarInfo(seleccionado);
        			ctr.setVisible(true);
        		}
        	}
        });
        
        listaRegistro.addListSelectionListener(new ListSelectionListener() {
        	public void valueChanged(ListSelectionEvent e) {
        		if (!e.getValueIsAdjusting()) {
        			DTRegistro seleccionado = listaRegistro.getSelectedValue();
        			ConsultaDeUsuario cu = new ConsultaDeUsuario();
        			getDesktopPane().add(cu);
        			cu.mostrarInfoAsi(seleccionado);
        			cu.setVisible(true);
        		}
        	}
        });
        
        listaPatrocinio.addListSelectionListener(new ListSelectionListener() {
        	public void valueChanged(ListSelectionEvent e) {
        		if(!e.getValueIsAdjusting()) {
        	        DTPatrocinio seleccionado = listaPatrocinio.getSelectedValue();        			
        	        ConsultaPatrocinio ctr = new ConsultaPatrocinio();
        	        getDesktopPane().add(ctr);
        			ctr.mostrarInfo(seleccionado);
        			ctr.setVisible(true);
        		}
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
	
	public void cargarEdiciones(String evento) {
		escucha = false;
		DefaultComboBoxModel<String> ediciones;
    	List<DTEdicion> listaEdiciones = ice.listarEdicionesEvento(evento);
    	if(listaEdiciones == null)return;
    	String[] listaNombres = new String[listaEdiciones.size()];
    	for(int i = 0; i < listaNombres.length; i++) {
    		listaNombres[i] = listaEdiciones.get(i).getNombre();
    	}
    	ediciones = new DefaultComboBoxModel<String>(listaNombres);
    	comboBoxEdiciones.setModel(ediciones);
    	comboBoxEdiciones.setSelectedIndex(-1);
    	escucha = true;
	}
	
	public void limpiar() {
		escucha = false;
		lblTitulo2.setVisible(false);
		comboBoxEdiciones.setVisible(false);
		panelDeInformacion.setVisible(false);
		panelDeListas.setVisible(false);
		escucha = true;
	}

	public void mostrarInfo(DTEdicion seleccion) {
		DTDetalleEdicion dt =  ice.detalleEdicionEvento(seleccion.getNombre());
		
		panelDeInformacion.setVisible(true);
		lblMostrarNombre.setText(dt.getNombre());
		lblMostrarSigla.setText(dt.getSigla());
		lblMostrarPais.setText(dt.getPais());
		lblMostrarCiudad.setText(dt.getCiudad());
		lblMostrarEstado.setText(dt.getEstado().toString());
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		lblMostrarFechaAlta.setText(dt.getFechaAlta().format(formatter));
		lblMostrarFechaDeInicio.setText(dt.getFechaIni().format(formatter));
		lblMostrarFechaDeFin.setText(dt.getFechaFin().format(formatter));
		lblMostrarOrganizador.setText(dt.getOrganizador().toString());
		
		panelDeListas.setVisible(true);

		DefaultListModel<DTTipoRegistro> modeloTipoDeRegistro = new DefaultListModel<>();
		List<DTTipoRegistro> listaTipoRegistros = dt.getTiposRegistro();
		if (listaTipoRegistros != null) {
			for(DTTipoRegistro dtTR: listaTipoRegistros){
				modeloTipoDeRegistro.addElement(dtTR);
			}
			listaTipoDeRegistro.setModel(modeloTipoDeRegistro);
		}

		DefaultListModel<DTRegistro> modeloRegistro = new DefaultListModel<>();
		List<DTRegistro> listaRegistros = dt.getRegistros();
		if (listaRegistros != null) {
			for(DTRegistro dtR: listaRegistros){
				modeloRegistro.addElement(dtR);
			}
			listaRegistro.setModel(modeloRegistro);
		}
		
		DefaultListModel<DTPatrocinio> modeloPatrocinio = new DefaultListModel<>();
		List<DTPatrocinio> listaPatrocinios = dt.getPatrocinios();
		if (listaPatrocinios != null) {
			for(DTPatrocinio dtP: listaPatrocinios){
				modeloPatrocinio.addElement(dtP);
			}
			listaPatrocinio.setModel(modeloPatrocinio);
		}
	}
}
