import java.util.Scanner;

class Fact{
	
	public static void main(String[] args)
	{
		int i, fact = 1;
		int num;
		System.out.println("Enter a any Integer number: ");
		Scanner sc = new Scanner(System.in);
		
		num = sc.nextInt();
		
		for(i = 1; i <= num ; i++)
		{
			fact = fact * i;
		}
		
		System.out.println("Factorial of number = "+fact);

	}
}
