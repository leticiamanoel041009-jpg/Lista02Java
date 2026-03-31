package pctEx16;
import java.util.Scanner;


public class Ex16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = scanner.nextDouble();

        if (numero > 0) {
            System.out.println("O número é positivo");

            if (numero > 50) {
                System.out.println("E é maior que 50");
            } else {
                System.out.println("E não é maior que 50");
            }
        } else {
            System.out.println("O número não é positivo");
        }


	}

}
