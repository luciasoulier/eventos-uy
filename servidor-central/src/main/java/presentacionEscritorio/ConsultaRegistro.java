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

import types.DTAsistente;
import types.DTRegistro;
import servidorcentral.IControladorUsuario;
import servidorcentral.Factory;

public class ConsultaRegistro extends JInternalFrame {
	private JLabel lblListadoAsistentes;
	private JLabel lblRegistros;
	private JLabel lblTipo;
	private JLabel lblFecha;
	private JLabel lblCosto;
	private JLabel lblAsistente;
	private JLabel lblNickname;
	private JLabel lblNombre;
	private JLabel lblRegistroSeleccionado;
	private JComboBox<DTAsistente> asistentes;
	private JComboBox<DTRegistro> registros;
	private JTextField textNickname;
	private JTextField textNombre;
	private JTextField textFecha;
	private JTextField textTipo;
	private JTextField textCosto;
	private JButton btnCerrar;
	private IControladorUsuario icu;
	
	private boolean escuchar = true;
	
	private static final long serialVersionUID = 1L;

	public ConsultaRegistro() {
		icu = Factory.getIControladorUsuario();
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setClosable(true);
		setBounds(100, 100, 450, 300);
		setTitle("Consulta de Registro");

		
		asistentes = new JComboBox<DTAsistente>();
		
		lblListadoAsistentes = new JLabel("Asistentes");
		lblListadoAsistentes.setFont(new Font("Tahoma", Font.PLAIN, 11));
		
		lblRegistros = new JLabel("Registros usuario");
		lblRegistros.setFont(new Font("Tahoma", Font.PLAIN, 11));
		
		registros = new JComboBox<DTRegistro>();
		
		lblRegistroSeleccionado = new JLabel("Registro");
		lblRegistroSeleccionado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		
		lblAsistente = new JLabel("Asistente:");
		
		lblNickname = new JLabel("Nickname");
		
		lblFecha = new JLabel("Fecha");
		
		textNickname = new JTextField();
		textNickname.setColumns(10);
		textNickname.setEditable(false);
		
		textNombre = new JTextField();
		textNombre.setColumns(10);
		textNombre.setEditable(false);
		
		textFecha = new JTextField();
		textFecha.setColumns(10);
		textFecha.setEditable(false);
		
		lblNombre = new JLabel("Nombre");
		
		lblTipo = new JLabel("Tipo");
		
		textTipo = new JTextField();
		textTipo.setColumns(10);
		textTipo.setEditable(false);
		
		lblCosto = new JLabel("Costo");
		
		textCosto = new JTextField();
		textCosto.setColumns(10);
		textCosto.setEditable(false);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(e -> {
			this.limpiar();
			setVisible(false);
		});
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(Alignment.LEADING, groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(21)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblAsistente)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addGroup(groupLayout.createSequentialGroup()
											.addComponent(lblNickname, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE)
											.addPreferredGap(ComponentPlacement.UNRELATED)
											.addComponent(textNickname, GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE))
										.addGroup(groupLayout.createSequentialGroup()
											.addComponent(lblNombre, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE)
											.addPreferredGap(ComponentPlacement.UNRELATED)
											.addComponent(textNombre))))
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
										.addGroup(groupLayout.createSequentialGroup()
											.addGap(13)
											.addComponent(textTipo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
											.addGap(18)
											.addComponent(textFecha, GroupLayout.PREFERRED_SIZE, 112, GroupLayout.PREFERRED_SIZE))
										.addGroup(Alignment.TRAILING, groupLayout.createSequentialGroup()
											.addGap(41)
											.addComponent(lblTipo, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
											.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
											.addComponent(lblFecha, GroupLayout.PREFERRED_SIZE, 58, GroupLayout.PREFERRED_SIZE)
											.addGap(20)))
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addGroup(groupLayout.createSequentialGroup()
											.addGap(18)
											.addComponent(textCosto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
										.addGroup(Alignment.TRAILING, groupLayout.createSequentialGroup()
											.addPreferredGap(ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
											.addComponent(lblCosto, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
											.addGap(26))))))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(180)
							.addComponent(lblRegistroSeleccionado, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createSequentialGroup()
							.addContainerGap()
							.addComponent(btnCerrar))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(43)
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblListadoAsistentes, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE)
									.addGap(11))
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblRegistros, GroupLayout.PREFERRED_SIZE, 108, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)))
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(registros, 0, 322, Short.MAX_VALUE)
								.addComponent(asistentes, Alignment.TRAILING, 0, 322, Short.MAX_VALUE))))
					.addGap(26))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(22)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblListadoAsistentes)
						.addComponent(asistentes, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(registros, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblRegistros))
					.addGap(19)
					.addComponent(lblRegistroSeleccionado)
					.addGap(12)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblAsistente)
						.addComponent(lblNickname)
						.addComponent(textNickname, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(15)
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblNombre)
								.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblFecha, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblTipo)))
						.addComponent(lblCosto))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textTipo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textFecha, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textCosto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(btnCerrar)
					.addGap(13))
		);
		getContentPane().setLayout(groupLayout);
		
		asistentes.addActionListener(e -> {
			if (!escuchar || asistentes.getSelectedIndex() == -1) return;
			registros.removeAllItems();
			DTAsistente a = (DTAsistente) asistentes.getSelectedItem();
			textNickname.setText("");
			textNombre.setText("");
			textFecha.setText("");
			textTipo.setText("");
			textCosto.setText("");
			listarRegistros(a.getNickname());
		});
		
		registros.addActionListener(e -> {
			if (!escuchar || registros.getSelectedIndex() == -1) return;
			DTRegistro r = (DTRegistro) registros.getSelectedItem();
			mostrarInfo(r.getAsistente().getNickname(), r.getAsistente().getNombre(),r.getTipo());
			
		});
	}
	
	public void listarAsistentes() {
		escuchar = false;
		List<DTAsistente> asists = icu.listarAsistentes();
		if (asists != null) {
			for (DTAsistente a : asists) {
				asistentes.addItem(a);
			}
			asistentes.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void listarRegistros(String nicknameUsuario) {
		escuchar = false;
		List<DTRegistro> regs = icu.listarRegistrosUsuario(nicknameUsuario);
		if (regs != null) {
			for (DTRegistro r : regs) {
				registros.addItem(r);
			}
			registros.setSelectedIndex(-1);
		}
		escuchar = true;
	}
	
	public void mostrarInfo(String nickUsuario, String nombreUsuario,String tipoReg) {
		DTRegistro ddr = icu.getDTRegistroTipo(nickUsuario, tipoReg);
		textNickname.setText(nickUsuario);
		textNombre.setText(nombreUsuario);
		textFecha.setText(ddr.getFecha().toString());
		textTipo.setText(ddr.getTipo());
		textCosto.setText("$ " + String.valueOf(ddr.getCosto()));
	}
	
	public void limpiar() {
		escuchar = false;
		textNickname.setText("");
		textNombre.setText("");
		textFecha.setText("");
		textTipo.setText("");
		textCosto.setText("");
		asistentes.setSelectedIndex(-1);
		registros.removeAllItems();
		escuchar = true;
	}
}
