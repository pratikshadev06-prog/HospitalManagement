package pattern;

public class Squarehollow {
	
	
	
	public static void main(String[] args) {
		// row 1  column =1 , row =1  column =2 , row 1 column=3  ,row =1 column ,row=1 column=5
		//row 2   column =1,  row =2  column =5 
		
		//row=5  //column=6  
	
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=5; j++) {
				if(i==1  ||i==5|| j==1 || j==5) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			
			System.out.println(" ");
		}
	}

}
