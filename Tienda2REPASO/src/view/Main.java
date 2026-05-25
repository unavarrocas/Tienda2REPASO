package view;

import controller.Controller;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Se llama a la ventana principal
		VentanaPrincipal vp = new VentanaPrincipal();
		
		// Se llama al controller principal
		new Controller(vp);

	}

}