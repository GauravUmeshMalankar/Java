
import java.util.Scanner;
class I{
	public  static void main(String[] args){
		int n1, n2,n3,n4;
		
		System.out.println("Enter any 4 number: ");
		Scanner sc = new Scanner(System.in);
		n1 = sc.nextInt();
		n2 = sc.nextInt();
		n3 = sc.nextInt();
		n4 = sc.nextInt();
		
		if(n1 > n2 && n1 > n3 && n1 > n4)
		{
			System.out.println(n1 + "is greatest number");
		}
		else if(n2 > n1 && n2 > n3 && n2 > n4)
		{
			System.out.println(n2 + "is greatest number");
		}
		else if(n3 > n1 && n3 > n2 && n3 > n4)
		{
			System.out.println(n3 + "is greatest number");
		}
		else
		{
			System.out.println(n4 + "is greatest number");
		}
	}
}