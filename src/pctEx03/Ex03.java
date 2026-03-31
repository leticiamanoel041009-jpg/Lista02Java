package pctEx03;
import java.util.Scanner;


public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um número: ");
		int num = scanner.nextInt();
		
		if (num < 100) {
			System.out.println("O número é menor que 100 ");
		}else {
			System.out.println("O número não é menor que 100 ");
			
		}
	}

}
