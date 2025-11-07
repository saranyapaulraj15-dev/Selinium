package StringArray;

public class MergeArrays {

	public static void main(String[] args) {
		
		int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        int length1 = arr1.length;
        int length2 = arr2.length;
        int[] merged = new int[length1 + length2];

       
        for (int i = 0; i < length1; i++)
        {
            merged[i] = arr1[i];
        }

        
        for (int i = 0; i < length2; i++) 
        {
            merged[length1 + i] = arr2[i];
        }

        System.out.print("Merged Array: ");
        for (int num : merged) {
            System.out.print(num + " ");
        }

		
	}

}
