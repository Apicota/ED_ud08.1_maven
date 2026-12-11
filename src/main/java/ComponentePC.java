import java.util.Objects;

public class ComponentePC {
	////Atributos
	private String codigoReferencia;
	private String modelo;
	private String categoria;
	private double precioBase; //En euros
	private int stock;
	private boolean reacondicionado;
	
	////Constructores
	//Constructor sin parametros con valores por defecto
	public ComponentePC() {
		this.codigoReferencia = "";
		this.modelo = "";
		this.categoria = "PLACA";
		this.precioBase = 0;
		this.stock = 0;
		this.reacondicionado = false;
	}
	
	//Constructor parametrizado
	public ComponentePC(String codigoReferencia, String modelo, String categoria, double precioBase, int stock, boolean reacondicionado) {
		this.codigoReferencia = codigoReferencia;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precioBase;
		this.stock = stock;
		this.reacondicionado = reacondicionado;
	}
	
	////Metodos
	//Metodo para calcular los meses de duración de la garantia
	public int calcularMesesGarantia() {
		//Calcular garantia base
		int garantia;
		switch(this.categoria) {
			case "CPU":
			case "GPU":
				garantia = 36;
				break;
			case "RAM":
				garantia = 60;
				break;
			case "PLACA":
				garantia = 24;
				break;
			default:
				garantia = 12;
				break;
		}
		
		//Reducir a mitad si componente es reacondicionado
		if(this.reacondicionado) {
			garantia /= 2;
		}
		
		//Devolver garantia calculada
		return garantia;
	}
	
	//Metodo para calcular el precio final con descuentos e IVA
	public double calcularPrecioFinal() {
		//Valor inicial precio final
		double precioFinal = this.precioBase;
		
		//Descuento de 20% si es reacondicionado
		if(this.reacondicionado) {
			precioFinal *= (1 - 0.2);
		}
		
		//Uso ifs consecutivos en vez de usar switch ya que no he podido usar el operador > o >= en el switch
		if(precioFinal > 500) {
			//Descuento de 5% si es mayor a 500€
			precioFinal *= (1 - 0.05);
		} 
		else if (precioFinal >= 200) {
			//Descuento de 2% si esta entre 500-200€ inclusive
			precioFinal *= (1 - 0.02);
		} 
		else if(precioFinal < 50) {
			//Aumento de 5€ si es menor a 50€ por gastos de gestión
			precioFinal += 5;
		}
		
		//Aumento del 21% por IVA
		precioFinal *= (1 + 0.21);
		
		//Devolver precio final calculado
		return precioFinal;
	}
	
	//Metodo para calcular si se puede hacer una venta, si se puede procesarla/confirmala, si no, cancelarla
	public boolean procesarVenta(int cantidad) {
		
		//Error cantidad ilogica y devolver resultado fallido de venta
		if(cantidad <= 0) {
			System.out.println("Error en procesar venta, cantidad introducida menor o igual a 0.");
			return false;
		}
		
		//Error cantidad superior a stock mostrando stock y devolver resultado fallido de venta
		if(cantidad > this.stock) {
			System.out.println("Error en procesar venta, cantidad supera al stock total de " + this.stock + " unidades.");
			return false;
		}
		
		//Ajuste de stock y mensaje de precio total
		this.stock -= cantidad;
		System.out.println("Procesando venta, precio total es " + this.calcularPrecioFinal() +"€.");
		
		//Aviso de stock bajo minimos (muestro el stock actual aunque no se especifica explicitamente en el enunciado)
		if(this.stock < 3) {
			System.out.println("Aviso en procesar venta, stock bajo mínimos (3), stock actual: " + this.stock + " unidades.");
		}
		
		//Devolver resultado correcto de venta
		return true;
	}

	//Metodo que sustituye al equals por defecto
	//Comprueba si dos objetos ComponentePC tienen mismo codigo referencia
	//Generado con source
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ComponentePC otroComPC = (ComponentePC) obj;
		return Objects.equals(this.codigoReferencia, otroComPC.codigoReferencia);
	}

	//Metodo que sustituye al toString por defecto
	//Devuelve todos los atributos y el resultado de los metodos calcularMesesGarantia() y calcularPrecioFinal()
	//Generado con source
	public String toString() {
		return "ComponentePC [codigo de referencia = " + this.codigoReferencia 
				+ ", modelo = " + this.modelo 
				+ ", categoria = " + this.categoria 
				+ ", precio base = " + this.precioBase 
				+ "€, cantidad en stock = " + this.stock 
				+ ", esta reacondicionado = " + this.reacondicionado 
				+ ", meses de garantia = " + this.calcularMesesGarantia() 
				+ ", precio final con IVA (PVP) = " + this.calcularPrecioFinal() + "€]";
	}
	
	
}
