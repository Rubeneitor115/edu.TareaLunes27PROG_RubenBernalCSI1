/***
 * Ruben Bernal Ramos, CSI1
 */

package controladores;

import java.util.Scanner;

import servicios.MenuImplementacion;
import servicios.MenuInterfaz;
import servicios.OperativaImplementacion;
import servicios.OperativaInterfaz;

/**
 * Clase controladora de la aplicación
 * rbr - 291025
 */
public class Inicio {

	/**
	 * Método de entrada de la aplicación
	 * rbr - 291025
	 * @param args
	 */
	public static void main(String[] args) {
		
		//Variables
		String mensaje1 = "", mensaje2 = "";
		byte opcion;
		boolean cerrarMenu = false;
		Scanner sc = new Scanner(System.in);
		
		//Instancio las interfaces con sus implementaciones
		MenuInterfaz mi = new MenuImplementacion();		
		OperativaInterfaz oi = new OperativaImplementacion();
		
		do {
			//Muestro el menu por pantalla
			mi.mostrarMenu();
			//Recojo la opción deseada por el usuario
			opcion = sc.nextByte();
			//Accedo a la opción seleccionada
			switch(opcion) {
				case 0: 
					cerrarMenu = true;
					System.out.println("Aplicación cerrada correctamente !!!");
					break;
				case 1:
					oi.escribirMensaje1(mensaje1);
					break;
				case 2:
					oi.escribirMensaje2(mensaje2);
					break;
				default:
					System.err.println("Opción introducida no válida...");
					System.err.println("Inténtelo de nuevo...");
					break;
			}
		}while(!cerrarMenu);

	}

}
