/***
 * Ruben Bernal Ramos, CSI1
 */

package servicios;

/**
 * Implementación de la interfaz operativa de la aplicación
 * rbr - 291025
 */
public class OperativaImplementacion implements OperativaInterfaz{

	/**
	 * Método que recibirá un primer mensaje por el usuario y lo mostrará por pantalla
	 * rbr - 291025
	 */
	public void escribirMensaje1(String mensaje1) {
		
		mensaje1 = "Hola mundo, bienvenido!!!!";
		
		System.out.println(mensaje1);
		
	}

	/**
	 * Método que recibirá un segundo mensaje por el usuario y lo mostrará por pantalla
	 * rbr - 291025
	 */
	public void escribirMensaje2(String mensaje2) {
		
		mensaje2 = "Adiós mundo, hasta pronto!!!!";
		
		System.out.println(mensaje2);
		
	}

}
