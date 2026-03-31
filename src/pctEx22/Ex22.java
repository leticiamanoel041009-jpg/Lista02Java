package pctEx22;
import java.util.Scanner;


public class Ex22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = scanner.nextDouble();

        System.out.print("Digite a frequência do aluno (%): ");
        double frequencia = scanner.nextDouble();

        if (nota >= 6 && frequencia >= 75) {
            System.out.println("Aluno aprovado.");
        } else {
            System.out.println("Aluno reprovado.");
        }


	}


	}

