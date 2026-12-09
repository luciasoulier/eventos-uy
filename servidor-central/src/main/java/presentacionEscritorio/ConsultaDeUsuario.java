package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import excepciones.UsuarioNoExisteExcepcion;
import types.DTAsistente;
import types.DTDetalleUsuario;
import types.DTEdicion;
import types.DTOrganizador;
import servidorcentral.Factory;
import types.DTRegistro;
import servidorcentral.IControladorUsuario;

@SuppressWarnings("serial")
public class ConsultaDeUsuario extends JInternalFrame {
	
	private IControladorUsuario ContrUsuario;
	private JComboBox<String> comboBoxUsu;
	JLabel lblMostrarNickname = new JLabel("New label");
	JLabel lblMostrarNombre = new JLabel("New label");
	JLabel lblMostrarEmail = new JLabel("New label");
	JLabel lblMostrarInfo1 = new JLabel("New label");
	JLabel lblMostrarInfo2 = new JLabel("New label");
	JLabel lblEtiquetaInfo1 = new JLabel("Apellido :  ");
	JLabel lblEtiquetaInfo2 = new JLabel("Fecha de Nacimiento :  ");
	JPanel panelDeInformacion;
	boolean escucha;
	JList<DTRegistro> listaRegistros;
	JPanel panelListas;
	JPanel panelEdiciones;
	JPanel panelRegistros;

	public ConsultaDeUsuario() {
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true);
		getContentPane().setLayout(new BorderLayout());
		setBounds(100, 100, 600, 400);
		
		ContrUsuario = Factory.getIControladorUsuario();


		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.add(Box.createVerticalGlue());
		
		JLabel lblNewLabel = new JLabel("Selecciona el usuario a consultar");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setAlignmentX(CENTER_ALIGNMENT);
		panel.add(lblNewLabel);
		
		panelDeInformacion = new JPanel();
		getContentPane().add(panelDeInformacion, BorderLayout.CENTER);
		panelDeInformacion.setLayout(new BoxLayout(panelDeInformacion, BoxLayout.Y_AXIS));
		panelDeInformacion.setVisible(false);
		panelDeInformacion.add(Box.createVerticalGlue());
		
		JPanel PanelNickname = new JPanel();
		panelDeInformacion.add(PanelNickname);
		PanelNickname.setLayout(new BoxLayout(PanelNickname, BoxLayout.X_AXIS));
		
		PanelNickname.add(Box.createHorizontalGlue());
		
		JLabel lblEtiquetaNickname = new JLabel("Nickname :  ");
		PanelNickname.add(lblEtiquetaNickname);
		
		PanelNickname.add(lblMostrarNickname);
		
		PanelNickname.add(Box.createHorizontalGlue());
		
		
		JPanel PanelNombre = new JPanel();
		panelDeInformacion.add(PanelNombre);
		PanelNombre.setLayout(new BoxLayout(PanelNombre, BoxLayout.X_AXIS));
		

		PanelNombre.add(Box.createHorizontalGlue());
		
		JLabel lblEtiquetaNombre = new JLabel("Nombre :  ");
		PanelNombre.add(lblEtiquetaNombre);
		
		PanelNombre.add(lblMostrarNombre);
		
		PanelNombre.add(Box.createHorizontalGlue());
		
		JPanel PanelEmail = new JPanel();
		panelDeInformacion.add(PanelEmail);
		PanelEmail.setLayout(new BoxLayout(PanelEmail, BoxLayout.X_AXIS));

		PanelEmail.add(Box.createHorizontalGlue());
		
		JLabel lblEtiquetaEmail = new JLabel("Email :  ");
		PanelEmail.add(lblEtiquetaEmail);
		
		PanelEmail.add(lblMostrarEmail);
		
		PanelEmail.add(Box.createHorizontalGlue());
		
		JPanel panelInfo1 = new JPanel();
		panelDeInformacion.add(panelInfo1);
		panelInfo1.setLayout(new BoxLayout(panelInfo1, BoxLayout.X_AXIS));
		
		Component horizontalGlue = Box.createHorizontalGlue();
		panelInfo1.add(horizontalGlue);
		
