package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.List;
import java.util.Properties;

import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField.AbstractFormatter;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;

import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;

import excepciones.DatosVacios;
import excepciones.EmailYNicknameYaExistentes;
import excepciones.EmailYaExistente;
import excepciones.NicknameYaExistente;
import excepciones.NoCoinciden;
import types.DTInstitucion;
import servidorcentral.IControladorUsuario;

public class AltaUsuario extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNickname;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblContr1;
	private JLabel lblContr2;
	private JTextField txtNombre;
	private JTextField txtCorreo;
	private JTextField txtContr1;
	private JTextField txtContr2;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtDescripcion;
	private JTextField txtLinkWeb;
	private JPanel panelInferior;
	private JLabel LabelFechaNac;
	private JLabel LabelApellido;
	private JTextField txtApellido;
	private String TipoDeUsuario;
	private JPanel panelFecha;
	private JLabel LabelInstitucion;
	private JComboBox<DTInstitucion> cbxInstituciones;
	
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

	public AltaUsuario(IControladorUsuario c) {
	
		icu = c;
		
		setResizable(true);
	    setIconifiable(true);
	    setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
	    setClosable(true);
		setTitle("Alta de Usuario");
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		txtNickname = new JTextField();
		txtNickname.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nickname");
		
		lblNewLabel_1 = new JLabel("Nombre");
		
		lblNewLabel_2 = new JLabel("Correo");
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		
		txtCorreo = new JTextField();
		txtCorreo.setColumns(10);
		
		lblContr1 = new JLabel("Contraseña");
		txtContr1 = new JTextField();
		txtContr1.setColumns(10);
		
		lblContr2 = new JLabel("Confirmar Contraseña");
		txtContr2 = new JTextField();
		txtContr2.setColumns(10);
		
		JRadioButton RadioButtonOrganizador = new JRadioButton("Organizador");
		buttonGroup.add(RadioButtonOrganizador);
		
		JRadioButton RadioButtonAsistente = new JRadioButton("Asistente");
		buttonGroup.add(RadioButtonAsistente);
		
		panelInferior = new JPanel();
		
		JButton btnAceptar = new JButton("Aceptar");
		
		JButton btnCancelar = new JButton("Cancelar");

		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(panelInferior, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addComponent(RadioButtonOrganizador, GroupLayout.PREFERRED_SIZE, 103, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(RadioButtonAsistente, GroupLayout.PREFERRED_SIZE, 103, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
											.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
											.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 54, Short.MAX_VALUE))
										.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
										.addComponent(lblContr1, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
										.addComponent(lblContr2, GroupLayout.PREFERRED_SIZE, 125, GroupLayout.PREFERRED_SIZE))
									.addGap(18)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
										.addComponent(txtCorreo)
										.addComponent(txtContr1)
										.addComponent(txtContr2)
										.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
											.addComponent(txtNombre, Alignment.LEADING)
											.addComponent(txtNickname, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE))))))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(64)
							.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 127, GroupLayout.PREFERRED_SIZE)
							.addGap(35)
							.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 127, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(26, Short.MAX_VALUE))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(10)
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
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblContr1)
						.addComponent(txtContr1,GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblContr2)
						.addComponent(txtContr2,GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(RadioButtonOrganizador)
						.addComponent(RadioButtonAsistente))
					.addGap(6)
					.addComponent(panelInferior, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(221, Short.MAX_VALUE))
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
		
		LabelInstitucion = new JLabel("Institucion");
		
		cbxInstituciones = new JComboBox<DTInstitucion>();
		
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
							.addGroup(gl_panelAsistente.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(LabelApellido, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(LabelInstitucion, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
							.addGap(15)
							.addGroup(gl_panelAsistente.createParallelGroup(Alignment.LEADING)
								.addComponent(cbxInstituciones, GroupLayout.PREFERRED_SIZE, 151, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtApellido, GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE))))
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
					.addGap(18)
					.addGroup(gl_panelAsistente.createParallelGroup(Alignment.BASELINE)
						.addComponent(LabelInstitucion)
						.addComponent(cbxInstituciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(37, Short.MAX_VALUE))
		);
		panelAsistente.setLayout(gl_panelAsistente);
		
		
		RadioButtonOrganizador.addActionListener(e -> {
			TipoDeUsuario = "Organizador";
		    ((CardLayout)panelInferior.getLayout()).show(panelInferior, "organizador");
		});

		RadioButtonAsistente.addActionListener(e -> {
			TipoDeUsuario = "Asistente";
		    ((CardLayout)panelInferior.getLayout()).show(panelInferior, "asistente");
		});
		
		btnAceptar.addActionListener(e -> {
			try {
				String nickname = txtNickname.getText();
				String nombre = txtNombre.getText();
				String email = txtCorreo.getText();
				String contr1 = txtContr1.getText();
				String contr2 = txtContr2.getText();
				if (!contr1.equals(contr2)) {
					throw new NoCoinciden("Las contraseñas no coinciden");
				}
				if (RadioButtonOrganizador.isSelected()) {
					String desc = txtDescripcion.getText();
					String link = txtLinkWeb.getText();
					icu.altaOrganizador(nickname, nombre, email,"",contr1, desc, link);
				} else if(RadioButtonAsistente.isSelected()) {
					String apellido = txtApellido.getText();
					Object fecha = datePickerAsistente.getModel().getValue();
					LocalDate fechaNac = null;
					if (fecha != null) {
						java.util.Date f = (java.util.Date) fecha;
						fechaNac = f.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
					}
					DTInstitucion institucion = (DTInstitucion) cbxInstituciones.getSelectedItem();

					if (institucion != null) {
						icu.altaAsistente(nickname, nombre, email,"",contr1,  apellido, fechaNac, institucion.getNombre());
					} else {
						icu.altaAsistente(nickname, nombre, email,"",contr1, apellido, fechaNac, null);
					}
				} else {
					throw new DatosVacios("No se aceptan campos vacios");
				}
				JOptionPane.showMessageDialog(this, "Usuario registrado con éxito");
			    this.limpiar();
			    setVisible(false);
			} catch(NicknameYaExistente | EmailYaExistente | EmailYNicknameYaExistentes | DatosVacios | NoCoinciden ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		
		btnCancelar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
		
		contentPane.setLayout(gl_contentPane);
		
		this.pack();
		this.setSize(663,600);
		
		listarInstituciones();
		
	}
	
	public void listarInstituciones() {
		cbxInstituciones.removeAllItems();
		cbxInstituciones.addItem(null);
		List<DTInstitucion> instituciones = icu.listarInstituciones();
		for (DTInstitucion ins : instituciones) {
			cbxInstituciones.addItem(ins);
		}
		cbxInstituciones.setSelectedIndex(-1);
	}
	
	public void limpiar() {
		txtNickname.setText("");
	    txtNombre.setText("");
	    txtCorreo.setText("");
	    txtDescripcion.setText("");
	    txtLinkWeb.setText("");
	    txtApellido.setText("");
	    cbxInstituciones.setSelectedIndex(-1);
	    
	    buttonGroup.clearSelection();
	    TipoDeUsuario = null;         
	    
	    if (datePickerAsistente != null) {
	        datePickerAsistente.getModel().setValue(null);
	    }
	    
	    ((CardLayout) panelInferior.getLayout()).show(panelInferior, "vacio");	
	}
}
