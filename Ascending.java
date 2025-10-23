
class Ascending{
		public static void main(String[] args){
			int i, j , temp ;
			
			int[] arr = new int[]{5,3,26,7,9};
			

			for(i = 0; i < arr.length; i++)
			{
				for(j = i+1; j <arr.length; j++)
				{
					if(arr[i] < arr[j])
					{
						temp = arr[i];
						arr[i] =  arr[j];
						arr[j] =  temp;
					}
				}
			}
			
			System.out.println("Descending order elements: ");
			for ( i = 0; i < arr.length; i++)
			{
				System.out.println(arr[i] + " ");
			}
		}

}