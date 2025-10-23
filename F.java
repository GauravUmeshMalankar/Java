
import java.util.Scanner;

class  F{
	public static void main(String[] args)
	{
		int  n1,n2,n3;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any 3 number: ");
		n1 = sc.nextInt();
		n2 = sc.nextInt();
		n3 = sc.nextInt();

		if(n1 >= n2 && n1 >= n3)
		{
			System.out.println(n1+"is greatest number");
		}
		else if(n2 >= n1 && n2 >= n3)
		{
			System.out.println(n2+"is greatest number");
		}
		else
		{
			System.out.println(n3+"is greatest number");
		}
	}
}