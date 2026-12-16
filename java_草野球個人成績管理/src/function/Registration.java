package function;

import java.util.Scanner;

import inputCheck.Back;
import inputCheck.InputCheck;
import record.RecordInformation1;
import record.RecordInformation2;

public class Registration {
 
	public RecordInformation1 record(Scanner sc, RecordInformation2 recordManager) {
		
		InputCheck inputCheck = new InputCheck();
		Back back = new Back();
		RecordDisplay displayline = new RecordDisplay();
		RecordDisplay displayMessage = new RecordDisplay();
		
		
		
		String date = null ;
		String format = null;
		int pa = 0;
		int hit = 0;
		int rbi = 0;
		int hr = 0;
		int sh = 0;
		int sf = 0;
		int steals = 0;
		int walk = 0; 
		
		RecordInformation1 record = null;
		
		System.out.println(" ");
		System.out.println("成績を登録");
		displayline.displayline();
		
		
		//成績情報を入力させる。
		while (!back.isExit() && back.getInputPosition() <= 12) {
			switch (back.getInputPosition()) {
				case 1:
					String tempDate = inputCheck.inputDate(sc, "試合日＞", back);
					
					if (tempDate != null) {
						date = tempDate;
						back.nextPosition();
					}
				    break;
			     
				case 2:
					System.out.print("試合形式＞");
					String tempFormat = sc.nextLine();
					
					if (! back.backCheck(tempFormat)) {
						format = tempFormat;
						back.nextPosition();
					}
					break;
				 
				case 3:
					int tempPa = inputCheck.inputNumber(sc,"全打席数＞", back);
					
					if (tempPa != -1) {
						pa = tempPa;
						back.nextPosition();
					}
					break;
					
				case 4:
					int tempHit = inputCheck.inputNumber(sc,"安打数＞", back);
					
					if (tempHit != -1) {
						hit = tempHit;
						back.nextPosition();
					}
					break;
					
				case 5:
					int tempRbi = inputCheck.inputNumber(sc,"打点＞", back);
					
					if (tempRbi != -1) {
						rbi = tempRbi;
						back.nextPosition();
					}
					break;
					
				case 6:
					int tempHr = inputCheck.inputNumber(sc,"本塁打＞", back);
					
					if (tempHr != -1) {
						hr = tempHr;
						back.nextPosition();
					}
					break;
					
				case 7:
					int tempSh = inputCheck.inputNumber(sc,"犠打数＞", back);
					
					if (tempSh != -1) {
						sh = tempSh;
						back.nextPosition();
					}
					break;
					
				case 8:
					int tempSf = inputCheck.inputNumber(sc,"犠飛数＞", back);
					
					if (tempSf != -1) {
						sf = tempSf;
						back.nextPosition();
					}
					break;
					
				case 9:
					int tempSteals = inputCheck.inputNumber(sc,"盗塁数＞", back);
					
					if (tempSteals != -1) {
						steals = tempSteals;
						back.nextPosition();
					}
					break;
					
				case 10:
					int tempWalk = inputCheck.inputNumber(sc,"四死球数＞", back);
					
					if (tempWalk != -1) {
						walk = tempWalk;
						back.nextPosition();
					}
					break;
		  
				case 11:
					if(inputCheck.statsCheck(pa,hit,rbi,hr,sh,sf,walk)) {
						back.nextPosition();
						break;
					}
					System.out.println(" ");
					System.out.println("成績に矛盾があります");
					System.out.println("もう一度入力してください");
					System.out.println(" ");
					back.setInputPosition(3);
					break;
					
				case 12:
					record = new RecordInformation1
					             (date,format,pa,hit,rbi,hr,sh,sf,steals,walk);
					
					if (recordManager.duplicateCheck(record)) {
						System.out.println(" ");
						System.out.println("同じ成績がすでに登録されています");
						System.out.println("このまま登録しますか？");
						System.out.print("1：はい　2：いいえ");
						
						int select = inputCheck.inputNumber(sc, "＞", back);
						
						if (select == 1) {
							System.out.println("登録完了");
							displayMessage.displayMessage();
							back.nextPosition();
							break;
							
						} else if (select == 2) {
							System.out.println("登録中止");
							displayMessage.displayMessage();
							return null;
							
						} else if (select == -1){
							
							if (!back.isExit()) {
								back.setInputPosition(10);
							}
							
						} else {
							System.out.println(" ");
							System.out.println("1か2を入力してください");
							
						}
					} else {
						back.nextPosition();
					}
					break;
			}
		}
			if (back.isExit()) {
				return null;
			}
			displayline.displayline();
		
			return record;
		}
	}


