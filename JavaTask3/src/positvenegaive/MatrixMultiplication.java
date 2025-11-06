package positvenegaive;

public class MatrixMultiplication {

	public static void main(String[] args) {
		

		 int rows = 3, cols = 3;

	        
	        int[][] matrix1 = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };

	        
	        int[][] matrix2 = {
	            {7, 8, 9},
	            {1, 2, 3},
	            {4, 5, 6}
	        };

	        
	        int[][] multiply= new int[rows][cols];

	       
	        for (int i = 0; i < rows; i++) 
	        {
	            for (int j = 0; j < cols; j++)
	            {
	            	multiply[i][j] = matrix1[i][j] * matrix2[i][j];
	            }
	        }

	        
	        System.out.println("Multiplication of the two matrices is:");
	        for (int i = 0; i < rows; i++)
	        {
	            for (int j = 0; j < cols; j++)
	            {
	                System.out.print(multiply[i][j] + " ");
	            }
	            System.out.println(); 
	        }
		
		
		
	}

}
