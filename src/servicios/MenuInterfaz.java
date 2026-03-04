package servicios;
/**
 * Interfaz dedicada a definir los metodos relacionados con las opciones de 
 * los menús y recibir la opcion del usuario
 * @author Rafacsi1
 */
public interface MenuInterfaz {

	/**
	 * Método que muestra por consola el menu principal y sus opciones.
	 */
	public void mostrarMenuYOpciones();
	/**
	 * Método que muestra por consola el menu de gerencia y sus opciones.
	 */
	public void mostrarMenuGerencia();
	/**
	 * Método que muestra por consola el menu de empleado y sus opciones.
	 */
	public void mostrarMenuEmpleado();
	/**
	 * Método dedicado a recibir la opcion del usuario y devolverla en tipo byte.
	 * @return
	 */
	public byte recibirOpcionUsuario();
	/**
	 * Método que muestra por consola el menu de pedidos y sus opciones.
	 */
	public void mostrarMenuPedidos();
}
