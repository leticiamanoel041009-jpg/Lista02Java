package pctEx19;
import java.util.Scanner;


public class Ex19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite a nota do aluno: ");
        double nota = scanner.nextDouble();

        
        if (nota >= 7) {
            System.out.println("Aluno aprovado!");

            
            if (nota > 9) {
                System.out.println("Excelente!");
            }
        } else {
            System.out.println("Aluno reprovado.");
        }

	}

}
