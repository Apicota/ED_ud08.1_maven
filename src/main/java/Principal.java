import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		//Mensaje inicial
		System.out.println("Este programa es una utilidad basica para manejar el stock y las ventas de la tienda PCComponentesDAM.");
		System.out.println("El primer componene ya viene creado, vamos a crear el segundo.");
		
		//Declaraciones iniciales
		ComponentePC comp1 = new ComponentePC("HW-1924","Nvidia 5090","GPU",123.6,5,false); //Primer componente ya creado por defecto
		Scanner scanner = new Scanner(System.in);
		
		//Obtener segundo componente de usuario y crear segundo componente
		System.out.println();
		
		System.out.print("Introduce un código de referencia: ");
		String codigoReferencia = scanner.nextLine();
		
		System.out.print("Introduce un modelo: ");
		String modelo = scanner.nextLine();
		
		System.out.print("Introduce una categoria: ");
		String categoria = scanner.nextLine();
		
		System.out.print("Introduce un precio base: ");
		String precioBaseStr = scanner.nextLine();
		double precioBase = Float.parseFloat(precioBaseStr);
		
		System.out.print("Introduce un stock: ");
		String stockStr = scanner.nextLine();
		int stock = Integer.parseInt(stockStr);
		
		System.out.print("Introduce si es reacondicionado (true o false): ");
		String reacondicionadoStr = scanner.nextLine();
		boolean reacondicionado = Boolean.parseBoolean(reacondicionadoStr);
		
		ComponentePC comp2 = new ComponentePC(codigoReferencia,modelo,categoria,precioBase,stock,reacondicionado);
		
		//Mostrar ficha completa
		System.out.println();
		
		System.out.println("Ficha completa de los dos componentes:");
		System.out.println(comp1);
		System.out.println(comp2);
		
		//Control de dulicados
		System.out.println();
		
		if(comp1.equals(comp2)) {
			//Mensaje en caso de dulicados
			System.out.println("Ambos componentes son el mismo.");
		} else {
			//Mensaje en caso de NO dulicados
			System.out.println("Ambos componentes NO son el mismo.");
		}
		
		
		//Simulación de venta
		System.out.println();
		
		System.out.println("Iniciando simulación de venta.");
		
		System.out.print("Introduce cuanta cantidad desas comprar del 2º componente: ");
		String cantidadStr = scanner.nextLine();
		int cantidad = Integer.parseInt(cantidadStr);
		
		if(comp2.procesarVenta(cantidad)) {
			//Mensaje venta correcta
			System.out.println("El pedido ha quedado confirmado.");
		} else {
			//Mensaje venta fallida
			System.out.println("El pedido ha sido cancelado.");
		}
		
		//Final del programa
		System.out.println();
		
		System.out.println("Final del programa alcanzado...");
		scanner.close();
	}

}