package pattern;

public class Fulltrainglehollow {
	
	//I=0 j=2   i+j==2    i=1   j=3  j-i==2  i=3   j=1  i-j ==2    i=3   &&  j=3  
		//	I=1  j=1		i=2     j=4	i=4    j=2 
		//	I=2 j=0
	
	public static void main(String[] args) {
		for(int i=0; i<5; i++) {
			for(int j=0; j<5; j++) {
				if((i+j==2)||(i-j==2)||(j-i==2)|| (i==3 && j==3)){
					System.out.print("*");
					
				}else {
					System.out.print(" ");
				}
				
			
			}System.out.println();
		}
		
	}


}
