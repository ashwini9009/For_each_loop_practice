package For_eachLoop;

public class Even {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6};
		for(int s : arr) 
		{
			if(s % 2 == 0) 
			{
				System.out.println("Number "+s+ " is even");
			}
		}

	}

}
