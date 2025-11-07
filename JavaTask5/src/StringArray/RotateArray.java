package StringArray;

public class RotateArray {

	public static void main(String[] args) {
		
		int[] arr = {1, 2, 3, 4, 5};
        int k = 2; 

        int n = arr.length;
        int[] rotated = new int[n];

        
        k = k % n;

       
        for (int i = 0; i < n; i++) {
            rotated[(i + k) % n] = arr[i];
        }

       
        System.out.print("Array after rotating to the right by " + k + " positions: ");
        for (int num : rotated) 
        {
            System.out.print(num + " ");
        }
		
	}

}
