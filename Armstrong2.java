

class Armstrong2{
	public static void main(String[] args)
	{
		int number = 153;
		int num, remainder, result = 0;
		
		num = number;
		while( num != 0)
		{
			remainder = num % 10;
			result += Math.pow(remainder , 3);
			num /= 10;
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