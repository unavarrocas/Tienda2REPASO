package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JTable;

public class VentanaTablaClientes extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTable tablaClientes;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaTablaClientes frame = new VentanaTablaClientes();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaTablaClientes() {
		
        setLocationRelativeTo(null); // Centrar en pantalla
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cerrar esta ventana
		setBounds(100, 100, 700, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		tablaClientes = new JTable();
		contentPane.add(tablaClientes, BorderLayout.CENTER);
		
		tablaClientes.setFillsViewportHeight(true);
		JScrollPane scroll = new JScrollPane(tablaClientes);
		
		contentPane.add(scroll);
		
		setVisible(true);

	}

}
