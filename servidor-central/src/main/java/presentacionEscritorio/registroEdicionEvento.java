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
import javax.swing.LayoutStyle.ComponentPlacement;

import excepciones.AsistenteYaRegistrado;
import excepciones.CodigoInvalido;
import excepciones.NoMasCupos;
import excepciones.NoMasCuposPatrocinio;
import types.DTAsistente;
import types.DTEdicion;
import types.DTEvento;
import types.DTTipoRegistro;
import servidorcentral.IControladorUsuario;



public class registroEdicionEvento extends JInternalFrame {

	private JLabel lblEvento;
	private JComboBox<DTEvento> eventos;
	private JLabel lblEdicion;
	private JComboBox<DTEdicion> ediciones;
	private JLabel lblTipoDeRegistro;
	private JComboBox<DTTipoRegistro> tiposRegistro;
	private JLabel lblAsistente;
	private JComboBox<DTAsistente> asistentes;
	private JButton btnAceptar;
	private JButton btnCancelar;
	
	private IControladorUsuario icu;
	
	private boolean escuchar = true;

	
	private static final long serialVersionUID = 1L;


	public registroEdicionEvento(IControladorUsuario c) {
		
		icu = c;
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true); 
        setTitle("Registro a Edicion de Evento");
        
		setBounds(100, 100, 450, 300);
		
		lblEvento = new JLabel("Evento");
		
		eventos = new JComboBox<DTEvento>();
		
		lblEdicion = new JLabel("Edicion");
		
		ediciones = new JComboBox<DTEdicion>();
		
		lblTipoDeRegistro = new JLabel("Tipo de registro");
		
		tiposRegistro = new JComboBox<DTTipoRegistro>();
		
		lblAsistente = new JLabel("Asistente");
		
		asistentes = new JComboBox<DTAsistente>();
		
		btnAceptar = new JButton("Aceptar");
		
		btnCancelar = new JButton("Cancelar");
		
		btnCancelar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(29)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblEvento, GroupLayout.PREFERRED_SIZE, 58, GroupLayout.PREFERRED_SIZE)
							.addGap(40))
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(lblTipoDeRegistro)
								.addComponent(lblEdicion, GroupLayout.PREFERRED_SIZE, 63, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblAsistente))
							.addGap(22)))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(asistentes, 0, 182, Short.MAX_VALUE)
						.addComponent(tiposRegistro, 0, 182, Short.MAX_VALUE)
						.addComponent(eventos, 0, 182, Short.MAX_VALUE)
						.addComponent(ediciones, 0, 225, Short.MAX_VALUE))
					.addGap(80))
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap(228, Short.MAX_VALUE)
					.addComponent(btnAceptar)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(btnCancelar)
					.addGap(50))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(29)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(lblEvento)
						.addComponent(eventos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(18)
							.addComponent(lblEdicion))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(13)
							.addComponent(ediciones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(tiposRegistro, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblTipoDeRegistro))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(asistentes, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblAsistente))
					.addGap(33)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnAceptar)
						.addComponent(btnCancelar))
					.addContainerGap(48, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);
		
		
		eventos.addActionListener(e -> {
			if(!escuchar || eventos.getSelectedIndex() == -1)return;
			if (eventos.getSelectedIndex() != -1) {
				ediciones.removeAllItems();
				tiposRegistro.removeAllItems();
				DTEvento ev = (DTEvento) eventos.getSelectedItem();
				listarEdiciones(ev.getNombre());
			}
		});
		
		ediciones.addActionListener(e2 -> {
			if(!escuchar)return;
			if (ediciones.getSelectedIndex() != -1) {
				tiposRegistro.removeAllItems();
				DTEdicion ed = (DTEdicion) ediciones.getSelectedItem();
				if (ed != null)
					listarTiposRegistro(ed.getNombre());
			}
		});
		
		btnAceptar.addActionListener(e -> {
			if(!escuchar)return;
			if (eventos.getSelectedItem() == null || ediciones.getSelectedItem() == null || tiposRegistro.getSelectedItem() == null || asistentes.getSelectedItem() == null) {
				JOptionPane.showMessageDialog(this, "No se Aceptan Campos Vacios", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			try {
				String evento = ((DTEvento) eventos.getSelectedItem()).getNombre();
				String edicion = ((DTEdicion) ediciones.getSelectedItem()).getNombre();
				String tipoReg = ((DTTipoRegistro) tiposRegistro.getSelectedItem()).getNombre();
				String asistente = ((DTAsistente) asistentes.getSelectedItem()).getNickname();
				
				icu.altaRegistro(evento, edicion, tipoReg, asistente, LocalDate.now(), "");
				JOptionPane.showMessageDialog(this, "Usuario registrado a la edicion con éxito");
			    this.limpiar();
			    setVisible(false);
			}
			catch(AsistenteYaRegistrado | NoMasCupos | CodigoInvalido ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			} catch (NoMasCuposPatrocinio e1) {
				// No ocurre: el administrador no usa códigos de patrocinio.
			}
		});

	}
	
	public void listarEventos() {
		escuchar = false;
		List<DTEvento> evs = icu.listarEventos();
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
		List<DTEdicion> eds = icu.listarEdicionesEvento(nombreEvento);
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
		List<DTTipoRegistro> trs = icu.listarTipoRegistroEdicion(nombreEdicion);
		if (trs != null) {
			for (DTTipoRegistro tr : trs) {
				tiposRegistro.addItem(tr);
			}
			tiposRegistro.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarAsistentes() {
		escuchar = false;
		asistentes.removeAllItems();
		List<DTAsistente> asis = icu.listarAsistentes();
		if (asis != null) {
			for (DTAsistente asi : asis) {
				asistentes.addItem(asi);
			}
			asistentes.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void cargarDatos(){
		escuchar = false;
		listarEventos();
		listarAsistentes();
		escuchar = true;
	}
	
	public void limpiar() {
		escuchar = false;
		eventos.setSelectedIndex(-1);
		ediciones.removeAllItems();
		tiposRegistro.removeAllItems();
		asistentes.setSelectedIndex(-1);
		escuchar = true;
	}
}
