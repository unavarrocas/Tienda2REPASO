package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import dao.ClienteDAO;
import model.Cliente;
import view.VentanaAgregarCliente;
import view.VentanaPrincipal;

public class Controller implements ActionListener {
	
	private ClienteDAO daoCli;
	
	private VentanaPrincipal vp;
	
	public Controller (VentanaPrincipal vp) {
		
		this.daoCli = new ClienteDAO();
		
		this.vp = vp;
		
		// Action listener de botones
		
		this.vp.btnAgregarCliente.addActionListener(this);
		this.vp.btnModificarCliente.addActionListener(this);
		this.vp.btnEliminarCliente.addActionListener(this);
		this.vp.btnMostrarClientes.addActionListener(this);
		this.vp.btnSalir.addActionListener(this);
		
	}

	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == vp.btnAgregarCliente) {
			
			VentanaAgregarCliente ventanaCrear = new VentanaAgregarCliente();
			
		}
		
		if (e.getSource() == vp.btnModificarCliente) {
			
			
			
		}
		
		if (e.getSource() == vp.btnEliminarCliente) {
			
			
			
		}
		
		if (e.getSource() == vp.btnMostrarClientes) {
			
			
			
		}
		
		if (e.getSource() == vp.btnSalir) {
			
			
			
		}
		
	}

}
