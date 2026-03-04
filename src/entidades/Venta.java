package entidades;

import java.time.LocalDateTime;

import controladores.Inicio;
/**
 * Clase dedicada a la entidad Venta
 * @author Rafacsi1
 */
public class Venta {

	//Atributos de la entidad:
	private double importe;
	private LocalDateTime instanteVenta;
	private int idVenta;
	
	
	//Getters y Setters.
	public double getImporte() {
		return importe;
	}
	public void setImporte(double importe) {
		this.importe = importe;
	}
	public LocalDateTime getInstanteVenta() {
		return instanteVenta;
	}
	public void setInstanteVenta(LocalDateTime instanteVenta) {
		this.instanteVenta = instanteVenta;
	}
	public int getIdVenta() {
		return idVenta;
	}
	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}
	@Override
	/**
	 * Método dedicado a "formatear" los atributos de las ventas.
	 */
	public String toString() {
		return ".........."+"\n"+"Venta número: "+idVenta+"\n"+"Euros: "+importe
				+" euros"+"\n"+"Instante de compra: "+instanteVenta.format(Inicio.instanteFormateado)
				+"\n";
	}
	
	
	
	
	
	
	
}
