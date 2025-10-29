/***
 * Rubén Bernal Ramos, CSI1
 */

package servicios;

/**
 * Implementación de la interfaz del menú de la aplicación
 * rbr - 291025
 */
public class MenuImplementacion implements MenuInterfaz{

	/**
	 * Método que mostrará el menú de la aplicación por pantalla
	 * rbr - 291025
	 */
	public void mostrarMenu() {
		
		System.out.println("---------------------------------------------");
		System.out.println("                      MENÚ                   ");
		System.out.println("---------------------------------------------");
		System.out.println("0. Cerrar el menú                            ");
		System.out.println("1. Escribir primer mensaje                   ");
		System.out.println("2. Escribir segundo mensaje                  ");
		System.out.println("---------------------------------------------");
		System.out.println("Seleccione la opción que desee:              ");
		
	}

}
