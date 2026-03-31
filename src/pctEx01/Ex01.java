package pctEx01;
import java.util.Scanner;


public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		int num = scanner.nextInt ();
		
		if (num > 20) {
			System.out.println("O numero é maior que 20");
		}else {
			System.out.println("O numero não é maior que 20");
			
		}		

	}

}
