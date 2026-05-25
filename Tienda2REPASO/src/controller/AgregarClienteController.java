package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import dao.ClienteDAO;
import model.Cliente;
import view.VentanaAgregarCliente;

public class AgregarClienteController implements ActionListener {
	
	private ClienteDAO daoCli;
	
	private VentanaAgregarCliente ventana;
	
	public AgregarClienteController(VentanaAgregarCliente ventana) {
		
		this.daoCli = new ClienteDAO();
		
		this.ventana = ventana;
		
		// Listeners botones
		
		this.ventana.btnAgregar.addActionListener(this);
		this.ventana.btnCerrar.addActionListener(this);
		
	}
	
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == ventana.btnAgregar) {
			
			ArrayList<Cliente> listaCliente = daoCli.getClientes();
			
			Cliente c = new Cliente();
			
			c.setId(ventana.txtID.getText());
			c.setNombre(ventana.txtNombre.getText());
			c.setDireccion(ventana.txtDireccion.getText());
			c.setCodPostal(ventana.txtCodPostal.getText());
			c.setTelefono(ventana.txtTelefono.getText());
			
			
			
		}
		
		if (e.getSource() == ventana.btnCerrar) {
			
			ventana.dispose();
			
		}
		
	}

}
