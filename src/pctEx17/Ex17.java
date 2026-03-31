package pctEx17;
import java.util.Scanner;


public class Ex17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        if (idade >= 18) {
            System.out.println("É maior de idade");

            if (idade > 60) {
                System.out.println("E é maior que 60 anos");
            } else {
                System.out.println("E não é maior que 60 anos");
            }
        } else {
            System.out.println("É menor de idade");
        }

	}

}
