package GECC;
import java.util.*;
public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double total = 0;
		Fruta manzana= new Fruta("5556","Manzana",3.99,5,true);
		Hortaliza coliflor = new Hortaliza("5589","Coliflor",5.22,6,1.5);
		Cliente arturito = new Cliente();
		arturito.ListaProd.add(coliflor);
		arturito.ListaProd.add(manzana);
		
		do {
		System.out.println("---------- MENU DE GESTION --------------");
		System.out.println("1. Comprar Producto\n"
							+"2. Devolver Producto\n"
							+"3. Pagar\n"
							+ "4. Salir");
		int op=sc.nextInt();
		switch(op) {
		case 1 :
			System.out.println("Cuantos productos desea comprar? ");
			int comprar=sc.nextInt();
			arturito.buyP(coliflor, comprar);
			break;
		case 2 :
			System.out.println("Cuantos productos desea devoler? ");
			int devolver=sc.nextInt();
			arturito.devolver(coliflor, devolver);
			break;
		case 3 :
			coliflor.toString();
			for(Producto s : arturito.ListaProd) {
				total=s.precioB;
			}
			System.out.println("Total:"+total);
			break;
		case 4 :
			System.out.println("Saliendo");
			break;
			default:
				System.out.println("Opcion invalida");
				break;
		}
		
			
		}while(!sc.hasNextInt());

	}

}
