package view;

import javax.swing.*;
import java.awt.*;

public class VentanaModificarCliente extends JFrame {

    // Etiquetas
    public JLabel lblID = new JLabel("ID Cliente:");
    public JLabel lblNombre = new JLabel("Nombre:");
    public JLabel lblDireccion = new JLabel("Dirección:");
    public JLabel lblCodPostal = new JLabel("Código Postal:");
    public JLabel lblTelefono = new JLabel("Teléfono:");

    // Campos de entrada
    public JTextField txtID = new JTextField(15);
    public JTextField txtNombre = new JTextField(15);
    public JTextField txtDireccion = new JTextField(15);
    public JTextField txtCodPostal = new JTextField(15);
    public JTextField txtTelefono = new JTextField(15);

    // Botones
    public JButton btnModificar = new JButton("Modificar");
    public JButton btnComprobar = new JButton("Comprobar");
    public JButton btnCerrar = new JButton("Cerrar");

    // TextArea para feedback
    public JTextArea txtFeedback = new JTextArea(10, 30);

    public VentanaModificarCliente() {
        setTitle("Modificar cliente");
        setSize(400, 450);
        setLocationRelativeTo(null); // Centrar en pantalla
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cerrar esta ventana

        // Layout principal
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y campos
        gbc.gridx = 0; gbc.gridy = 0; panel.add(lblID, gbc);
        gbc.gridx = 1; panel.add(txtID, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(lblNombre, gbc);
        gbc.gridx = 1; panel.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(lblDireccion, gbc);
        gbc.gridx = 1; panel.add(txtDireccion, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(lblCodPostal, gbc);
        gbc.gridx = 1; panel.add(txtCodPostal, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(lblTelefono, gbc);
        gbc.gridx = 1; panel.add(txtTelefono, gbc);

        // Panel botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        Dimension tamañoBoton = new Dimension(100, 25);
        btnModificar.setPreferredSize(tamañoBoton);
        btnComprobar.setPreferredSize(tamañoBoton);
        btnCerrar.setPreferredSize(tamañoBoton);
        panelBotones.add(btnModificar);
        panelBotones.add(btnComprobar);
        panelBotones.add(btnCerrar);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(panelBotones, gbc);

        // Feedback JTextArea con scroll
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        JScrollPane scroll = new JScrollPane(txtFeedback);
        panel.add(scroll, gbc);

        add(panel);
        setVisible(true);
    }
   
}