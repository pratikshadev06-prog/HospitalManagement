package pattern;

public class HollowTraingle1 {
	public static void main(String[] args) {
		
		for(int i=0; i<=3; i++) {
			for(int j=0; j<=6; j++ ) { //row =0  column =3   1   2, 2 1,3 0    1  4,2 5, 3 6 i=3  j=2 i=3 j=4
				if((i+j==3) ||( j-i==3) || (i==3) && (j%2==0)){
					
					System.out.print("*");
					
				}else {
					System.out.print(" ");
				}
			}
			
			System.out.println();
		}
		
	}

}
