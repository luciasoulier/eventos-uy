package presentacionEscritorio;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;

import excepciones.NombreInstitucionYaExistente;
import servidorcentral.IControladorInstitucion;
import servidorcentral.Factory;

public class AltaInstitucion extends JInternalFrame {

    private static final long serialVersionUID = 1L;
    private JTextField txtNombre;
    private JTextArea txtDesc;
    private JTextField txtWeb;
    private IControladorInstitucion icInstitucion;

    public AltaInstitucion() {
        setTitle("Alta Institución");
        setBounds(100, 100, 406, 338);
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setResizable(true);
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);


        icInstitucion = Factory.getIControladorInstitucion();

        JPanel panel = new JPanel();

        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField();
        txtNombre.setColumns(20);

        JLabel lblDescripcion = new JLabel("Descripción:");
        txtDesc = new JTextArea(4, 20);
        JScrollPane scrollDesc = new JScrollPane(txtDesc);

        JLabel lblWeb = new JLabel("Sitio Web:");
        txtWeb = new JTextField();
        txtWeb.setColumns(20);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDesc.getText().trim();
            String web = txtWeb.getText().trim();

            if(nombre.isEmpty() || descripcion.isEmpty() || web.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                icInstitucion.altaInstitucion((String) nombre, descripcion, web, "");
                JOptionPane.showMessageDialog(this, "Institución dada de alta con éxito");
                limpiar();
                setVisible(false);
            } catch (NombreInstitucionYaExistente ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> {
            limpiar();
            setVisible(false);
        });


        GroupLayout gl_panel = new GroupLayout(panel);
        gl_panel.setHorizontalGroup(
        	gl_panel.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_panel.createSequentialGroup()
        			.addGap(30)
        			.addGroup(gl_panel.createParallelGroup(Alignment.TRAILING)
        				.addGroup(gl_panel.createSequentialGroup()
        					.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
        					.addGap(20)
        					.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
        				.addGroup(gl_panel.createSequentialGroup()
        					.addComponent(lblNombre)
        					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        					.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE))
        				.addGroup(gl_panel.createSequentialGroup()
        					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
        						.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
        							.addComponent(lblDescripcion)
        							.addPreferredGap(ComponentPlacement.RELATED))
        						.addGroup(gl_panel.createSequentialGroup()
        							.addComponent(lblWeb)
        							.addGap(12)))
        					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING, false)
        						.addComponent(txtWeb)
        						.addComponent(scrollDesc, GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))))
        			.addContainerGap(50, Short.MAX_VALUE))
        );
        gl_panel.setVerticalGroup(
        	gl_panel.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_panel.createSequentialGroup()
        			.addGap(30)
        			.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblNombre)
        				.addComponent(txtNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
        				.addGroup(gl_panel.createSequentialGroup()
        					.addGap(20)
        					.addComponent(lblDescripcion))
        				.addGroup(gl_panel.createSequentialGroup()
        					.addPreferredGap(ComponentPlacement.UNRELATED)
        					.addComponent(scrollDesc, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)))
        			.addGap(22)
        			.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblWeb)
        				.addComponent(txtWeb, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(40)
        			.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
        				.addComponent(btnAceptar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
        				.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        			.addContainerGap(57, Short.MAX_VALUE))
        );
        panel.setLayout(gl_panel);
        gl_panel.setAutoCreateGaps(true);
        gl_panel.setAutoCreateContainerGaps(true);

        getContentPane().add(panel);
    }

    private void limpiar() {
        txtNombre.setText("");
        txtDesc.setText("");
        txtWeb.setText("");
    }
}
