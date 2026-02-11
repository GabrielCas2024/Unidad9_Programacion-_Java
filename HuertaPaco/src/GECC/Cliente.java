package GECC;
import java.util.*;
public class Cliente {
	ArrayList<Producto> ListaProd;
	public Cliente() {
		ListaProd=new ArrayList<>();
		
	}
	//Metodos propios de la clase 
	//Metodo que actualiza el stock automaticamente, al momento de utilizarlo
	//baja la cantidad de un producto segun la compra, si no hay disponible salta un msg
	public void buyP(Producto producto,int compra) {
		//Primero revisa si hay productos disponibles
		if(producto.getCantidadDisp()>0) {
			int stockFinal=producto.getCantidadDisp()-compra;
			producto.setCantidadDisp(stockFinal);
			System.out.println("La cantidad disponible es: "+ producto.getCantidadDisp());
		}else {
			System.out.println("Ya no hay stock ");
		}
	}
	//
	public void devolver(Producto producto,int devolver) {
		int stockFinal=producto.cantidadDisp+devolver;
		producto.setCantidadDisp(stockFinal);
		System.out.println("Se ha devuelto: "+ devolver +" Productos");
	}
	
}
