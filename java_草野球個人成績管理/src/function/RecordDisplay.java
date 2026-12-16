package function;

import record.RecordInformation1;

public class RecordDisplay {
	
	//1試合分の成績を表示する
	public void display(RecordInformation1 record) {
		
		System.out.println("日付 : " + record.getDate());
		System.out.println( "試合形式 : " + record.getFormat()); 
		System.out.println("全打席数 : " + record.getPa()); 
		System.out.println("安打数 : " + record.getHit());		           
		System.out.println("打点 : " + record.getRbi());                   
		System.out.println("本塁打数 : " + record.getHr());
		System.out.println("犠打数 : " + record.getSh());                   
		System.out.println("犠飛数 : " + record.getSf());
		System.out.println("盗塁数 : " + record.getSteals());                  
		System.out.println("四死球数 : " + record.getWalk());		                  
	}
	
	//打率、出塁率を含めた成績を表示する
	public void displayWithStats(RecordInformation1 record) {
		
		System.out.println("日付 : " + record.getDate());
		System.out.println( "試合形式 : " + record.getFormat()); 
		System.out.println("  ");
		System.out.printf("打率 :%.3f%n " , record.calculateAvg());
		System.out.printf("出塁率 :%.3f%n" , record.calculateObp()); 
		System.out.println("  ");
		System.out.println("全打席数 : " + record.getPa()); 
		System.out.println("安打数 : " + record.getHit());		           
		System.out.println("打点 : " + record.getRbi());                   
		System.out.println("本塁打数 : " + record.getHr());
		System.out.println("犠打数 : " + record.getSh());                   
		System.out.println("犠飛数 : " + record.getSf());
		System.out.println("盗塁数 : " + record.getSteals());                  
		System.out.println("四死球数 : " + record.getWalk());	
	}
	
	//区切り線を表示する
	public void displayline(){
		
		System.out.println("---------------------------");
	}
	
	//メニューに戻るを表示する
	public void displayMessage() {
		
		System.out.println("メニューに戻る");
	}

}
