package pattern;

public class Single4 {
	
	
	public static void main(String[] args) {
		for(int i=0; i<=3; i++) {
			for(int space=0;  space <=i; space++) {
				System.out.print(" ");
			}
			
			for(int j=3; j>=i; j--) {
				System.out.print("*");
			}
			
			System.out.println();
		}
	}

}
