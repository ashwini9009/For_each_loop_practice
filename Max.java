package For_eachLoop;

public class Max {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		int max = 0;
		for (int x : arr) 
		{
			if(max < x)
			{
				max = x;
			}
		}
		System.out.println("Maximum of Array: "+max);
	}

}
