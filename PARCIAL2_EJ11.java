import java.util.Scanner;
public class PARCIAL2_EJ11{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int[] numeros = new int[8];
		for (int i = 0; i < 8; i++){
			System.out.print("Ingresa el numero " + (i + 1) + ": ");
			numeros[i] = sc.nextInt();
		}
			System.out.print("Ingresa un numero a buscar: ");
			int buscar = sc.nextInt();

			boolean existe = false;
			for (int n : numeros){
			if (n == buscar){
			existe = true;
			break;
			}
		}
		if (existe)
			System.out.println("El numero SI se encuentra en el arreglo.");
		else
			System.out.println("El numero NO se encuentra en el arreglo.");
	}
}