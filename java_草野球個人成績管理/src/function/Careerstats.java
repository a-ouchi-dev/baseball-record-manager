package function;

import record.RecordInformation1;
import record.RecordInformation2;

public class Careerstats {
	public void careerstats(RecordInformation2 recordManager) {
		
		RecordDisplay displayline = new RecordDisplay();
		RecordDisplay displayMessage = new RecordDisplay();
		
		System.out.println(" ");
		System.out.println("通算成績を表示");
		displayline.displayline();
		
		int totalPa = 0; 
		int totalHit = 0;
		int totalRbi = 0;
		int totalHr = 0;
		int totalSh = 0;
		int totalSf = 0;
		int totalSteals = 0;
		int totalWalk = 0;
		
		for(RecordInformation1 record : recordManager.getRecords()) {
			
			totalPa += record.getPa();
			totalHit += record.getHit();
			totalRbi += record.getRbi();
			totalHr += record.getHr();
			totalSh += record.getSh();
			totalSf += record.getSf();		
			totalSteals += record.getSteals();
			totalWalk += record.getWalk();
		}
		
		System.out.printf("通算打率：%.3f%n" , careersAvg(totalPa, totalHit, totalWalk, totalSh, totalSf));
		System.out.printf("通算出塁率：%.3f%n" , careersObp(totalPa, totalHit, totalWalk, totalSh));
		System.out.println("");
		System.out.println("打席数：" + totalPa);
		System.out.println("安打数：" + totalHit);
		System.out.println("打点数：" + totalRbi);
		System.out.println("本塁打：" + totalHr);
		System.out.println("盗塁数：" + totalSteals);
		System.out.println("四死球：" + totalWalk);
		
		displayline.displayline();
		System.out.println(" ");
		displayMessage.displayMessage();
	}
	//通算打率の計算メソッド
	public double careersAvg(int totalPa, int totalHit, int totalWalk,
	          int totalSh, int totalSf) {
		
		
		int ab = totalPa - (totalWalk + totalSh + totalSf);
		
		double a = (double) totalHit / ab;                 //打率の計算
		double b = a * 1000;                             //打率を1000倍
		double c = Math.floor(b);         //小数点以下3桁以降を切り捨て
		double avg = c / 1000;                             //1000で割る
		
		return avg;
	}
	
	//通算出塁率の計算メソッド
	public double careersObp(int totalPa, int totalHit, int totalWalk,
			                 int totalSh) {
		
		//出塁率の計算
		double a = (double)(totalHit + totalWalk) / (totalPa - totalSh);
		
		double b = a * 1000;                    //出塁率を1000倍
		double c = Math.floor(b);         //小数点以下3桁以降を切り捨て
		double obp = c / 1000;               //1000で割る
		
		return obp;
		
	}
	

}
