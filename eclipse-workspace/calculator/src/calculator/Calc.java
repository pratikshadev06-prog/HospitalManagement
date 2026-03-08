package calculator;

import java.util.Scanner;

public class Calc {

	
	public static void main(String[] args) {
		
		String yn;
		
		do {
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("enter first number ");
			int num1=sc.nextInt();
			
			
			System.out.println("enter second number");
			int num2=sc.nextInt();
			
			System.out.println("select symbol(+,-,*,/)s");
			String sym=sc.next();
			int res;
			
			
			switch (sym) {
			case "+":res=num1+num2;
			System.out.println("addition is "+res);
			
			case "-":res=num1-num2;
			System.out.println("subtraction is "+res);
			
			
			case "*":res=num1*num2;
			System.out.println("multiplication is "+res);
			
			
			case "/":res=num1/num2;
			System.out.println("division is "+res);
			
			default:System.out.println("invalid symbol");
			break;
			
			
			}System.out.println("do you want to continue (press y  for yes and n for no ");
			yn=sc.next();
			
		}while(yn.equals("y") ||  yn.equals("Y"));
		
		
	}
}
