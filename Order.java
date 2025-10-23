
import java.util.Scanner;

class Order{
	
	public static void main(String[] args)
	{
		int i, j, temp;
		int [] arr = new int[5];
		
		System.out.println("Enter 5 elements for array: ");
		Scanner sc = new Scanner(System.in);
		
		for(i = 0; i < 5; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		for(i = 0; i < arr.length ; i++)
		{
			for(j = i + 1; j < arr.length; j++)
			{
				if(arr[i] > arr[j])
				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		System.out.println("Ascending order: ");
		for(j =  0; j < arr.length ; j++)
		{
			System.out.println(arr[j] + "");
		}
			
		for(i = 0 ; i < arr.length ; i++)
		{
			for(j = i + 1; j < arr.length; j++)
			{
				if(arr[i] < arr[j])
				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		System.out.println("Descending order: ");
		for(j = 0 ; j < arr.length; j++)
		{
			System.out.println(arr[j] + "");
		}
	}
}