package pctEx18;
import java.util.Scanner;


public class Ex18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        if (num1 > num2) {
            System.out.println("O primeiro número é maior.");
        } else if (num2 > num1) {
            System.out.println("O segundo número é maior.");
        } else {
            System.out.println("Os dois números são iguais.");
        }

	}

}
