package servicios;

import controladores.Inicio;
/**
 * Clase dedicada a los menús con los que interactuará el usuario
 * para navegar por la aplicacion y sus métodos.
 * @author Rafacsi1
 */
public class MenuImplementacion implements MenuInterfaz{
	
	@Override
	public void mostrarMenuPedidos() {
	System.out.println("-----Menú-----");
	System.out.println("0) Completar lista.");
	System.out.println("1) Añadir producto.");
	System.out.println("--------------");
	}
	
	@Override
	public void mostrarMenuYOpciones() {
		System.out.println("-----Menú-----");
		System.out.println("0) Cerrar aplicación.");
		System.out.println("1) Acceso menú empleado.");
		System.out.println("2) Acceso menú gerencia.");
		System.out.println("--------------");
	}

	@Override
	public void mostrarMenuGerencia() {
		System.out.println("-----Menú-----");
		System.out.println("0) Cerrar menú.");
		System.out.println("1) Mostrar Ventas del dia.");
		System.out.println("2) Crear pedido.");
		System.out.println("--------------");
	}
	
	@Override
	public void mostrarMenuEmpleado() {
		System.out.println("-----Menú-----");
		System.out.println("0) Cerrar menú.");
		System.out.println("1) Añadir venta.");
		System.out.println("2) Calculo de ventas diario.");
		System.out.println("--------------");
	}
	@Override
	public byte recibirOpcionUsuario() {
		System.out.println("Introduzca una opción:");
		byte opcionUsuario = Inicio.sc.nextByte();
		return opcionUsuario;
	}

	
	/**
	 * Método dedicao al funcionamientodel menú de empleados.
	 */
	public void activarMenuEmpleado() {
		VentaImplementacion vi = new VentaImplementacion();
		boolean esCerradoMenu = false;
		byte opcion;
		
		do {
			mostrarMenuEmpleado();
			opcion = recibirOpcionUsuario();
			switch(opcion) {
			case 0:
				esCerradoMenu = true;
				break;
			case 1:
				vi.añadirVenta();
				break;
			case 2:
				vi.calculoVentasDiario();
				break;
			default: 
				break;
			}
			
		}while(!esCerradoMenu);
	}
	/**
	 * Método dedicao al funcionamientodel menú de gerencia.
	 */
	public void activarMenuGerencia() {
		VentaImplementacion vi = new VentaImplementacion();
		PedidoImplementacion pi = new PedidoImplementacion();
		
		boolean esCerradoMenu = false;
		byte opcion;
		
		do {
			mostrarMenuGerencia();
			opcion = recibirOpcionUsuario();
			switch(opcion) {
			case 0:
				esCerradoMenu = true;
				break;
			case 1:
				vi.mostrarVentas();
				break;
			case 2:
				pi.añadirProducto();
				break;
			default: 
				break;
			}
			
		}while(!esCerradoMenu);
		
	}
	/**
	 * Método dedicao al funcionamientodel menú de pedidos.
	 */
	public void activarMenuPedidos() {
		PedidoImplementacion pi = new PedidoImplementacion();
		
		
		boolean esCerradoMenu = false;
		byte opcion;
		
		do {
			mostrarMenuPedidos();
			opcion = recibirOpcionUsuario();
			switch(opcion) {
			case 0:
				esCerradoMenu = true;
				break;
			case 1:
				pi.añadirProducto();
				break;
			default: 
				break;
			}
			
		}while(!esCerradoMenu);
	}
}
