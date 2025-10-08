import java.util.Scanner;
public class EvenOddChecker {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int a = sc.nextInt();
		if (a % 2 == 0) {
			System.out.print(a +" is an even number.");
		} else {
			System.out.print(a + " is an odd number");
		}
		
	}

    
    
    
    
}