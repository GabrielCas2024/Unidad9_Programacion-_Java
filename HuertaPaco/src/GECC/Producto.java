package GECC;

public class Producto {
	protected String id,nombre;
	protected double precioB;
	protected int cantidadDisp;
	
	public Producto(String id,String nombre,double precioB, int cantidadDisp) {
		this.id=id;
		this.nombre=nombre;
		this.precioB=precioB;
		this.cantidadDisp=cantidadDisp;
	}

	public int getCantidadDisp() {
		return cantidadDisp;
	}

	public void setCantidadDisp(int cantidadDisp) {
		this.cantidadDisp = cantidadDisp;
	}

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", precioB=" + precioB + "]";
	}
	
	
}
