package pctEx24;
import java.util.Scanner;

public class Ex24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        if (numero == 10 || numero == 20) {
            System.out.println("Número especial!");
        } else {
            System.out.println("Número comum.");
        }


	}

}
