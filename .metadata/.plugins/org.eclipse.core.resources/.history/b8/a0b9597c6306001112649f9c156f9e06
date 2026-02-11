package GECC;

public class Hortaliza extends Producto {

	private double peso;
	
	public Hortaliza(String id, String nombre, double precioB, int cantidadDisp,double peso) {
		super(id, nombre, precioB, cantidadDisp);
		this.peso=peso;
	}
	
	//Metodo que aniade un 10% al precio base
	public double calcularPrecio(double precioB) {
		final double iva=0.10;
		double precioFinal=precioB+(precioB*iva);
		this.precioB=precioFinal;
		return precioB;
	}

	@Override
	public String toString() {
		return "Hortalizas de temporada "+this.toString()+" [peso=" + peso + "]";
	}
	
}
