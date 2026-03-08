package pattern;

public class Bighollowtraingle {
	
	
	public static void main(String[] args) {
	//	Section =1            section 2	section 3        section 4 
		//		i=0  j=4		i=5 j=1		i=1  j=5		i=5  j=7 
			//	i=1  j=3		i=6 j=2		i=2 j=6		i=6 j=6
				//i=2 j=2 		i=7 j=3		i=3 j=7		i=7 j=5
				//i=3 j=1 		i=8 j=4		i=4 j=8		i=8 j=4
			//	i=4  j=0 		i-j==4		j-i==4		i+j==12

				//i+j==4 
		
		for(int i=0; i<=8; i++) {
			for(int j=0; j<=8; j++) {
				if((i+j==4)||(i-j==4)||(j-i==4)||(i+j==12)){
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}System.out.println();
		}

	}

}
