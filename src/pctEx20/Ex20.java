package pctEx20;
import java.util.Scanner;

public class Ex20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Pedindo a idade
        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        // Verificando se é maior de idade
        if (idade >= 18) {
            System.out.println("Maior de idade.");

            // Verificando aposentadoria
            if (idade >= 65) {
                System.out.println("Já pode se aposentar.");
            } else {
                System.out.println("Ainda não pode se aposentar.");
            }
        } else {
            System.out.println("Menor de idade.");

        }
	}
}
