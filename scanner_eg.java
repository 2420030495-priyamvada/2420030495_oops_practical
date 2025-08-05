package myproject;
import java.util.*;
public class scanner_eg {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a no");
	int a=sc.nextInt();
	System.out.println("Enter a bool value");
	boolean b=sc.nextBoolean();
	System.out.println("Enter a long no");
	long l=sc.nextLong();
	System.out.println("Enter a string");
	String s=sc.next();
	sc.nextLine();
	System.out.println("Enter a line");
	String nl=sc.nextLine();
	System.out.println("Enter a double no");
	double d=sc.nextDouble();
	System.out.println("Enter a float no");
	float f=sc.nextFloat();
	System.out.println("Integer : " +a);
	System.out.println("Boolean : " +b);
	System.out.printf("Long : %d\n String : %s%n Line : %s%n ",l,s,nl);
	System.out.println("Double : " +d);
	System.out.println("Float : " +f);
	
	
}

}
