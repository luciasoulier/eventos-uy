package presentacionEscritorio;

import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.LayoutStyle.ComponentPlacement;

import types.DTDetallePatrocinio;
import types.DTEdicion;
import types.DTEvento;
import types.DTPatrocinio;
import servidorcentral.IControladorInstitucion;
import servidorcentral.Factory;

public class ConsultaPatrocinio extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	
	private IControladorInstitucion ici;
	private JLabel lblEvento;
	private JComboBox<DTEvento> eventos;
	private JLabel lblEdicion;
	private JComboBox<DTEdicion> ediciones;
	private JLabel lblPatrocinio;
	private JComboBox<DTPatrocinio> patrocinios;
	private JLabel lblDetalle;
	private JButton btnCerrar;
	private JTextArea detalle;
	private boolean escuchar;

	public ConsultaPatrocinio() {
		
		ici = Factory.getIControladorInstitucion();
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true); 
		
		setTitle("Consulta de patrocinio");
		setBounds(100, 100, 450, 424);
		
		lblEvento = new JLabel("Evento");
		
		eventos = new JComboBox<DTEvento>();
		
		lblEdicion = new JLabel("Edicion");
		
		ediciones = new JComboBox<DTEdicion>();
		
		lblPatrocinio = new JLabel("Patrocinio");
		
		patrocinios = new JComboBox<DTPatrocinio>();
		
		lblDetalle = new JLabel("Detalle");
		
		btnCerrar = new JButton("Cerrar");
		
		detalle = new JTextArea();
		detalle.setEditable(false);
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(47)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblPatrocinio)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(patrocinios, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addComponent(lblEvento)
										.addComponent(lblEdicion))
									.addGap(40)
									.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
										.addComponent(eventos, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(ediciones, 0, 266, Short.MAX_VALUE)))
								.addComponent(btnCerrar, Alignment.TRAILING)
								.addComponent(detalle, GroupLayout.PREFERRED_SIZE, 352, GroupLayout.PREFERRED_SIZE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(186)
							.addComponent(lblDetalle)))
					.addContainerGap(39, Short.MAX_VALUE))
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
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblPatrocinio)
						.addComponent(patrocinios, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(lblDetalle)
					.addGap(18)
					.addComponent(detalle, GroupLayout.PREFERRED_SIZE, 151, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
					.addComponent(btnCerrar)
					.addContainerGap())
		);
		getContentPane().setLayout(groupLayout);

		ediciones.setSelectedIndex(-1);
		patrocinios.setSelectedIndex(-1);
		
		eventos.addActionListener(e -> {
			if (!escuchar || eventos.getSelectedIndex() == -1) return;
			ediciones.removeAllItems();
			patrocinios.removeAllItems();
			detalle.setText("");
			DTEvento ev = (DTEvento) eventos.getSelectedItem();
			listarEdiciones(ev.getNombre());
			ediciones.setSelectedIndex(-1);
		});
		
		ediciones.addActionListener(e2 -> {
			if (!escuchar || ediciones.getSelectedIndex() == -1)return;
				patrocinios.removeAllItems();
				patrocinios.setSelectedIndex(-1);
				detalle.setText("");
				DTEdicion ed = (DTEdicion) ediciones.getSelectedItem();
				if (ed != null)
					listarPatrocinios(ed.getNombre());
		});
		
		patrocinios.addActionListener(e -> {
			if ( !escuchar || patrocinios.getSelectedIndex() == -1) return;
			String evento = ((DTEvento) eventos.getSelectedItem()).getNombre();
			String edicion = ((DTEdicion) ediciones.getSelectedItem()).getNombre();
			String patrocinio = ((DTPatrocinio) patrocinios.getSelectedItem()).getCodigo();
			DTDetallePatrocinio det = ici.consultaPatrocinio(edicion, patrocinio);
			detalle.setText(det.toString());
		});
		
		btnCerrar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
	}
	
	public void listarEventos() {
		escuchar = false;
		eventos.removeAllItems();
		List<DTEvento> evs = ici.listarEventos();
		if (evs != null) {
			for (DTEvento ev : evs) {
				eventos.addItem(ev);
			}
			eventos.setSelectedIndex(-1);
			ediciones.setSelectedIndex(-1);
			patrocinios.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarEdiciones(String nombreEvento) {
		escuchar = false;
		if(eventos.getSelectedIndex()==-1)return;
		List<DTEdicion> eds = ici.listarEdicionesEvento(nombreEvento);
		if (eds != null) {
			for (DTEdicion ed : eds) {
				ediciones.addItem(ed);
			}
			ediciones.setSelectedIndex(-1);
			patrocinios.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarPatrocinios(String nombreEdicion) {
		escuchar = false;
		if(ediciones.getSelectedIndex()==-1)return;
		patrocinios.removeAllItems();
		List<DTPatrocinio> ps = ici.listarPatrociniosEdicion(nombreEdicion);
		if (ps != null) {
			for (DTPatrocinio p : ps) {
				patrocinios.addItem(p);
			}
		}
		patrocinios.setSelectedIndex(-1);
		escuchar = true;
	}
	
	
	public void limpiar() {
		escuchar = false;
		eventos.setSelectedIndex(-1);
		ediciones.removeAllItems();
		patrocinios.removeAllItems();
		detalle.setText("");
		escuchar = true;
	}

	public void mostrarInfo(DTPatrocinio seleccionado) {
		detalle.setText(seleccionado.toString());
	}
}
