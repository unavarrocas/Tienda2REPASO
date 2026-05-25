package view;

import javax.swing.*;
import java.awt.*;

public class VentanaEliminarCliente extends JFrame {

    // Etiquetas
    public JLabel lblID = new JLabel("ID Cliente:");

    // Campos de entrada
    public JTextField txtID = new JTextField(15);

    // Botones
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnBuscar = new JButton("Buscar");
    public JButton btnCerrar = new JButton("Cerrar");

    // TextArea para mensajes
    public JTextArea txtFeedback = new JTextArea(10, 30);

    public VentanaEliminarCliente() {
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

        // Panel botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        Dimension tamañoBoton = new Dimension(100, 25);
        btnEliminar.setPreferredSize(tamañoBoton);
        btnBuscar.setPreferredSize(tamañoBoton);
        btnCerrar.setPreferredSize(tamañoBoton);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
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