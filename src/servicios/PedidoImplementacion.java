package servicios;

import java.time.LocalDate;

import controladores.Inicio;
import entidades.Pedido;
/**
 * Clase dedicada a la gestión de los pedidos.
 * @author Rafacsi1
 */
public class PedidoImplementacion {

	/**
	 * Método dedicado a recibir los atributos del nuevo producto
	 * y añadirlo a la lista.
	 */
	public void añadirProducto() {
		Pedido p = new Pedido();
		boolean parar = false;
		int numeroPedido;
		if(Inicio.listaPedido.isEmpty()) {
			numeroPedido= 1;
		}
		else {
		numeroPedido = Inicio.listaPedido.getLast().getNumeroPedido();
		}
		System.out.println("Cuando desee parar escriba 'para' tras añadir el ultimo producto.");
		do {
			p.setNumeroPedido(numeroPedido);
		Inicio.sc.nextLine();
		System.out.println("Introduzca el nombre del producto:");
			String nombreIntroducido = Inicio.sc.nextLine();
			if(nombreIntroducido.equals("para")) {
				break;
			}
			p.setNombre(nombreIntroducido);
			
			System.out.println("Introduzca la cantidad de "+nombreIntroducido+" que quiere pedir");
			int cantidadPedir = Inicio.sc.nextInt();
			p.setCantidad(cantidadPedir);
			
			System.out.println("Introduzca la fecha de llegada deseada (dd/MM/yyyy):");
			String fechaLlegada = Inicio.sc.next();
			LocalDate fecha = LocalDate.parse(fechaLlegada, Inicio.fechaFormateada);
			p.setFechaEntrega(fecha);
			
			int idPedido = (Inicio.listaPedido.isEmpty()) ? 1 : Inicio.listaPedido.getLast().getIdPedido() +1;
			p.setIdPedido(idPedido);
			
			
			System.out.println("Se han añadido "+cantidadPedir+" de "+nombreIntroducido+
					" a la lista.");
			Inicio.listaPedido.add(p);
		}while(!parar);	
		for (Pedido u : Inicio.listaPedido) {
			System.out.println(u.toString());
		}
	}
	/**
	 * Método dedicado a mostrar por consola la lista del pedido
	 * cuando el usuario para 
	 */
	/*
	public void mostrarListadoPedido() {
		System.out.println("Indique el numero del pedido que quiere mostrar:");
		int numeroPedidoMostrar = Inicio.sc.nextInt();
		for (Pedido u : Inicio.listaPedido) {
			if(u.getNumeroPedido() == numeroPedidoMostrar) {
				System.out.println(u.toString());
			}
		}
	}
	*/
}
