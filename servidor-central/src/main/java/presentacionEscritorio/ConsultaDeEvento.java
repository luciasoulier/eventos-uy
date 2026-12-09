package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.time.format.DateTimeFormatter;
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
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import types.DTDetalleEvento;
import types.DTEdicion;
import types.DTEvento;
import servidorcentral.IControladorEvento;

@SuppressWarnings("serial")
public class ConsultaDeEvento extends JInternalFrame {

	private IControladorEvento ice;
    private JComboBox<String> comboBoxEventos;
    private JLabel lblMostrarNombre;
    private JLabel lblMostrarSigla;
    private JLabel lblMostrarDescripcion;
    private JLabel lblMostrarFecha;
    private JLabel lblMostrarFinalizado;
    private JList<String> listaCategorias;
    private JList<DTEdicion> listaEdiciones;
    private JPanel panelListas;
    private JPanel panelDeInformacion;

    public ConsultaDeEvento(IControladorEvento c) {
    	
    	ice = c;
    	
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setTitle("Consulta de Evento");
        setBounds(100, 100, 600, 400);
        getContentPane().setLayout(new BorderLayout(0, 0));

        JPanel panel = new JPanel();
        getContentPane().add(panel, BorderLayout.CENTER);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Box.createVerticalGlue());

        JLabel lblTitulo = new JLabel("Selecciona el evento a consultar");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblTitulo);

        comboBoxEventos = new JComboBox<>();
        comboBoxEventos.setMaximumSize(new Dimension(400, 25));
        comboBoxEventos.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(comboBoxEventos);
        panel.add(Box.createVerticalGlue());

        panelDeInformacion = new JPanel();
        getContentPane().add(panelDeInformacion, BorderLayout.SOUTH);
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
        JLabel lblEtiquetaSigla = new JLabel("Sigla :  ");
        panelSigla.add(lblEtiquetaSigla);
        lblMostrarSigla = new JLabel("New Label");
        panelSigla.add(lblMostrarSigla);
        panelSigla.add(Box.createHorizontalGlue());

        JPanel panelDescripcion = new JPanel();
        panelDeInformacion.add(panelDescripcion);
        panelDescripcion.setLayout(new BoxLayout(panelDescripcion, BoxLayout.X_AXIS));
        panelDescripcion.add(Box.createHorizontalGlue());
        JLabel lblEtiquetaDescripcion = new JLabel("Descripción :  ");
        panelDescripcion.add(lblEtiquetaDescripcion);
        lblMostrarDescripcion = new JLabel("New Label");
        panelDescripcion.add(lblMostrarDescripcion);
        panelDescripcion.add(Box.createHorizontalGlue());

        JPanel panelFecha = new JPanel();
        panelDeInformacion.add(panelFecha);
        panelFecha.setLayout(new BoxLayout(panelFecha, BoxLayout.X_AXIS));
        panelFecha.add(Box.createHorizontalGlue());
        JLabel lblEtiquetaFecha = new JLabel("Fecha de alta :  ");
        panelFecha.add(lblEtiquetaFecha);
        lblMostrarFecha = new JLabel("New Label");
        panelFecha.add(lblMostrarFecha);
        panelFecha.add(Box.createHorizontalGlue());
        
        JPanel panelFinalizado = new JPanel();
        panelDeInformacion.add(panelFinalizado);
        panelFinalizado.setLayout(new BoxLayout(panelFinalizado, BoxLayout.X_AXIS));
        panelFinalizado.add(Box.createHorizontalGlue());
        JLabel lblEtiquetaFinalizado = new JLabel("Estado :  ");
        panelFinalizado.add(lblEtiquetaFinalizado);
        lblMostrarFinalizado = new JLabel("New Label");
        panelFinalizado.add(lblMostrarFinalizado);
        panelFinalizado.add(Box.createHorizontalGlue());

        panelListas = new JPanel(new GridLayout(1, 2));
        getContentPane().add(panelListas, BorderLayout.SOUTH);
        panelListas.setVisible(false);

        JPanel panelCategorias = new JPanel(new BorderLayout());
        panelCategorias.add(new JLabel("Categorías:"), BorderLayout.NORTH);
        listaCategorias = new JList<>();
        panelCategorias.add(new JScrollPane(listaCategorias), BorderLayout.CENTER);
        panelListas.add(panelCategorias);

        JPanel panelEdiciones = new JPanel(new BorderLayout());
        panelEdiciones.add(new JLabel("Ediciones:"), BorderLayout.NORTH);
        listaEdiciones = new JList<>();
        panelEdiciones.add(new JScrollPane(listaEdiciones), BorderLayout.CENTER);
        panelListas.add(panelEdiciones);
        
        comboBoxEventos.addActionListener( e -> {
        		if( comboBoxEventos.getSelectedIndex() == -1) return;
        		
        		getContentPane().add(panel, BorderLayout.NORTH);
				getContentPane().add(panelDeInformacion, BorderLayout.CENTER );
				panelDeInformacion.setVisible(true);
				
				String seleccion = comboBoxEventos.getSelectedItem().toString();
				DTDetalleEvento dte = ice.detalleEvento(seleccion);
				
				lblMostrarNombre.setText(dte.getNombre());
				lblMostrarNombre.setVisible(true);
				lblMostrarDescripcion.setText(dte.getDescripcion());
				lblMostrarDescripcion.setVisible(true);
				lblMostrarSigla.setText(dte.getSigla());
				lblMostrarSigla.setVisible(true);
				if (dte.getFinalizado()) {
					lblMostrarFinalizado.setText("Finalizado");
				}
				else {
					lblMostrarFinalizado.setText("No finalizado");
				}
				lblMostrarFinalizado.setVisible(true);
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				lblMostrarFecha.setText(dte.getFechaAlta().format(formatter));
				lblMostrarDescripcion.setVisible(true);
				
				panelListas.setVisible(true);
				
				DefaultListModel<String> modeloCategorias = new DefaultListModel<>();
        		List<String> listaCat = dte.getCategorias();
        		if (listaCategorias != null) {
        			for(String cat: listaCat){
        				modeloCategorias.addElement(cat);
        			}
        			listaCategorias.setModel(modeloCategorias);
        		}
        		
        		DefaultListModel<DTEdicion> modeloEdiciones = new DefaultListModel<>();
        		List<DTEdicion> listaEdi = dte.getEdicionesTodas();
        		if (listaCategorias != null) {
        			for(DTEdicion cat: listaEdi){
        				modeloEdiciones.addElement(cat);
        			}
        			listaEdiciones.setModel(modeloEdiciones);
        		}
        });
        
        listaEdiciones.addListSelectionListener(new ListSelectionListener() {
        	public void valueChanged(ListSelectionEvent e) {
        		if(!e.getValueIsAdjusting()) {
        	        DTEdicion seleccionado = listaEdiciones.getSelectedValue();        			
        	        ConsultaDeEdicion ctr = new ConsultaDeEdicion();
        	        getDesktopPane().add(ctr);
        			ctr.mostrarInfo(seleccionado);
        			ctr.setVisible(true);
        		}
        	}
        });
    }
    
    public void cargarEventos() {
    	DefaultComboBoxModel<String> items;
    	List<DTEvento> listaEventos = ice.listarEventos();
    	String[] listaNombres = new String[listaEventos.size()];
    	for(int i = 0; i < listaNombres.length; i++) {
    		listaNombres[i] = listaEventos.get(i).getNombre();
    	}
    	items = new DefaultComboBoxModel<String>(listaNombres);
    	comboBoxEventos.setModel(items);
    	comboBoxEventos.setSelectedIndex(-1);
    }
    
    public void limpiar() {
		lblMostrarNombre.setText("");
		lblMostrarSigla.setText("");
		lblMostrarDescripcion.setText("");
		lblMostrarFinalizado.setText("");
		
		panelDeInformacion.setVisible(false);
		panelListas.setVisible(false);
	}
}