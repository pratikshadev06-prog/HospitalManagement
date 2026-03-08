package pattern;

/*public class Pattern1 {
	
	public static void main(String[] args) {
		for(int i=5;  i>=1; i--) {
			//i=5  5>=1 
			//j=5  so j=i 5=5  5<=5 print-5
			//i=4  4>=1 j=i  j<=5 4<=5   5<=5 
			
			for(int j=i; j<=5; j++) {
				
					System.out.print(j);
				
			}System.out.println();
		}
	}

}*/


/*public class Pattern1 {

public static void main(String[] args) {
	for(int i=1;  i<=5; i++) {
		//i=1  1<=5  
		//i=2 2<5  
		
		for(int j=i; j>=1; j--) {
			//1=1  1<=1  2<=1 
			
			//j=1 i=1  1=1  i<j  1<5 
			//2==2  2<=2 true  1<=2 true  
			
				System.out.print(j);
			
		}System.out.println();
	}
}

}*/


/*public class Pattern1 {

public static void main(String[] args) {
	for(int i=1;  i<=5; i++) {
		//i=1  1<=5  
		//i=2 2<5  
		
		for(int j=i; j<=5; j++) {
			//1 1<=1 true 
			
			//5  5>1 yes 4>1 yes 3>1 yes 2>1 yes 1>=1 false 
			 
			
				System.out.print(j);
			
		}System.out.println();
	}
}

}*/


/*public class Pattern1 {

public static void main(String[] args) {
	for(int i=5;  i>=1; i--) {
		//i=5 5<=1 i>=1 5>1 yes 4>1 yes 
		
		for(int j=i; j>=1; j--) {
			
			//1 1<=1 true 
			
			//5  5>1 yes 4>1 yes 3>1 yes 2>1 yes 1>=1 false 
			 
			
				System.out.print(j);
			
		}System.out.println();
	}
}

}*/



public class Pattern1 {

public static void main(String[] args) {
	//int count=0;
	//int temp=0;
	for(int i=1; i<=7; i++ ) {
		//i=1 i<=7 1<=7  
		
		for(int j=1; j<=i; j++) {
			
		//count++;
			//j=1 i=1 1=1 1<=1+2 =3  1<=3 2<=3 3<=3 
			
			
				System.out.print(i+j);
			
		}System.out.println( " ");
	}
}

}


