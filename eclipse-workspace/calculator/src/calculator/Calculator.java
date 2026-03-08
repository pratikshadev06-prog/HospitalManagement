package calculator;

/*public class Calculator {
	
	
	//basic features 
	//addition
	//subtraction
	//multiplication
	//division 
	
	public  int addition(int a, int b) {
		
		return a+b;
		// TODO Auto-generated method stub

	}
	
	
	public  int subtraction(int a,int b) {
		return a-b;
		// TODO Auto-generated method stub

	}
	
	
	
	public  int multiplication(int a,int b) {
		return a*b;
		// TODO Auto-generated method stub

	}
	
	public  int division(int a, int b) {
		return a/b;
		// TODO Auto-generated method stub

	}
	
	
	public  void calculator2() {
		// TODO Auto-generated method stub
		Calculator c=new Calculator();//object
		Scanner sc=new Scanner(System.in);//scanner class
		System.out.println("first number");
		int s=sc.nextInt();
		System.out.println("second number ");
		int i=sc.nextInt();
		System.out.println("third number 3");
		int k=sc.nextInt();
		
		int result =0;
		 
		switch(k) {
		case 1: 
				result=c.addition(s, k);
				break;
		}
		
		switch(k) {
		case 2:
			result=c.subtraction(i, k);
		break;
		}
		
		switch(k) {
		case 3:   
		result=c.multiplication(i, k);
		break;
		
		}
	
	
		switch(k) {
		case 4:
			result=c.division(i, k);
			break;
	
	}
		
		
		
		System.out.println("result"+result);
		
		

	}
	
	public static void main(String[] args) {
		Calculator d=new Calculator();
		d.calculator2();
	}
	
	}*/

















/*public class Calculator{
public  int addition(int a, int b) {
		
		return a+b;
		// TODO Auto-generated method stub

	}
	
	
	public  int subtraction(int a,int b) {
		return a-b;
		// TODO Auto-generated method stub

	}
	
	
	
	public  int multiplication(int a,int b) {
		return a*b;
		// TODO Auto-generated method stub

	}
	
	public  int division(int a, int b) {
		return a/b;
		// TODO Auto-generated method stub

	}
	
	
	
	public static void main(String[] args) {
		Calculator c=new Calculator();//object
		Scanner sc=new Scanner(System.in);
		
		System.out.println("furst number");
		int k=sc.nextInt();
		System.out.println("second number");
		int l=sc.nextInt();
		
		
		int add=c.addition(k, l);
		int suctract=c.subtraction(k, l);
		int multiply=c.multiplication(k,l);
		int divide=c.division(k,l);
		
		System.out.println(add);
		System.out.println(suctract);
		System.out.println(multiply);
		System.out.println(divide);
		
		
	}
}*/



/*public class Calculator{
	
	
	
	public static void main(String[] args) {
		Calculator c=new Calculator();
		Scanner sc=new Scanner(System.in);
		int x;
		int y;
		System.out.println("enter first number");
		y=sc.nextInt();
		System.out.println("enter second number");
		x=sc.nextInt();
		System.out.println("operation ");
		int i;
		i=sc.nextInt();
		int result=0;
		switch (i) {
		case 1:     
			result=x+y;
			break;
		
		}
		
		switch (i) {
		case 2:     
			result=x-y;
			break;
		
		}
		
		switch (i) {
		case 3:     
			result=x*y;
			break;
		
		}
		
		switch (i) {
		case 4:     
			result=x/y;
			break;
		
		}
		System.out.println(result);
	}
}*/



/*public class Calculator{

	
	
	
	public static void main(String[] args) {
		Calculator c=new Calculator();
		
		
		String x="test123";
		for(int i=0; i<x.length(); i++) {
			char ch=x.charAt(i);
			
			if(Character.isDigit(ch)) {
				
				System.out.println(ch);
			}
			}
			
		}
		
}	*/


public class Calculator{
	
	
	
	public static void main(String[] args) {
		String s="test1234567";
		
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(ch>='0' && ch<='1') {
				System.out.println(ch);
			}
		}
	}
	
	
	
}
		
		
		
		
		
		
		
		//string is immutable we cannot change the value of string 
		//





