package operators;

public class ternaryoperator_minimum {

	public static void main(String[] args) {
		
		
		int x=75;
		int y=43;
		int z=34;
		
        int min = (x < y) ? ((x < z) ? x: z) : ((y < z) ? y : z);
        
        System.out.println("The minimum number is : "+min);

	}

}
