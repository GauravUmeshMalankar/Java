// Palindrome
class C{
	
	public static void main(String[] args){
		String str = "maakf";
		String reverseStr = "" ;
		
		int strLength = str.length();
		
		for( int i= (strLength-1); i>=0 ; --i )
		{
			reverseStr = reverseStr + str.charAt(i);
		}
		
		if(str.toLowerCase().equals(reverseStr.toLowerCase()))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}
}
