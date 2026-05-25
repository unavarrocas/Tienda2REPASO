package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	
    public JButton btnAgregarCliente = new JButton("1 - Dar alta cliente");
    public JButton btnModificarCliente = new JButton("2 - Modificar cliente");
    public JButton btnEliminarCliente = new JButton("3 - Eliminar cliente");
    public JButton btnMostrarClientes = new JButton("4 - Visualizar clientes");
    public JButton btnSalir = new JButton("5 - SALIR");


	// Crear la ventana
	public VentanaPrincipal() {
		setTitle("Gestión Tienda - MVC");
		setSize(200, 250);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		setLayout(new BorderLayout(10, 10));
		
		JPanel panelBotones = new JPanel(new GridLayout(5, 1, 10, 10));
		
        // Array de botones
        JButton[] botones = {
            btnAgregarCliente,
            btnModificarCliente,
            btnEliminarCliente,
            btnMostrarClientes,
            btnSalir
        };
        
        Dimension tamañoBoton = new Dimension(150, 30);
        Color[] colores = {
            new Color(135, 206, 250), // azul claro
            new Color(255, 182, 193), // rosa claro
            new Color(144, 238, 144), // verde claro
            new Color(235, 158, 255), // morado claro
            new Color(255, 54, 54),   // rojo claro
        };
        
        // Añadir botones al panel
        for (int i = 0; i < botones.length; i++) {
            JButton b = botones[i];
            b.setPreferredSize(tamañoBoton);
            b.setBackground(colores[i]);
            b.setOpaque(true);
            b.setBorderPainted(true);
            b.setFont(new Font("Arial", Font.PLAIN, 12));
            panelBotones.add(b);
        }
        
        // Centrar panel de botones
        JPanel panelBotonesCentro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBotonesCentro.add(panelBotones);
        
        // Añadir paneles a la ventana
        add(panelBotonesCentro, BorderLayout.CENTER); // botones a la izquierda

        // Hacemos visible la ventana
        setVisible(true);
        
	}

}
