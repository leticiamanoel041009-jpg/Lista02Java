package pctEx14;
import java.util.Scanner;

public class Ex14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        if (numero < 0) {
            System.out.println("Negativo");
        } else if (numero == 0) {
            System.out.println("Zero");
        } else {
            System.out.println("Positivo");
        }

        scanner.close();
		

	}

}
