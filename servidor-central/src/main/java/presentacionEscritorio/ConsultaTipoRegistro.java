package presentacionEscritorio;

import java.awt.Font;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;

import types.DTDetalleTipoRegistro;
import types.DTEdicion;
import types.DTEvento;
import types.DTTipoRegistro;
import servidorcentral.IControladorEvento;

public class ConsultaTipoRegistro extends JInternalFrame {
	private IControladorEvento ice;
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldCupos;
	private JTextField textFieldCosto;
	private JLabel lblEventos;
	private JLabel lblEdiciones;
	private JLabel lblTiposRegistro;
	private JLabel lblDetalle;
	private JLabel lblNombre;
	private JLabel lblCosto;
	private JLabel lblDescripcion;
	private JLabel lblCuposVendidos;
	private JComboBox<DTEvento> eventos;
	private JComboBox<DTEdicion> ediciones;
	private JComboBox<DTTipoRegistro> tiposRegistro;
	private JButton btnCerrar;
	
	private boolean escucha = true;
	
	private static final long serialVersionUID = 1L;
	
	public ConsultaTipoRegistro(IControladorEvento c) {
		ice = c;
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true);
		setBounds(100, 100, 450, 300);
		setTitle("Consulta de Tipo Registro");
		
		lblEventos = new JLabel("Eventos");
		
		eventos = new JComboBox<DTEvento>();
		
		lblEdiciones = new JLabel("Ediciones");
		
		ediciones = new JComboBox<DTEdicion>();
		
		lblTiposRegistro = new JLabel("Tipos de Registro");
		
		tiposRegistro = new JComboBox<DTTipoRegistro>();
		
		lblDetalle = new JLabel("Detalle");
		lblDetalle.setFont(new Font("Tahoma", Font.PLAIN, 12));
		
		lblNombre = new JLabel("Nombre");
		
		textFieldNombre = new JTextField();
		textFieldNombre.setColumns(10);
		textFieldNombre.setEditable(false);
		
		lblDescripcion = new JLabel("Descripción");
		
		textFieldDescripcion = new JTextField();
		textFieldDescripcion.setColumns(10);
		textFieldDescripcion.setEditable(false);
		
		lblCosto = new JLabel("Costo");
		
		lblCuposVendidos = new JLabel("Cupos Vendidos");
		
		textFieldCupos = new JTextField();
		textFieldCupos.setColumns(10);
		textFieldCupos.setEditable(false);
		
		textFieldCosto = new JTextField();
		textFieldCosto.setColumns(10);
		textFieldCosto.setEditable(false);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(29)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(lblDescripcion, GroupLayout.PREFERRED_SIZE, 68, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblNombre, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
								.addComponent(textFieldDescripcion, GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
								.addComponent(textFieldNombre, GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE))
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(lblCuposVendidos)
								.addComponent(lblCosto, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(textFieldCosto, GroupLayout.PREFERRED_SIZE, 77, GroupLayout.PREFERRED_SIZE)
								.addComponent(textFieldCupos, GroupLayout.PREFERRED_SIZE, 77, GroupLayout.PREFERRED_SIZE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(lblEdiciones, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblTiposRegistro)
								.addComponent(lblEventos, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE))
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(ediciones, 0, 290, Short.MAX_VALUE)
								.addComponent(tiposRegistro, 0, 290, Short.MAX_VALUE)
								.addComponent(eventos, 0, 290, Short.MAX_VALUE))))
					.addContainerGap())
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap(201, Short.MAX_VALUE)
					.addComponent(lblDetalle, GroupLayout.PREFERRED_SIZE, 61, GroupLayout.PREFERRED_SIZE)
					.addGap(172))
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap(335, Short.MAX_VALUE)
					.addComponent(btnCerrar)
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(15)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(eventos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblEventos))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(ediciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblEdiciones))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(tiposRegistro, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblTiposRegistro))
					.addGap(17)
					.addComponent(lblDetalle)
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textFieldNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblCosto)
						.addComponent(textFieldCosto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNombre))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(26)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblCuposVendidos)
								.addComponent(textFieldCupos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(textFieldDescripcion, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblDescripcion))))
					.addPreferredGap(ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
					.addComponent(btnCerrar)
					.addContainerGap())
		);
		getContentPane().setLayout(groupLayout);
		
		eventos.addActionListener(e -> {
			if (escucha && eventos.getSelectedIndex() != -1) {
				ediciones.removeAllItems();
				tiposRegistro.removeAllItems();
				DTEvento ev = (DTEvento) eventos.getSelectedItem();
				listarEdiciones(ev.getNombre());

				textFieldNombre.setText("");
				textFieldDescripcion.setText("");
				textFieldCupos.setText("");
				textFieldCosto.setText("");
			}
		});
		
		ediciones.addActionListener(e -> {
			if (escucha && ediciones.getSelectedIndex() != -1) {
				tiposRegistro.removeAllItems();
				DTEdicion ed = (DTEdicion) ediciones.getSelectedItem();
				listarTiposRegistro(ed.getNombre());

				textFieldNombre.setText("");
				textFieldDescripcion.setText("");
				textFieldCupos.setText("");
				textFieldCosto.setText("");
			}
		});
		
		tiposRegistro.addActionListener(e -> {
			if (escucha && tiposRegistro.getSelectedIndex() != -1) {
				DTTipoRegistro dttr = (DTTipoRegistro) tiposRegistro.getSelectedItem();
				mostrarInfo(dttr);
			}
		});
	}
	
	public void listarEventos() {
		escucha = false;
		eventos.removeAllItems();
		List<DTEvento> evs = ice.listarEventos();
		if (evs != null) {
			for (DTEvento ev : evs) {
				eventos.addItem(ev);
			}
			eventos.setSelectedIndex(-1);
		}
		escucha = true;
	}
	
	public void listarEdiciones(String nombreEvento) {
		escucha = false;
		ediciones.removeAllItems();
		List<DTEdicion> eds = ice.listarEdicionesEvento(nombreEvento);
		if (eds != null) {
			for (DTEdicion ed : eds) {
				ediciones.addItem(ed);
			}
			ediciones.setSelectedIndex(-1);
			tiposRegistro.setSelectedIndex(-1);
		}
		escucha = true;
	}
	
	public void listarTiposRegistro(String nombreEdicion) {
		escucha = false;
		List<DTTipoRegistro> eds = ice.listarTiposRegistroEdicion(nombreEdicion);
		if (eds != null) {
			for (DTTipoRegistro ed : eds) {
				tiposRegistro.addItem(ed);
			}
			tiposRegistro.setSelectedIndex(-1);
		}
		escucha = true;
	}
	
	public void mostrarInfo(DTTipoRegistro dttr) {
		escucha = false;
		DTDetalleTipoRegistro DTTipoReg = ice.toDTDetalleTipoRegistro(dttr.getNombre(),dttr.getEdicion());
		textFieldNombre.setText(DTTipoReg.getNombre());
		textFieldDescripcion.setText(DTTipoReg.getDesc());
		textFieldCupos.setText(String.valueOf(DTTipoReg.getVendidos()) + "/" + String.valueOf(DTTipoReg.getCupos()));
		textFieldCosto.setText("$" + DTTipoReg.getCosto());
		escucha = true;
	}
	
	public void limpiar() {
		escucha = false;
		textFieldNombre.setText("");
		textFieldDescripcion.setText("");
		textFieldCupos.setText("");
		textFieldCosto.setText("");
		ediciones.removeAllItems();
		tiposRegistro.removeAllItems();
		escucha = true;
	}
}