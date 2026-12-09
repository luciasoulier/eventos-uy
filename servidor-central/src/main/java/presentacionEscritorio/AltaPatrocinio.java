package presentacionEscritorio;

import java.time.LocalDate;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;

import excepciones.PatrocinioYaExistente;
import excepciones.RegistrosSuperan20;
import types.DTEdicion;
import types.DTEvento;
import types.DTInstitucion;
import types.DTTipoRegistro;
import servidorcentral.NivelPatrocinio;
import servidorcentral.IControladorInstitucion;

public class AltaPatrocinio extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtAporte;
	private JTextField txtCupos;
	private JTextField txtCodigo;
	private JLabel lblEvento;
	private JComboBox<DTEvento> eventos;
	private JLabel lblEdicion;
	private JComboBox<DTEdicion> ediciones;
	private JLabel lblTiposDeRegistro;
	private JComboBox<DTTipoRegistro> tiposRegistro;
	private JLabel lblInstitucion;
	private JComboBox<DTInstitucion> instituciones;
	private JLabel lblNivel;
	private JComboBox<NivelPatrocinio> niveles;
	private JLabel lblAporteEconomico;
	private JLabel lblCuposGratuitos;
	private JLabel lblCodigo;
	private JButton btnAceptar;
	private JButton btnCancelar;
	
	private IControladorInstitucion ici;
	
	private boolean escuchar = true;
	
	public AltaPatrocinio(IControladorInstitucion c) {
		
		ici = c;
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Patrocinio");
        
		setBounds(100, 100, 450, 390);
		
		lblEvento = new JLabel("Evento");
		
		eventos = new JComboBox<DTEvento>();
		
		lblEdicion = new JLabel("Edicion");
		
		ediciones = new JComboBox<DTEdicion>();
		
		lblTiposDeRegistro = new JLabel("Tipos de registro");
		
		tiposRegistro = new JComboBox<DTTipoRegistro>();
		
		lblInstitucion = new JLabel("Institucion");
		
		instituciones = new JComboBox<DTInstitucion>();
		
		lblNivel = new JLabel("Nivel");
		
		niveles = new JComboBox<>(NivelPatrocinio.values());
		
		lblAporteEconomico = new JLabel("Aporte economico");
		
		txtAporte = new JTextField();
		txtAporte.setColumns(10);
		
		lblCuposGratuitos = new JLabel("Cupos gratuitos");
		
		txtCupos = new JTextField();
		txtCupos.setColumns(10);
		
		lblCodigo = new JLabel("Codigo");
		
		txtCodigo = new JTextField();
		txtCodigo.setColumns(10);
		
		btnAceptar = new JButton("Aceptar");
		
		JButton btnCancelar = new JButton("Cancelar");
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(33)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblCodigo)
							.addContainerGap())
						.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblNivel)
									.addContainerGap())
								.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
									.addGroup(groupLayout.createSequentialGroup()
										.addComponent(lblInstitucion)
										.addContainerGap())
									.addGroup(groupLayout.createSequentialGroup()
										.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
											.addComponent(lblTiposDeRegistro)
											.addGroup(groupLayout.createSequentialGroup()
												.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
													.addComponent(lblEvento)
													.addComponent(lblEdicion))
												.addGap(86)
												.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
													.addComponent(eventos, 0, 212, Short.MAX_VALUE)
													.addComponent(ediciones, 0, 212, Short.MAX_VALUE)
													.addGroup(groupLayout.createSequentialGroup()
														.addPreferredGap(ComponentPlacement.RELATED)
														.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
															.addComponent(instituciones, 0, 212, Short.MAX_VALUE)
															.addComponent(tiposRegistro, 0, 212, Short.MAX_VALUE)
															.addComponent(niveles, 0, 212, Short.MAX_VALUE))))
												.addPreferredGap(ComponentPlacement.RELATED)))
										.addContainerGap(61, GroupLayout.PREFERRED_SIZE))))
							.addGroup(groupLayout.createSequentialGroup()
								.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
									.addGroup(Alignment.LEADING, groupLayout.createSequentialGroup()
										.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
											.addComponent(lblAporteEconomico)
											.addComponent(lblCuposGratuitos))
										.addPreferredGap(ComponentPlacement.RELATED)
										.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
											.addComponent(txtCupos, 0, 0, Short.MAX_VALUE)
											.addComponent(txtAporte, GroupLayout.DEFAULT_SIZE, 93, Short.MAX_VALUE)
											.addComponent(txtCodigo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
									.addGroup(groupLayout.createSequentialGroup()
										.addPreferredGap(ComponentPlacement.RELATED)
										.addComponent(btnAceptar)))
								.addPreferredGap(ComponentPlacement.RELATED)
								.addComponent(btnCancelar)
								.addGap(33)))))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(34)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblEvento)
						.addComponent(eventos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblEdicion)
						.addComponent(ediciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTiposDeRegistro)
						.addComponent(tiposRegistro, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblInstitucion)
						.addComponent(instituciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNivel)
						.addComponent(niveles, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblAporteEconomico)
						.addComponent(txtAporte, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCuposGratuitos)
						.addComponent(txtCupos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCodigo)
						.addComponent(txtCodigo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnAceptar)
						.addComponent(btnCancelar))
					.addContainerGap(28, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);
		
		
		niveles.setSelectedIndex(-1);
		
		eventos.addActionListener(e -> {
			if (escuchar && eventos.getSelectedIndex() != -1) {
				ediciones.removeAllItems();
				tiposRegistro.removeAllItems();
				DTEvento ev = (DTEvento) eventos.getSelectedItem();
				listarEdiciones(ev.getNombre());
			}
		});
		
		ediciones.addActionListener(e2 -> {
			if (escuchar && ediciones.getSelectedIndex() != -1) {
				tiposRegistro.removeAllItems();
				DTEdicion ed = (DTEdicion) ediciones.getSelectedItem();
				if (ed != null)
					listarTiposRegistro(ed.getNombre());
			}
		});
		
		btnAceptar.addActionListener(e -> {
			if(!escuchar ) return;
			
			if(eventos.getSelectedIndex()==-1 || 
					ediciones.getSelectedIndex()==-1 || 
					tiposRegistro.getSelectedIndex()==-1 ||
					instituciones.getSelectedIndex()==-1 ||
					txtAporte.getText().isEmpty() || 
					txtCupos.getText().isEmpty() ||
					txtCodigo.getText().isEmpty()) {
				JOptionPane.showMessageDialog(this, "No puede haber campos vacios", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			String evento = ((DTEvento) eventos.getSelectedItem()).getNombre();
			String edicion = ((DTEdicion) ediciones.getSelectedItem()).getNombre();
			String tipoReg = ((DTTipoRegistro) tiposRegistro.getSelectedItem()).getNombre();
			String institucion = ((DTInstitucion) instituciones.getSelectedItem()).getNombre();
			NivelPatrocinio nivel = ((NivelPatrocinio) niveles.getSelectedItem());
			String codigo = txtCodigo.getText();
			
			float aporte = 0;
			int cupos = 0;
			
			try {
				aporte = Float.parseFloat(txtAporte.getText());
				cupos = Integer.parseInt(txtCupos.getText());

				try {
					ici.altaPatrocinio(edicion, institucion, nivel, aporte, tipoReg, cupos, codigo, LocalDate.now());
					JOptionPane.showMessageDialog(this, "Patrocinio registrado con exito");
				
					this.limpiar();
					setVisible(false);
				}   
				catch(PatrocinioYaExistente | RegistrosSuperan20 ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
			catch (NumberFormatException ex){
				JOptionPane.showMessageDialog(this, "Aporte economico y Cupos deben ser numeros", "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		
		btnCancelar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});

	}
	
	public void listarEventos() {
		escuchar = false;
		List<DTEvento> evs = ici.listarEventos();
		if (evs != null) {
			for (DTEvento ev : evs) {
				eventos.addItem(ev);
			}
			eventos.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarEdiciones(String nombreEvento) {
		escuchar = false;
		List<DTEdicion> eds = ici.listarEdicionesEvento(nombreEvento);
		if (eds != null) {
			for (DTEdicion ed : eds) {
				ediciones.addItem(ed);
			}
			ediciones.setSelectedIndex(-1);
			tiposRegistro.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarTiposRegistro(String nombreEdicion) {
		escuchar = false;
		tiposRegistro.removeAllItems();
		List<DTTipoRegistro> trs = ici.listarTiposRegistroEdicion(nombreEdicion);
		if (trs != null) {
			for (DTTipoRegistro tr : trs) {
				tiposRegistro.addItem(tr);
			}
			tiposRegistro.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarInstituciones() {
		escuchar = false;
		List<DTInstitucion> ins = ici.listarInstituciones();
		if (ins != null) {
			for (DTInstitucion in : ins) {
				instituciones.addItem(in);
			}
			instituciones.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void limpiar() {
		escuchar = false;
		eventos.setSelectedIndex(-1);
		ediciones.removeAllItems();
		tiposRegistro.removeAllItems();
		niveles.setSelectedIndex(-1);
		instituciones.setSelectedIndex(-1);
		txtAporte.setText("");
		txtCupos.setText("");
		txtCodigo.setText("");
		escuchar = true;
	}
	
	public void cargarDatos() {
		listarEventos();
		listarInstituciones();
	}

}

