package presentacionEscritorio;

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

import excepciones.NombreTipoRegYaExistente;
import types.DTEdicion;
import types.DTEvento;
import servidorcentral.IControladorEvento;

public class AltaTipoRegistro extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;
	private JTextField txtDesc;
	private JTextField txtCosto;
	private JTextField txtCupos;
	private JLabel lblEvento;
	private JLabel lblEdicion;
	private JComboBox<DTEvento> eventos;
	private JComboBox<DTEdicion> ediciones;
	private JLabel lblNombre;
	private JLabel lblDescripcion;
	private JLabel lblCosto;
	private JLabel lblCupos;
	private JButton btnAceptar;
	private JButton btnCancelar;
	
	private IControladorEvento ice;
	
	
	public AltaTipoRegistro(IControladorEvento c) {
		
		ice = c;
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Tipo de Registro");
		
		setBounds(100, 100, 450, 300);
		
		lblEvento = new JLabel("Evento");
		
		lblEdicion = new JLabel("Edicion");
		
		eventos = new JComboBox<DTEvento>();
		
		ediciones = new JComboBox<DTEdicion>();
		
		lblNombre = new JLabel("Nombre");
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		
		lblDescripcion = new JLabel("Descripcion");
		
		txtDesc = new JTextField();
		txtDesc.setColumns(10);
		
		lblCosto = new JLabel("Costo");
		
		txtCosto = new JTextField();
		txtCosto.setColumns(10);
		
		lblCupos = new JLabel("Cupos");
		
		txtCupos = new JTextField();
		txtCupos.setColumns(10);
		
		btnAceptar = new JButton("Aceptar");
		
		btnCancelar = new JButton("Cancelar");
		
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(40)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblCupos)
							.addContainerGap())
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(lblCosto)
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addComponent(lblEvento)
										.addComponent(lblEdicion)
										.addComponent(lblNombre)
										.addComponent(lblDescripcion))
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addGroup(groupLayout.createSequentialGroup()
											.addGap(40)
											.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
												.addComponent(txtDesc, GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
												.addComponent(txtNombre, GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
												.addComponent(txtCosto, GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
												.addComponent(txtCupos, GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)))
										.addGroup(groupLayout.createSequentialGroup()
											.addPreferredGap(ComponentPlacement.RELATED)
											.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
												.addGroup(groupLayout.createSequentialGroup()
													.addComponent(btnAceptar)
													.addPreferredGap(ComponentPlacement.RELATED)
													.addComponent(btnCancelar))
												.addComponent(eventos, 0, 229, Short.MAX_VALUE)
												.addComponent(ediciones, 0, 229, Short.MAX_VALUE))))
									.addGap(37)))
							.addGap(67))))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(25)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(eventos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblEvento))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(ediciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblEdicion))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNombre)
						.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblDescripcion)
						.addComponent(txtDesc, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCosto)
						.addComponent(txtCosto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCupos)
						.addComponent(txtCupos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnAceptar)
						.addComponent(btnCancelar))
					.addContainerGap(26, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);
		
		eventos.addActionListener(e -> {
			if (eventos.getSelectedIndex() != -1) {
				ediciones.removeAllItems();
				DTEvento ev = (DTEvento) eventos.getSelectedItem();
				listarEdiciones(ev.getNombre());
			}
		});
		
		btnAceptar.addActionListener(e -> {
			if(ediciones.getSelectedIndex() == -1 ||
					eventos.getSelectedIndex() == -1 ||
					txtNombre.getText().isEmpty() ||
					txtDesc.getText().isEmpty() ||
					txtCosto.getText().isEmpty() ||
					txtCupos.getText().isEmpty()) {
				JOptionPane.showMessageDialog(this, "No puede haber campos vacios", "Error", JOptionPane.ERROR_MESSAGE);
			}
			String edicion = ((DTEdicion) ediciones.getSelectedItem()).getNombre();
			String nombre = txtNombre.getText();
			String desc = txtDesc.getText();
			float costo = 0;
			int cupos = 0;
			try {
				costo = Float.parseFloat(txtCosto.getText());
				cupos = Integer.parseInt(txtCupos.getText());
				if (cupos < 0) {
					throw new NumberFormatException();
				}
				
				try {
					ice.altaTipoRegistro(edicion, nombre, desc, costo, cupos);
					JOptionPane.showMessageDialog(this, "Tipo de registro registrado con éxito");
				    this.limpiar();
				    setVisible(false);
				}
				catch (NombreTipoRegYaExistente ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
			catch (NumberFormatException ex){
				JOptionPane.showMessageDialog(this, "Los campos Costo y Cupos deben ser numeros positivos" , "Error", JOptionPane.ERROR_MESSAGE);
			}
			
		});
		
		btnCancelar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});

	}
	
	public void cargarEventos() {
		List<DTEvento> evs = ice.listarEventos();
		if (evs != null) {
			for (DTEvento ev : evs) {
				eventos.addItem(ev);
			}
			eventos.setSelectedIndex(-1);
		}
	}
	
	public void listarEdiciones(String nombreEvento) {
		List<DTEdicion> eds = ice.listarEdicionesEvento(nombreEvento);
		if (eds != null) {
			for (DTEdicion ed : eds) {
				ediciones.addItem(ed);
			}
			ediciones.setSelectedIndex(-1);
		}
	}
	
	public void limpiar() {
		eventos.setSelectedIndex(-1);
		ediciones.removeAllItems();
		txtNombre.setText("");
		txtDesc.setText("");
		txtCosto.setText("");
		txtCupos.setText("");

	}
}
