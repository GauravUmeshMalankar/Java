
import java.util.Scanner;

class Palindrome{
	public static void main(String[] args)
	{
		
		System.out.println("Enter a string: ");
		Scanner sc = new Scanner(System.in);
		
		String str =  sc.nextLine();
		String rev = "";
		
		int Length = str.length();
		
		for(int i = Length - 1; i >=0 ; --i)
		{
			rev =  rev + str.charAt(i);
		}
		
		if(str.toLowerCase().equals(rev.toLowerCase()))
		{
			System.out.println(str + " Palindrome");
		}
		else{
			System.out.println(str + " Not Palindrome");
		}
	}
}