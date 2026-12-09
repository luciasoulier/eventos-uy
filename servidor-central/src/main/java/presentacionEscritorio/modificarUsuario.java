package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField.AbstractFormatter;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;

import excepciones.UsuarioNoExisteExcepcion;
import types.DTAsistente;
import types.DTDetalleUsuario;
import types.DTOrganizador;
import servidorcentral.IControladorUsuario;

public class modificarUsuario extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNickname;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JTextField txtNombre;
	private JTextField txtCorreo;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtDescripcion;
	private JTextField txtLinkWeb;
	private JPanel panelInferior;
	private JLabel LabelFechaNac;
	private JLabel LabelApellido;
	private JTextField txtApellido;
	private String TipoDeUsuario;
	private JPanel panelFecha;
	private JComboBox<String> comboBoxUsu;
	

	
	private IControladorUsuario icu;
	
	UtilDateModel modelFechaNac = new UtilDateModel();
	Properties pFecha = new Properties();
	JDatePanelImpl datePanelAsistente = new JDatePanelImpl(modelFechaNac, pFecha);
	JDatePickerImpl datePickerAsistente = new JDatePickerImpl(datePanelAsistente, new DateLabelFormatter());

	@SuppressWarnings("serial")
	private class DateLabelFormatter extends AbstractFormatter {
	    private String datePattern = "dd/MM/yyyy";
	    private SimpleDateFormat dateFormatter = new SimpleDateFormat(datePattern);

	    public Object stringToValue(String text) throws ParseException {
	        return dateFormatter.parse(text);
	    }

	    public String valueToString(Object value) {
	        if (value != null) {
	            Calendar cal = (Calendar) value;
	            return dateFormatter.format(cal.getTime());
	        }
	        return "";
	    }
	}

	public modificarUsuario(IControladorUsuario c) {
	
		icu = c;
		
		setResizable(true);
	    setIconifiable(true);
	    setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
	    setClosable(true);
		setTitle("Modificar Usuario");
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		txtNickname = new JTextField();
		txtNickname.setEditable(false);
		txtNickname.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nickname");
		
		lblNewLabel_1 = new JLabel("Nombre");
		
		lblNewLabel_2 = new JLabel("Correo");
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		txtNombre.setEditable(false);
		
		txtCorreo = new JTextField();
		txtCorreo.setEditable(false);
		txtCorreo.setColumns(10);
		
		
		
		panelInferior = new JPanel();
		
		JButton btnAceptar = new JButton("Aceptar");
		
		JButton btnCancelar = new JButton("Cancelar");
		
		JLabel lblNewLabel_3 = new JLabel("Selecciona el usuario");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setAlignmentX(0.5f);
		
		comboBoxUsu = new JComboBox<String>();
		comboBoxUsu.setMaximumSize(new Dimension(400, 25));
		comboBoxUsu.setAlignmentX(0.5f);

		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 127, GroupLayout.PREFERRED_SIZE)
							.addGap(27)
							.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 127, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(346, Short.MAX_VALUE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(panelInferior, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addGap(49))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(13)
							.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(464, Short.MAX_VALUE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(comboBoxUsu, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addContainerGap())
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
									.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
									.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE))
								.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE))
							.addGap(18)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(txtCorreo)
								.addComponent(txtNombre)
								.addComponent(txtNickname, GroupLayout.PREFERRED_SIZE, 301, GroupLayout.PREFERRED_SIZE))
							.addContainerGap(254, Short.MAX_VALUE))))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(27)
					.addComponent(lblNewLabel_3)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(comboBoxUsu, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(55)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtNickname, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtCorreo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(66)
					.addComponent(panelInferior, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(88, Short.MAX_VALUE))
		);
		
		panelInferior.setLayout(new CardLayout(0, 0));
		JPanel panelVacio = new JPanel();
		panelInferior.add(panelVacio, "vacio");

		((CardLayout) panelInferior.getLayout()).show(panelInferior, "vacio");
	
		JPanel panelOrganizador = new JPanel();
		panelInferior.add(panelOrganizador, "organizador");
		panelOrganizador.setBorder(null);
		
		JLabel LabelDescripcion = new JLabel("Descripcion");
		JLabel LabelLinkWeb = new JLabel("Link Web");
		
		txtDescripcion = new JTextField();
		txtDescripcion.setColumns(10);
		
		txtLinkWeb = new JTextField();
		txtLinkWeb.setColumns(10);
		
		GroupLayout gl_panelOrganizador = new GroupLayout(panelOrganizador);
		gl_panelOrganizador.setHorizontalGroup(
			gl_panelOrganizador.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelOrganizador.createSequentialGroup()
					.addGroup(gl_panelOrganizador.createParallelGroup(Alignment.LEADING)
						.addComponent(LabelDescripcion)
						.addComponent(LabelLinkWeb, GroupLayout.PREFERRED_SIZE, 62, GroupLayout.PREFERRED_SIZE))
					.addGap(32)
					.addGroup(gl_panelOrganizador.createParallelGroup(Alignment.LEADING, false)
						.addComponent(txtLinkWeb)
						.addComponent(txtDescripcion, GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE))
					.addContainerGap(125, Short.MAX_VALUE))
		);
		gl_panelOrganizador.setVerticalGroup(
			gl_panelOrganizador.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelOrganizador.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panelOrganizador.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtDescripcion, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(LabelDescripcion))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_panelOrganizador.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtLinkWeb, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(LabelLinkWeb))
					.addContainerGap(88, Short.MAX_VALUE))
		);
		panelOrganizador.setLayout(gl_panelOrganizador);
		
		
		JPanel panelAsistente = new JPanel();
		panelInferior.add(panelAsistente, "asistente");
		panelAsistente.setBorder(null);
		
		LabelFechaNac = new JLabel("Fecha de nacimiento");
		LabelApellido = new JLabel("Apellido");
		
		txtApellido = new JTextField();
		txtApellido.setColumns(10);
		
		panelFecha = new JPanel();
		pFecha.put("text.today", "Hoy");
		pFecha.put("text.month", "Mes");
		pFecha.put("text.year", "Año");
		panelFecha.setLayout(new BorderLayout());
		panelFecha.setPreferredSize(new Dimension(150, 30));
		panelFecha.add(datePickerAsistente, BorderLayout.CENTER);
		
		GroupLayout gl_panelAsistente = new GroupLayout(panelAsistente);
		gl_panelAsistente.setHorizontalGroup(
			gl_panelAsistente.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelAsistente.createSequentialGroup()
					.addGroup(gl_panelAsistente.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panelAsistente.createSequentialGroup()
							.addComponent(LabelFechaNac)
							.addGap(34)
							.addComponent(panelFecha, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panelAsistente.createSequentialGroup()
							.addComponent(LabelApellido)
							.addGap(15)
							.addComponent(txtApellido, GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)))
					.addGap(277))
		);
		gl_panelAsistente.setVerticalGroup(
			gl_panelAsistente.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelAsistente.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panelAsistente.createParallelGroup(Alignment.LEADING)
						.addComponent(LabelFechaNac)
						.addComponent(panelFecha, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(10)
					.addGroup(gl_panelAsistente.createParallelGroup(Alignment.BASELINE)
						.addComponent(LabelApellido)
						.addComponent(txtApellido, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(81, Short.MAX_VALUE))
		);
		panelAsistente.setLayout(gl_panelAsistente);
		
		
		
		comboBoxUsu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (comboBoxUsu.getSelectedIndex()!=-1) {
			        String seleccion = comboBoxUsu.getSelectedItem().toString();
			        DTOrganizador org = icu.obtenerDTOrganizador(seleccion);
			        if (org == null) {
			        	((CardLayout)panelInferior.getLayout()).show(panelInferior, "asistente");
			        	DTAsistente asi = icu.obtenerDTAsistente(seleccion);
			        	txtNombre.setText(asi.getNombre());
			        	txtNickname.setText(asi.getNickname());
			        	txtCorreo.setText(asi.getEmail());
			        	txtApellido.setText(asi.getApellido());
			        	LocalDate fechaNac = asi.getFechaNac();		 
			        	if (fechaNac != null) {
			        	    Date date = Date.from(fechaNac.atStartOfDay(ZoneId.systemDefault()).toInstant());
			        	    UtilDateModel model = (UtilDateModel) datePickerAsistente.getModel();		        	  
			        	    model.setValue(date);
			        	    model.setSelected(true);
			        	}         	
			        	TipoDeUsuario = "Asistente";
					   
			        } else {
			        	TipoDeUsuario = "Organizador";
					    ((CardLayout)panelInferior.getLayout()).show(panelInferior, "organizador");
			        	txtNombre.setText(org.getNombre());
			        	txtNickname.setText(org.getNickname());
			        	txtCorreo.setText(org.getEmail());		 
			        	txtDescripcion.setText(org.getDescripcion());	
			        	txtLinkWeb.setText(org.getLink());
			        }
			        txtNombre.setEditable(true);
				}
			}
		});
			
		
		btnAceptar.addActionListener(e -> {			
				String nickname = txtNickname.getText();
				String nombre = txtNombre.getText();
				if (TipoDeUsuario == "Asistente") {
					String apellido = txtApellido.getText();
					Object fecha = datePickerAsistente.getModel().getValue();
					LocalDate fechaNac = null;
					
					if (fecha != null) {
						java.util.Date f = (java.util.Date) fecha;
						fechaNac = f.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
					}
					 if (nickname.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || fecha == null) {
				            JOptionPane.showMessageDialog(this, "Debe completar todos los campos de Asistente.", "Error", JOptionPane.ERROR_MESSAGE);
				            return;
				        }
					icu.modificarAsistente(nickname,  nombre,  apellido,  fechaNac, "");
					
				}else if (TipoDeUsuario == "Organizador") {
				String descripcion = txtDescripcion.getText();
				String link = txtLinkWeb.getText();
				if (nickname.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || link.isEmpty()) {
		            JOptionPane.showMessageDialog(this, "Debe completar todos los campos de Organizador.", "Error", JOptionPane.ERROR_MESSAGE);
		            return;
		        }
					icu.modificarOrganizador(nickname,  nombre,  descripcion,  link, "");
				} else {
					JOptionPane.showMessageDialog(this, "Debe elegir un tipo de usuario y completar todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
		            return;
				}
				
			    this.limpiar();
			    setVisible(false);
		});
		
		btnCancelar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
		
		contentPane.setLayout(gl_contentPane);
		
		this.pack();
		this.setSize(663,600);
		
		 try {
		    	DefaultComboBoxModel<String> items;
		    	DTDetalleUsuario[] dtu = icu.getUsuarios();
		        String[] listaNicknameUsuarios = new String[dtu.length];
		        for(int i = 0; i < dtu.length; i++) {
		        	listaNicknameUsuarios[i] = dtu[i].getNickname();
		        }
		        comboBoxUsu.setSelectedIndex(-1);
		        items = new DefaultComboBoxModel<String>(listaNicknameUsuarios);
		        comboBoxUsu.setModel(items);
		    } catch (UsuarioNoExisteExcepcion e) {
		    
		    }
		
	}
	
   

	
	public void cargarUsuarios() {
        try {
        	DefaultComboBoxModel<String> items;
        	DTDetalleUsuario[] dtu = icu.getUsuarios();
            String[] listaNicknameUsuarios = new String[dtu.length];
            for(int i = 0; i < dtu.length; i++) {
            	listaNicknameUsuarios[i] = dtu[i].getNickname();
            }
            comboBoxUsu.setSelectedIndex(-1);
            items = new DefaultComboBoxModel<String>(listaNicknameUsuarios);
            comboBoxUsu.setModel(items);
            comboBoxUsu.setSelectedIndex(-1);
        } catch (UsuarioNoExisteExcepcion e) {
        
        }
	}
	

	public void limpiar() {
		txtNombre.setEditable(false);
		txtNickname.setText("");
	    txtNombre.setText("");
	    txtCorreo.setText("");
	    txtDescripcion.setText("");
	    txtLinkWeb.setText("");
	    txtApellido.setText("");
	    comboBoxUsu.setSelectedIndex(-1);
	    buttonGroup.clearSelection();
	    TipoDeUsuario = null;         
	    
	    if (datePickerAsistente != null) {
	        datePickerAsistente.getModel().setValue(null);
	    }
	    
	    ((CardLayout) panelInferior.getLayout()).show(panelInferior, "vacio");	
	}
}
