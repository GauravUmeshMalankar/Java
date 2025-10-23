
import java.util.Scanner;

class Fact2{
	public static void main(String[] args)
	{
		int fact = 1;
		int num;
		System.out.println("Enter any integer number: ");
		
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		
		fact = Factorial(num);
		System.out.println("Factorial of " +num+ "=" +fact);
	}
	
	public  static int Factorial(int n)
	{
		if(n == 0)
		{
		 	return 1;
		}
	
		else
		{
			return (n* Factorial(n - 1));
		}
	}
}