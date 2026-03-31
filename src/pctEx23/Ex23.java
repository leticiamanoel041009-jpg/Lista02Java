package pctEx23;
import java.util.Scanner;



public class Ex23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        if (idade >= 60 || idade < 10) {
            System.out.println("Pode usar atendimento prioritário.");
        } else {
            System.out.println("Não pode usar atendimento prioritário.");
        }


	}

}
