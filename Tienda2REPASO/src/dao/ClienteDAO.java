package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Cliente;

public class ClienteDAO {
	
	public ArrayList<Cliente> getClientes () {
		
		ArrayList<Cliente> lista = new ArrayList<>();
		
		String sql = "SELECT * FROM clientes";
		
		try (Connection con = Conexion.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery(sql)) {
			
			while (rs.next()) {
				
				Cliente c = new Cliente();
				
				c.setId(rs.getString("id"));
				c.setNombre(rs.getString("nombre"));
				c.setDireccion(rs.getString("direccion"));
				c.setCodPostal(rs.getString("codPostal"));
				c.setTelefono(rs.getString("telefono"));
				
				lista.add(c);
				
			}
			
		} catch (SQLException e) {
			
			System.out.println("ERROR -> Metodo getClientes(Cliente) ha fallado: " + e.getMessage());
			
		}
		
		return lista;
		
	}
	
	public boolean crearCliente (Cliente c) {
		
		boolean creado = false;
		
		String sql = "INSERT INTO clientes VALUES (?,?,?,?,?)";
		
		try (Connection con = Conexion.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)) {
			
			
			
		} catch (SQLException e) {
			
			System.out.println("ERROR -> Metodo crearCliente(Cliente) ha fallado: " + e.getMessage());
			
		}
		
		return creado;
		
	}

}
