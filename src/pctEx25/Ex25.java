package pctEx25;
import java.util.Scanner;


public class Ex25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        if (!(numero == 0)) {
            System.out.println("Número diferente de zero");
        } else {
            System.out.println("Número igual a zero");
        }

	}

}
