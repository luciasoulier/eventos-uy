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
import javax.swing.table.DefaultTableModel;

import excepciones.DatosVacios;
import excepciones.EventoYaExistente;
import servidorcentral.IControladorEvento;
import javax.swing.JTable;

public class ConsultaMasVisitados extends JInternalFrame {
	

	private static final long serialVersionUID = 1L;
	private IControladorEvento contrEv;
	private JTable table;

	public ConsultaMasVisitados(IControladorEvento c) {
		
		contrEv = c;
		
		setTitle("Consulta mas visitados");
		setBounds(100, 100, 505, 264);
		setClosable(true);     
	    setMaximizable(true);  
	    setIconifiable(true);  
	    setResizable(true);  
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		
		JLabel lblNewLabel_3 = new JLabel("Nombre del evento");
		
		String[] columnas = {"Puesto","Nombre del Evento", "Visitas"};
		Object[][] datos = {
				{"#1","",""},
				{"#2","",""},
				{"#3","",""},
				{"#4","",""},
				{"#5","",""},
		};
		
		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		
		table = new JTable(model);
		
		JLabel lblNewLabel = new JLabel("Visitas");
		
		JLabel lblNewLabel_1 = new JLabel("Puesto");
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(49)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(table, GroupLayout.PREFERRED_SIZE, 381, GroupLayout.PREFERRED_SIZE)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
							.addGap(82)
							.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(59, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(22)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel)
						.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel_1))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(table, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(110, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);
	}
	
	
	public void cargar() {
        // Los 5 eventos más visitados.
        java.util.List<types.DTEvento> eventos = contrEv.obtenerMasVisitados();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        for (int i = 0; i < 5; i++) {
            if (i < eventos.size()) {
            	types.DTEvento ev = eventos.get(i);
                model.setValueAt("#" + (i + 1), i, 0);
                model.setValueAt(ev.getNombre(), i, 1);
                model.setValueAt(ev.getVisitas(), i, 2);
            } else {
                model.setValueAt("#" + (i + 1), i, 0);
                model.setValueAt("", i, 1);
                model.setValueAt("", i, 2);
            }
        }
    }
}