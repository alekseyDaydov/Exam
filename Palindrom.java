/*Задача
Напишите программу, которая проверяет, 
является ли строка палиндромом. 
Данное задание решите в простом блокноте или в Google-доке. */

public class Palindrom{
	public static void main(String[] args){
	   System.out.println( is_palindrom("qwerty123,[]321 ytrewq"));
	   System.out.println( is_palindrom("qwerty123,[]321"));
	}
	
	private static boolean is_palindrom( String str){
		if (str == null){
		return true;
		}
        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		int begin = 0;
		int end = str.length() - 1 ;
		
		while(begin<end){
			if (str.charAt(begin) != str.charAt(end)){
				return false;
			}
			begin++;
			end--;
		}
		return true;
	}
}