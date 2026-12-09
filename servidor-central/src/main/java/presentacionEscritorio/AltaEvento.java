package presentacionEscritorio;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ListSelectionModel;

import excepciones.DatosVacios;
import excepciones.EventoYaExistente;
import servidorcentral.IControladorEvento;

public class AltaEvento extends JInternalFrame {
	

	private static final long serialVersionUID = 1L;
	private JTextField txtSigla;
	private JTextField txtDescripcion;
	private JTextField txtNombre;
	private JList<String> listMostrarCategorias;
	private ArrayList<String> catsSeleccionadas;
	private IControladorEvento contrEv;

	public AltaEvento(IControladorEvento c) {
		
		contrEv = c;
		
		setTitle("Alta Evento");
		setBounds(100, 100, 505, 264);
		setClosable(true);     
	    setMaximizable(true);  
	    setIconifiable(true);  
	    setResizable(true);  
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);

	    
	    catsSeleccionadas = new ArrayList<String>(); 
		
		JLabel lblNewLabel_1 = new JLabel("Sigla");
		
		txtSigla = new JTextField();
		txtSigla.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Descripcion");
		
		txtDescripcion = new JTextField();
		txtDescripcion.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Nombre");
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Categorías");
		
		JButton btnAceptar = new JButton("Aceptar");
		
		JButton btnCancelar = new JButton("Cancelar");
		
		JScrollPane scrollPane = new JScrollPane();
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addContainerGap()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 172, GroupLayout.PREFERRED_SIZE))
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addComponent(lblNewLabel_2)
										.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 68, GroupLayout.PREFERRED_SIZE)
										.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE))
									.addPreferredGap(ComponentPlacement.RELATED)
									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
										.addComponent(txtSigla, GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
										.addComponent(txtNombre, GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
										.addComponent(txtDescripcion, GroupLayout.DEFAULT_SIZE, 379, Short.MAX_VALUE)))))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(124)
							.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 109, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 109, GroupLayout.PREFERRED_SIZE)))
					.addGap(7))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(21)
							.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(22)
							.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)))
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(13)
							.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
						.addGroup(groupLayout.createSequentialGroup()
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(txtDescripcion, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtSigla, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
								.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)))
						.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
					.addGap(15))
		);

		listMostrarCategorias = new JList(contrEv.getCategorias());
		
		listMostrarCategorias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		scrollPane.setViewportView(listMostrarCategorias);
		getContentPane().setLayout(groupLayout);
		
		btnAceptar.addActionListener(e -> {
			
			try {
				catsSeleccionadas =  new ArrayList<String>(listMostrarCategorias.getSelectedValuesList());
				if(txtNombre.getText().trim().isEmpty() 
						|| txtDescripcion.getText().trim().isEmpty() 
						|| txtSigla.getText().trim().isEmpty()
						|| catsSeleccionadas.isEmpty()) throw  new DatosVacios("No puede haber campos vacios");
				contrEv.altaEvento(txtNombre.getText(), txtDescripcion.getText(), "",new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() , txtSigla.getText(), catsSeleccionadas.toArray(new String[0]));
				JOptionPane.showMessageDialog(null, "Evento creado con éxito", "Alta Evento", JOptionPane.INFORMATION_MESSAGE);
				limpiar();
				setVisible(false);	
			}
			catch (DatosVacios | EventoYaExistente ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		
		btnCancelar.addActionListener(e ->{
			limpiar();
			setVisible(false);
		});
	}
	
	
	public void cargarCategorias(){
		listMostrarCategorias.setListData(contrEv.getCategorias());
		listMostrarCategorias.setSelectedIndex(-1);
	}
	
	private void limpiar() {
		txtSigla.setText("");
		txtDescripcion.setText("");
		txtNombre.setText("");
		listMostrarCategorias.clearSelection();
		catsSeleccionadas.clear();
	}
	
}
