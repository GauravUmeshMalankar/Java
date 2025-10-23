
import java.util.Scanner;

class E{
	public static void main(String[] args)	
	{
		String str, reverse = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String: ");
		str = sc.nextLine();
		
		int Length = str.length();
		for( int i = (Length-1); i >= 0; --i)
		{
			reverse = reverse + str.charAt(i);
		}
		
		if(str.toLowerCase().equals(reverse.toLowerCase()))
		{
			System.out.println(str + " is a Palindrome");
		}
		else
		{
			System.out.println(str + " is not Palindrome");
		}
	}
}
		