		lblEtiquetaInfo1.setHorizontalAlignment(SwingConstants.TRAILING);
		panelInfo1.add(lblEtiquetaInfo1);
		
		panelInfo1.add(lblMostrarInfo1);
		
		Component horizontalGlue_1 = Box.createHorizontalGlue();
		panelInfo1.add(horizontalGlue_1);
		
		JPanel panelInfo2 = new JPanel();
		panelDeInformacion.add(panelInfo2);
		panelInfo2.setLayout(new BoxLayout(panelInfo2, BoxLayout.X_AXIS));
		
		JPanel panelInfo1_1 = new JPanel();
		panelInfo2.add(panelInfo1_1);
		panelInfo1_1.setLayout(new BoxLayout(panelInfo1_1, BoxLayout.X_AXIS));
		
		Component horizontalGlue_2 = Box.createHorizontalGlue();
		panelInfo1_1.add(horizontalGlue_2);
		
		lblEtiquetaInfo2.setHorizontalAlignment(SwingConstants.TRAILING);
		panelInfo1_1.add(lblEtiquetaInfo2);
		
		panelInfo1_1.add(lblMostrarInfo2);
		
		Component horizontalGlue_1_1 = Box.createHorizontalGlue();
		panelInfo1_1.add(horizontalGlue_1_1);
		
		comboBoxUsu = new JComboBox<String>();
		comboBoxUsu.setMaximumSize(new Dimension(400,25) );
		comboBoxUsu.setAlignmentX(CENTER_ALIGNMENT);
		
		JList<DTEdicion> listaEdiciones;
		
		
		
		Component verticalGlue = Box.createVerticalGlue();
		panelDeInformacion.add(verticalGlue, BorderLayout.WEST);
		
		
		panelListas = new JPanel(new BorderLayout());
        panelListas.setLayout(new GridLayout(1, 2, 0, 0));
        getContentPane().add(panelListas, BorderLayout.SOUTH);
        
        panelEdiciones = new JPanel();
        panelListas.add(panelEdiciones);
        panelEdiciones.setLayout(new BorderLayout(0, 0));
        
        panelEdiciones.add(new JLabel("Ediciones organizadas:"), BorderLayout.NORTH);
		listaEdiciones = new JList<DTEdicion>();
		panelEdiciones.add(new JScrollPane(listaEdiciones), BorderLayout.CENTER);
		panelEdiciones.setVisible(false);
		

		panelRegistros = new JPanel(new BorderLayout(0, 0));
		panelListas.add(panelRegistros);
		panelRegistros.add(new JLabel("Registros a ediciones:"), BorderLayout.NORTH);
		listaRegistros = new JList<DTRegistro>();
		panelRegistros.add(new JScrollPane(listaRegistros), BorderLayout.CENTER);
		panelRegistros.setVisible(false);
		
		
		
