package StringArray;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		
		 int[] arr = {2, 4, 2, 8, 6, 4, 8, 10};
	        int n = arr.length;

	        System.out.print("Original Array: ");
	        for (int num : arr) 
	        {
	            System.out.print(num + " ");
	        }
	        System.out.println();

	       
	        int[] temp = new int[n];
	        int newLength = 0;

	        for (int i = 0; i < n; i++)
	        {
	            boolean isDuplicate = false;

	            
	            for (int j = 0; j < newLength; j++) 
	            {
	                if (arr[i] == temp[j]) 
	                {
	                    isDuplicate = true;
	                    break;
	                }
	            }

	            
	            if (!isDuplicate) 
	            {
	                temp[newLength] = arr[i];
	                newLength++;
	            }
	        }

	        System.out.print("Array after removing duplicates: ");
	        for (int i = 0; i < newLength; i++)
	        {
	            System.out.print(temp[i] + " ");
	        }
		
	}

}
