package pctEx21;
import java.util.Scanner;


public class Ex21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        if (idade >= 18 && idade < 70) {
            System.out.println("Pode tirar carteira de motorista.");
        } else {
            System.out.println("Não pode tirar carteira de motorista.");
        }


	}

}
