package model;

public class Pedido {
	
	private int id;
	private String idCliente;
	private String fecha;
	private String codPostal;
	
	// CONSTRUCTORES
	
	public Pedido() {
	
	}

	public Pedido(int id, String idCliente, String fecha, String codPostal) {
		this.id = id;
		this.idCliente = idCliente;
		this.fecha = fecha;
		this.codPostal = codPostal;
	}
	
	// GETTERS Y SETTERS

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getCodPostal() {
		return codPostal;
	}

	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}

	// toString
	
	@Override
	public String toString() {
		return "Pedido [id=" + id + ", idCliente=" + idCliente + ", fecha=" + fecha + ", codPostal=" + codPostal + "]";
	}
	
}
