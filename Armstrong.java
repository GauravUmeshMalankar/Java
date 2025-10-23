

class Armstrong{
	public static void main(String[] args)
	{
		int number = 153;
		int originalnumber, remainder, result = 0;
		
		originalnumber = number;
		while(originalnumber != 0)
		{
			remainder = originalnumber % 10;
			result += Math.pow(remainder, 3);
			originalnumber /=  10;
		}
	
		if(result == number)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not Armstrong");
		}
	}
}