		comboBoxUsu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!escucha || comboBoxUsu.getSelectedIndex() == -1) return;
				
				getContentPane().add(panel, BorderLayout.NORTH);
				getContentPane().add(panelDeInformacion, BorderLayout.CENTER );
		        String seleccion = comboBoxUsu.getSelectedItem().toString();
		        DTOrganizador org = ContrUsuario.obtenerDTOrganizador(seleccion);
		        if (org == null) {
		        	DTAsistente asi = ContrUsuario.obtenerDTAsistente(seleccion);
		        	
		        	lblMostrarNombre.setText(asi.getNombre());
		        	lblMostrarNombre.setVisible(true);
		        	lblMostrarNickname.setText(asi.getNickname());
		        	lblMostrarNickname.setVisible(true);
		        	lblMostrarEmail.setText(asi.getEmail());
		        	lblMostrarEmail.setVisible(true);
		        	lblEtiquetaInfo1.setText("Apellido: ");
		        	lblEtiquetaInfo1.setVisible(true);
		        	lblMostrarInfo1.setText(asi.getApellido());
		        	lblMostrarInfo1.setVisible(true);
		        	lblEtiquetaInfo2.setText("Fecha de Nacimiento: ");
		        	lblEtiquetaInfo2.setVisible(true);
		        	lblMostrarInfo2.setText(asi.getFechaNac().toString());
		        	lblMostrarInfo2.setVisible(true);
		        	
		        	listaRegistros.setListData(asi.getRegistros().toArray(new DTRegistro[0]));
		            panelRegistros.setVisible(true);
		            panelEdiciones.setVisible(false);
		        } else {
		        	lblMostrarNombre.setText(org.getNombre());
		        	lblMostrarNombre.setVisible(true);
		        	lblMostrarNickname.setText(org.getNickname());
		        	lblMostrarNickname.setVisible(true);
		        	lblMostrarEmail.setText(org.getEmail());
		        	lblMostrarEmail.setVisible(true);
		        	lblEtiquetaInfo1.setText("Descripción: ");
		        	lblEtiquetaInfo1.setVisible(true);
		        	lblMostrarInfo1.setText(org.getDescripcion());
		        	lblMostrarInfo1.setVisible(true);
		        	lblEtiquetaInfo2.setText("Link: ");
		        	lblEtiquetaInfo2.setVisible(true);
		        	lblMostrarInfo2.setText(org.getLink());
		        	lblMostrarInfo2.setVisible(true);
		        	
		        	listaEdiciones.setListData(org.getEdicionesAprobadas().toArray(new DTEdicion[0]));
		        	panelEdiciones.setVisible(true);
		        	panelRegistros.setVisible(false);
		        	
		        }
		        panelDeInformacion.setVisible(true);
		        panelListas.setVisible(true);
			}
		});
		panel.add(comboBoxUsu);
		
		panel.add(Box.createVerticalGlue());
		
		listaEdiciones.addListSelectionListener(new ListSelectionListener() {
        	public void valueChanged(ListSelectionEvent e) {
        		if(!escucha) return;
        		if(!e.getValueIsAdjusting()) {
        	        DTEdicion seleccionado = listaEdiciones.getSelectedValue();        			
        	        ConsultaDeEdicion ctr = new ConsultaDeEdicion();
        	        getDesktopPane().add(ctr);
        			ctr.mostrarInfo(seleccionado);
        			ctr.setVisible(true);
        		}
        	}
        });
		
		listaRegistros.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!escucha) return;
				if(!e.getValueIsAdjusting()) {
					DTRegistro seleccionado = listaRegistros.getSelectedValue();        			
        	        ConsultaRegistro ctr = new ConsultaRegistro();
        	        getDesktopPane().add(ctr);
        			ctr.mostrarInfo(seleccionado.getAsistente().getNickname(), seleccionado.getAsistente().getNombre(), seleccionado.getTipo());
        			ctr.setVisible(true);
				}
			}
		});
	}
	
	public void cargarUsuarios() {
        try {
        	DefaultComboBoxModel<String> items;
        	DTDetalleUsuario[] dtu = ContrUsuario.getUsuarios();
            String[] listaNicknameUsuarios = new String[dtu.length];
            for(int i = 0; i < dtu.length; i++) {
            	listaNicknameUsuarios[i] = dtu[i].getNickname();
            }
            items = new DefaultComboBoxModel<String>(listaNicknameUsuarios);
            comboBoxUsu.setModel(items);
            comboBoxUsu.setSelectedIndex(-1);
        } catch (UsuarioNoExisteExcepcion e) {
        
        }
	}
	
	public void mostrarInfoAsi(DTRegistro seleccionado) {
		escucha = false;
		DTAsistente asi = ContrUsuario.obtenerDTAsistente(seleccionado.getAsistente().getNickname());
		lblMostrarNombre.setText(asi.getNombre());
		lblMostrarNickname.setText(asi.getNickname());
		lblMostrarEmail.setText(asi.getEmail());
		lblMostrarInfo1.setText(asi.getApellido());
		lblMostrarInfo2.setText(asi.getFechaNac().toString());
		listaRegistros.setListData(asi.getRegistros().toArray(new DTRegistro[0]));
		panelDeInformacion.setVisible(true);
		panelListas.setVisible(true);
		panelRegistros.setVisible(true);
		escucha = true;
	}
	
	public void limpiar() {
		escucha = false;
		lblMostrarNombre.setText("");
		lblMostrarNickname.setText("");
		lblMostrarEmail.setText("");
		
		panelDeInformacion.setVisible(false);
		escucha = true;
	}
	
}
