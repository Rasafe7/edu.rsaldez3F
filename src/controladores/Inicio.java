package controladores;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import entidades.Pedido;
import entidades.Venta;
import servicios.MenuImplementacion;

/**
 * Clase dedicada al control de la aplicacion
 * @author Rafacsi1
 */
public class Inicio {
	
	public static Scanner sc = new Scanner(System.in);
	public static DateTimeFormatter instanteFormateado = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	public static DateTimeFormatter fechaFormateada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	public static DateTimeFormatter fechaFormateadaNombreRuta = DateTimeFormatter.ofPattern("ddMMyyyy");
	public static ArrayList<Venta> listaVentas = new ArrayList<>();
	public static Path rutaFichero = Paths.get("C:\\Users\\Rafacsi1\\Desktop\\3pruebaFicheros-workspace\\edu.rsaldez3F\\");
	public static ArrayList<Pedido> listaPedido = new ArrayList<>();
	
	/**
	 * Método dedicado al inicio y control de la aplicacion.
	 * @param args
	 */
	public static void main(String[] args) {
		
		MenuImplementacion mi = new MenuImplementacion();
		
		
		boolean esCerradoMenu = false;
		byte opcion;
		
		do {
			mi.mostrarMenuYOpciones();
			opcion = mi.recibirOpcionUsuario();
			switch(opcion) {
			case 0:
				esCerradoMenu = true;
				break;
			case 1:
				mi.activarMenuEmpleado();
				break;
			case 2:
				mi.activarMenuGerencia();
				break;
			default:System.out.println("Introduzca una opción válida:");
				break;
					
			}
			
			
		}while(!esCerradoMenu);
		
		
		//Cierre del Scanner(System.in)
		Inicio.sc.close();
	}

	
	
}
