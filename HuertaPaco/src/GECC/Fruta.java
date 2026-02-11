package GECC;

public class Fruta extends Producto {
	private boolean organica;
	
	public Fruta(String id, String nombre, double precioB, int cantidadDisp,boolean organica) {
		super(id, nombre, precioB, cantidadDisp);
		this.organica=organica;
	}

	//Se le aniade un 4% de iva al precio base 
	public double calcularPrecio(float precioB) {
		final double iva=0.4;
		double precioFinal=precioB+(precioB*iva);
		this.precioB=precioFinal;
		return precioB;
	}

	@Override
	public String toString() {
		return "Fruta fresca "+this.toString()+"[organica=" + organica + "]";
	}
	
	
}
