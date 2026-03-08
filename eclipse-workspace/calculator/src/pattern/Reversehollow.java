package pattern;

public class Reversehollow {
	
	//I==j       i+j==8      i==1
	
	public static void main(String[] args) {
		for(int i=1; i<=4; i++) {
			for(int j=1; j<=7; j++) {
				if((i==1)||(i==j)||(i+j==8)){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}System.out.println();
		}
	}

}
