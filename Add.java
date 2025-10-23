import java.util.Scanner;


class Add{
	public static void main(String[] args)
	{	
		int a, b, sum;
		System.out.println("Enter any two integer numbers: ");
		Scanner sc =  new Scanner(System.in);
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		sum = sum(a, b);
		System.out.println("Addition: "+ sum);	
	}
	
	public static int sum(int x, int y)
		{
			int sum = x+y;
			return sum;
		}
	
}