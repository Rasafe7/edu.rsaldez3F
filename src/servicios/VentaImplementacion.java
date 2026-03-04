package servicios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;

import controladores.Inicio;
import entidades.Venta;
/**
 * Clase dedicada a la gention de las ventas
 * @author Rafacsi1
 */
public class VentaImplementacion {

	/**
	 * Metodo para registrar una nueva venta
	 */
	public void añadirVenta() {
		
		Venta v = new Venta();
		
		System.out.println("Introduzca el importe de la venta (,)");
		double importeIntroducido = Inicio.sc.nextDouble();
		v.setImporte(importeIntroducido);
		
		int idVenta = (Inicio.listaVentas.isEmpty()) ? 1 : Inicio.listaVentas.getLast().getIdVenta() +1;
		v.setIdVenta(idVenta);
		
		v.setInstanteVenta(LocalDateTime.now());
		
		
		Inicio.listaVentas.add(v);
		System.out.println("Se ha registrado la venta correctamente");
		
		
	}
	/**
	 * Metodo para el calculo de las ventas en una fecha proporcionada
	 * por el susuario
	 */
	public void calculoVentasDiario() {
		System.out.println("Introduzca la fecha (dd/mm/yyyy):");
		
		try{
		String fechaIntroducida = Inicio.sc.next();
		LocalDate fechaComprobar = LocalDate.parse(fechaIntroducida, Inicio.fechaFormateada);
		double totalAux = 0;
		for (Venta u : Inicio.listaVentas) {
			if (u.getInstanteVenta().format(Inicio.fechaFormateada).equals(fechaComprobar.format(Inicio.fechaFormateada))) {
				totalAux = totalAux + u.getImporte();
			}
		}
		//Calculo del tiempo transcurrido entre la primera venta y la ultima.
		int horas1 = Inicio.listaVentas.getFirst().getInstanteVenta().getHour();
		int minutos1 = Inicio.listaVentas.getFirst().getInstanteVenta().getMinute();
		int segundos1 = Inicio.listaVentas.getFirst().getInstanteVenta().getSecond();
		int horas2 = Inicio.listaVentas.getLast().getInstanteVenta().getHour();
		int minutos2 = Inicio.listaVentas.getLast().getInstanteVenta().getMinute();
		int segundos2 = Inicio.listaVentas.getLast().getInstanteVenta().getSecond();
		
		int diferenciaHoras = horas2 - horas1;
		int diferenciaMinutos = minutos2 - minutos1;
		int diferenciaSegundos = segundos2 - segundos1;
		
		System.out.println("Total ventas: "+totalAux+" euros.");
		System.out.println("Tiempo transcurrido: "+diferenciaHoras+" horas "+diferenciaMinutos+
				" minutos "+diferenciaSegundos+" segundos.");
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
	/**
	 * Metodo para mostrar las ventas.
	 */
	public void mostrarVentas() {
		System.out.println("Introduzca la fecha a filtrar (dd/mm/yyyy)");
		
		try{
		String fechaUsuario = Inicio.sc.next();
		LocalDate fechaFiltrar = LocalDate.parse(fechaUsuario, Inicio.fechaFormateada);
		boolean econtradoVentas = false;
		for (Venta u : Inicio.listaVentas) {
			if(u.getInstanteVenta().format(Inicio.fechaFormateada).equals(fechaFiltrar.format(Inicio.fechaFormateada))) {
				econtradoVentas = true;
				try {
				
					String ruta = ("C:\\Users\\Rafacsi1\\Desktop\\3pruebaFicheros-workspace\\edu.rsaldez3F\\ficheros\\"+fechaFiltrar.format(Inicio.fechaFormateadaNombreRuta)+".txt");		
					Path rutaFinal = Paths.get(ruta);
					Files.write(rutaFinal, "".getBytes(), StandardOpenOption.CREATE);
					Files.write(rutaFinal, u.toString().getBytes(), StandardOpenOption.APPEND);
				}catch(IOException e) {
					System.out.println("Error: "+e.getMessage());
				}
			}
		}
		System.out.println("Se ha generado el archivo "+fechaFiltrar.format(Inicio.fechaFormateadaNombreRuta)+".txt");

		if (!econtradoVentas) {
			System.out.println("No se realizaron ventas ese dia.");
		}
		
		
		
		}catch(Exception e) {
		System.out.println("Error: "+ e.getMessage());	
		}
	}
	
	
	
	
}