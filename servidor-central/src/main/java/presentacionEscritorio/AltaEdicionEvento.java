package presentacionEscritorio;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;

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

import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;

import excepciones.EdicionYaExistente;
import excepciones.UsuarioNoExisteExcepcion;
import types.DTEvento;
import types.DTUsuario;
import servidorcentral.IControladorEvento;

public class AltaEdicionEvento extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;
	private JTextField txtSigla;
	private JTextField txtCiudad;
	private JTextField txtPais;
	private JComboBox<DTEvento> comboBoxEventos;
	private JComboBox<DTUsuario> comboBoxOrganizadores;
	private JDatePickerImpl datePickerIni;
	private JDatePickerImpl datePickerFin;
	private JDatePickerImpl datePickerAlta;
	
	
	private IControladorEvento ice;
	private JTextField txtVideo;
	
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


	public AltaEdicionEvento(IControladorEvento c) {
		
		ice = c;
		
		setTitle("Alta edicion de evento");
		setBounds(100, 100, 651, 589);
		getContentPane().setLayout(new CardLayout(0, 0));
		setClosable(true);  
		setMaximizable(true); 
		setIconifiable(true); 
		setResizable(true); 
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);

		
		JPanel listados = new JPanel();
		getContentPane().add(listados, "name_117856210851200");
		
		JLabel lblNewLabel = new JLabel("Selecciona el evento");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setAlignmentX(0.5f);
		
		JLabel lblNewLabel_1 = new JLabel("Selecciona el organizador");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setAlignmentX(0.5f);
		
		comboBoxEventos = new JComboBox<DTEvento>();	
		
		comboBoxOrganizadores = new JComboBox<DTUsuario>();
		
		JLabel lblNewLabel_3 = new JLabel("Nombre");
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		
		JLabel lblNewLabel_3_1 = new JLabel("Sigla");
		
		txtSigla = new JTextField();
		txtSigla.setColumns(10);
		
		JLabel lblNewLabel_3_2 = new JLabel("Ciudad");
		
		txtCiudad = new JTextField();
		txtCiudad.setColumns(10);
		
		JLabel lblNewLabel_3_3 = new JLabel("Pais");
		
		txtPais = new JTextField();
		txtPais.setColumns(10);
		
		JLabel lblNewLabel_3_4 = new JLabel("Fecha de inicio");
		
		JLabel lblNewLabel_3_5 = new JLabel("Fecha de fin");
		
		JLabel lblFechaAlta = new JLabel("Fecha de alta");
		
		
		JPanel panelFecha = new JPanel();

		UtilDateModel model = new UtilDateModel();
		Properties p = new Properties();
		p.put("text.today", "Hoy");
		p.put("text.month", "Mes");
		p.put("text.year", "Año");

		JDatePanelImpl datePanel = new JDatePanelImpl(model, p);
		datePickerIni = new JDatePickerImpl(datePanel, new DateLabelFormatter());
		
		panelFecha.setLayout(new BorderLayout());
		panelFecha.add(datePickerIni, BorderLayout.CENTER);
		
		
		
		UtilDateModel modelFin = new UtilDateModel();
		Properties pFin = new Properties();
		pFin.put("text.today", "Hoy");
		pFin.put("text.month", "Mes");
		pFin.put("text.year", "Año");
		JDatePanelImpl datePanelFin = new JDatePanelImpl(modelFin, pFin);
		datePickerFin = new JDatePickerImpl(datePanelFin, new DateLabelFormatter());
		
		UtilDateModel modelAlta = new UtilDateModel();
		Properties pAlta = new Properties();
		pAlta.put("text.today", "Hoy");
		pAlta.put("text.month", "Mes");
		pAlta.put("text.year", "Año");

		JDatePanelImpl datePanelAlta = new JDatePanelImpl(modelAlta, pAlta);
		datePickerAlta = new JDatePickerImpl(datePanelAlta, new DateLabelFormatter());

		JPanel panelFechaAlta = new JPanel();
		panelFechaAlta.setLayout(new BorderLayout());
		panelFechaAlta.add(datePickerAlta, BorderLayout.CENTER);
		
		listarOrganizadores();
		listarEventos();
		
		JButton btnNewButton = new JButton("Aceptar");
		
		btnNewButton.addActionListener(e -> {
			if( comboBoxEventos.getSelectedIndex() == -1 ||
					comboBoxOrganizadores.getSelectedIndex() == -1 ||
					txtNombre.getText().trim().isEmpty() || 
					txtSigla.getText().trim().isEmpty() ||
					txtCiudad.getText().trim().isEmpty() ||
					txtPais.getText().trim().isEmpty() ||
					datePickerIni.getModel().getValue() == null ||
					datePickerFin.getModel().getValue() == null) {
				JOptionPane.showMessageDialog(this, "No puede haber campos vacios", "Error", JOptionPane.ERROR_MESSAGE);
			}
		      DTEvento eventoSeleccionado = (DTEvento) comboBoxEventos.getSelectedItem();
		      DTUsuario organizadorSeleccionado = (DTUsuario) comboBoxOrganizadores.getSelectedItem();
   
		      String nombreEdicion = txtNombre.getText().trim();
		      String sigla = txtSigla.getText().trim();
		      String ciudad = txtCiudad.getText().trim();
		      String pais = txtPais.getText().trim();
		      String video = txtVideo.getText().trim();
		      
		      Date calInicio = (Date) datePickerIni.getModel().getValue();
		      Date calFin = (Date) datePickerFin.getModel().getValue();
		      Date calAlta = (Date) datePickerAlta.getModel().getValue();
		      
		      if (calInicio.after(calFin)) {
		    	  JOptionPane.showMessageDialog(this, "La fecha de fin debe ser posterior a la de inicio", "Error", JOptionPane.ERROR_MESSAGE);
		          datePickerFin.getModel().setValue(null);
		      } else if (calAlta.after(calInicio)) {
		    	  JOptionPane.showMessageDialog(this, "La fecha de inicio debe ser posterior a la de alta", "Error", JOptionPane.ERROR_MESSAGE);
		          datePickerAlta.getModel().setValue(null);
		      } else if (calAlta.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().isAfter(LocalDate.now())) {
		    	  JOptionPane.showMessageDialog(this, "La fecha de alta debe ser anterior a la de actual", "Error", JOptionPane.ERROR_MESSAGE);
		          datePickerAlta.getModel().setValue(null);
		      } else {
		    	  
			      try {
			    	  ice.altaEdicionEvento(
				            eventoSeleccionado.getNombre(),
				            organizadorSeleccionado.getNickname(),
				            nombreEdicion,
				            sigla,
				            pais,
				            ciudad,
				            calInicio.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
				            calFin.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
				            calAlta.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
				            "",
				            video
				       );
				       JOptionPane.showMessageDialog(this, "Edicion registrada con exito");
				       this.limpiar();
				       setVisible(false);
			      }
			      catch ( EdicionYaExistente ex) {
			    	  JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			      } 
		     }
		});

		
		JButton btnNewButton_1 = new JButton("Cancelar");
		btnNewButton_1.addActionListener(e -> {
			this.limpiar();
		   	setVisible(false);
		});

		
		
		JPanel panelFechaFin = new JPanel();
		panelFechaFin.setLayout(new BorderLayout());
		panelFechaFin.add(datePickerFin, BorderLayout.CENTER);
		
		JLabel lblVideo = new JLabel("Video");
		
		txtVideo = new JTextField();
		txtVideo.setText("");
		txtVideo.setColumns(10);
		
		GroupLayout gl_listados = new GroupLayout(listados);
		gl_listados.setHorizontalGroup(
			gl_listados.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_listados.createSequentialGroup()
					.addContainerGap(173, Short.MAX_VALUE)
					.addGroup(gl_listados.createParallelGroup(Alignment.LEADING)
						.addComponent(comboBoxOrganizadores, GroupLayout.PREFERRED_SIZE, 296, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_listados.createParallelGroup(Alignment.TRAILING)
							.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
							.addComponent(comboBoxEventos, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 296, GroupLayout.PREFERRED_SIZE)))
					.addGap(132))
				.addGroup(gl_listados.createSequentialGroup()
					.addGap(54)
					.addGroup(gl_listados.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_listados.createSequentialGroup()
							.addComponent(lblNewLabel_3_4, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panelFecha, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_listados.createSequentialGroup()
							.addComponent(lblNewLabel_3_5, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panelFechaFin, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_listados.createSequentialGroup()
							.addComponent(lblFechaAlta, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panelFechaAlta, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_listados.createSequentialGroup()
							.addGap(50)
							.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 123, GroupLayout.PREFERRED_SIZE)
							.addGap(32)
							.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 123, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_listados.createSequentialGroup()
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_listados.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_listados.createSequentialGroup()
									.addComponent(lblNewLabel_3_1, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(txtSigla, GroupLayout.PREFERRED_SIZE, 392, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_listados.createSequentialGroup()
									.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, 392, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_listados.createSequentialGroup()
									.addComponent(lblNewLabel_3_2, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(txtCiudad, GroupLayout.PREFERRED_SIZE, 392, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_listados.createSequentialGroup()
									.addComponent(lblNewLabel_3_3, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(txtPais, GroupLayout.PREFERRED_SIZE, 392, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_listados.createSequentialGroup()
									.addComponent(lblVideo, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(txtVideo, GroupLayout.PREFERRED_SIZE, 392, GroupLayout.PREFERRED_SIZE)))))
					.addGap(61))
				.addGroup(gl_listados.createSequentialGroup()
					.addContainerGap(163, Short.MAX_VALUE)
					.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
					.addGap(258))
		);
		gl_listados.setVerticalGroup(
			gl_listados.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_listados.createSequentialGroup()
					.addGap(26)
					.addComponent(lblNewLabel)
					.addGap(18)
					.addComponent(comboBoxEventos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(24)
					.addComponent(lblNewLabel_1)
					.addPreferredGap(ComponentPlacement.UNRELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_listados.createParallelGroup(Alignment.TRAILING, false)
						.addGroup(gl_listados.createSequentialGroup()
							.addComponent(comboBoxOrganizadores, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(77))
						.addGroup(gl_listados.createSequentialGroup()
							.addGroup(gl_listados.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblNewLabel_3)
								.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(18)
							.addGroup(gl_listados.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblNewLabel_3_1)
								.addComponent(txtSigla, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(2)))
					.addGap(18)
					.addGroup(gl_listados.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_3_2)
						.addComponent(txtCiudad, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_listados.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_3_3)
						.addComponent(txtPais, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_listados.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblVideo)
						.addComponent(txtVideo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(20)
					.addGroup(gl_listados.createParallelGroup(Alignment.TRAILING)
						.addComponent(lblNewLabel_3_4)
						.addComponent(panelFecha, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_listados.createParallelGroup(Alignment.TRAILING)
						.addComponent(lblNewLabel_3_5)
						.addComponent(panelFechaFin, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_listados.createParallelGroup(Alignment.TRAILING)
						.addComponent(lblFechaAlta)
						.addComponent(panelFechaAlta, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(30)
					.addGroup(gl_listados.createParallelGroup(Alignment.LEADING)
						.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnNewButton_1, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE))
					.addGap(20))
		);
		listados.setLayout(gl_listados);
		
	}
	
	public void listarOrganizadores() {
		try {
			comboBoxOrganizadores.removeAllItems();
			List<DTUsuario> listOrg = ice.listarOrganizadores();
			if( !listOrg.isEmpty() ) {
				for(DTUsuario org : listOrg ) {
					comboBoxOrganizadores.addItem(org);
				}
			}
			comboBoxOrganizadores.setSelectedIndex(-1);
		}
		catch( UsuarioNoExisteExcepcion e) {
			// Sin organizadores: la lista queda vacía.
		}
	}
	
	public void listarEventos() {
		comboBoxEventos.removeAllItems();
		for(DTEvento evento : ice.listarEventos()) {
				comboBoxEventos.addItem(evento);
		}
		comboBoxEventos.setSelectedIndex(-1);
	}
	
	public void limpiar() {
		txtNombre.setText("");
        txtSigla.setText("");
        txtCiudad.setText("");
        txtPais.setText("");
        datePickerIni.getModel().setValue(null);
        datePickerFin.getModel().setValue(null);
        comboBoxEventos.setSelectedIndex(-1);
        comboBoxOrganizadores.setSelectedIndex(-1);
	}
}
