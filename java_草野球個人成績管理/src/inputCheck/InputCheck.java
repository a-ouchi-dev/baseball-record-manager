package inputCheck;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;


public class InputCheck {    //入力チェックのクラス
	
	//整数として正しいかのチェック
	public boolean numberCheck(String input){
		try {
			Integer.parseInt(input);
			return true;
			
			
		} catch (NumberFormatException e) {
			return false;
			
		}
	}
	   
	//日付として正しいかのチェック
	public boolean dateCheck(String word) {
		
		//日付の形式を設定
		DateTimeFormatter fmt = 
				DateTimeFormatter.ofPattern("uuuu/M/d").
				  withResolverStyle(ResolverStyle.STRICT);
		
		try {
			LocalDate.parse(word,fmt);
			return true;
			
			
		} catch (DateTimeParseException e) {
			return false;
		}
		
	}
	
	//数字の範囲が正しいかのチェック
	public boolean rangeCheck(int input) {
		
		if (input >= 0) {
			return true;
			
		} else {
			return false;
			
		}
	}
	
	//不正な数値の場合の再入力
	public int inputNumber(Scanner sc, String message, Back back) {
		
		while (true) {
			System.out.print(message);
			String input = sc.nextLine();
			
			if(back.backCheck(input)) {
				return -1;
			}
			
			if(!numberCheck(input)) {
				System.out.println("整数で入力してください");
				continue;
			}
			int value = Integer.parseInt(input);
			
			if(!rangeCheck(value)) {
				System.out.println("0以上の数値を入力してください");
				continue;
			}
			return value;
		}
	}
	
	//不正な日付の場合の再入力
	public String inputDate(Scanner sc,String message,Back back) {
		
		while(true) {
			System.out.print(message);
			String date = sc.nextLine();
			
			if(back.backCheck(date)) {
				return null;
			}
			
			if(!dateCheck(date)) {
				System.out.println("日付はyyyy/mm/ddの形式で入力してください");
				continue;
				
			}
			return date;	
		}
	}
	
	//成績の整合性チェック
	public boolean statsCheck(int pa, int hit, int rbi,int hr, 
								int sh,int sf, int walk) {
		
		if(hr > hit) {
			return false;
		}
		
		if(hit + walk + sh + sf > pa) {
			return false;
		}
		
		if(hr>rbi) {
			return false;
		}
		
		return true;
	}

}
