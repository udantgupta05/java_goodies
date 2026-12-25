import java.util.Scanner;

public class Main{
	public static void main(String[] args) {
		
		int a = 20;
		int b = 10;
		int n = 0;
		
		Scanner sc = new Scanner(System.in);
		while(true){
			System.out.println("Operations: ");
			System.out.println("1: Addition\n2: Subtraction\n3: Multiplication\n4: Exit");

		System.out.print("Enter the operation: ");
		n = sc.nextInt();
		
		if (n == 1) {
			int sum = a + b;
			System.out.print("Addition: " + sum);
			System.out.println("\n");
		}

		if (n == 2) {
			int subt = a - b;
			System.out.print("Subtraction: " + subt);
			System.out.println("\n");
		}

		if (n == 3) {
			int mult = a * b;
			System.out.print("Multiplication: " + mult);
			System.out.println("\n");
		}
			if (n == 4) {
			System.out.println("Exiting...");
			break;
		}
	}

}
}
			
		

		