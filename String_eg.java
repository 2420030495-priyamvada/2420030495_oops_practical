package myproject;
public class String_eg {
public static void main (String[] args )
{
	String str="hello this is java class";
	String str1="hello";
	String str2="HeLLO";
	String str3="hi how are you";
	String str4="hello";
	String str5="1234";
	String str6="Java234";
	String str7="";
	String str9="    hello java    ";
	System.out.println(str.length());
	System.out.println(str.toUpperCase());
	System.out.println(str.toLowerCase());
	System.out.println(str.charAt(8));
	System.out.println(str1.compareTo(str2));
	System.out.println(str1.compareTo(str4));
	System.out.println(str1.compareToIgnoreCase(str2));
	System.out.println(str1.concat(str3));
	System.out.println(str1.compareTo(str2));
	System.out.println(str1.contains("heo"));
	System.out.println(str1.contentEquals(str4));
	System.out.println(str6.endsWith("34"));
	System.out.println(str1.equals(str4));
	System.out.println(str1.indexOf("l"));
	System.out.println(str1.lastIndexOf("l"));
	System.out.println(str6.matches("[a-zA-Z0-9]+"));//? only 1
	System.out.println(str6.matches("\\d+"));
	System.out.println(str6.matches("[a-zA-Z]+\\d+"));
	System.out.println(str4.isEmpty());
	System.out.println(String.join("?",str2,str3,str4));
	System.out.println(String.join("?","hii","hello","are","you"));
	System.out.println(str1.replace("llo","pa"));
	System.out.println(str1.replaceFirst("ell","tri"));
	String str10="hi;how;are;you";
	String str8[]=str10.split(";");
	for(String i:str8) {
		System.out.println(i);
	}
	System.out.println(str2.startsWith("J"));
	System.out.println(str.subSequence(5,12));
	char arr[]=str4.toCharArray();
	System.out.println(arr[2]);
	System.out.println(str9.trim());
	float f=9.8f;
	System.out.println(String.valueOf(f));// directly can give 9.8f 9.8 will be a string
}
}
