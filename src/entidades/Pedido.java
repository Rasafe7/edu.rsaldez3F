package entidades;

import java.time.LocalDate;

import controladores.Inicio;
/**
 * Clase dedicada al Pedido y sus atributos.
 * @author Rafacsi1
 */
public class Pedido {
	//Atributos del pedido.
	private int numeroPedido;
	private int idPedido;
	private String nombre;
	private int cantidad;
	private LocalDate fechaEntrega;
	
	//Getters y Setters.
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public LocalDate getFechaEntrega() {
		return fechaEntrega;
	}
	public void setFechaEntrega(LocalDate fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	public int getIdPedido() {
		return idPedido;
	}
	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}
	public int getNumeroPedido() {
		return numeroPedido;
	}
	public void setNumeroPedido(int numeroPedido) {
		this.numeroPedido = numeroPedido;
	}
	@Override
	/**
	 * Método para que el usuario reciba los atributos del pedido 
	 * de una forma adecuada.
	 */
	public String toString() {
		return ".........."+"\n"+"Producto: "+nombre+"\n"+
	"Cantidad: "+cantidad+" unidades"+"\n"+"Fecha entrega: "+fechaEntrega.format(Inicio.fechaFormateada)+"\n";
	}
	
	
	
	
	
	
	
	
	
	
}
