package introduction;

public class ArraysConcepts2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,4,3,6,5,7};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
				//if(arr[i]%2!=0)
	
			{
				System.out.println(arr[i]);
			}
			else
			{
				System.out.println(arr[i]+"is not multiple of 2");
			}
		}

	}

}
