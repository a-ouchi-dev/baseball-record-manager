package function;

import java.util.ArrayList;
import java.util.Scanner;

import csvManager.CsvManager;
import inputCheck.Back;
import inputCheck.InputCheck;
import record.RecordInformation1;
import record.RecordInformation2;

public class Delete {
	public void record(RecordInformation2 recordManager,Scanner sc, 
						CsvManager csvManager) {
		
		RecordDisplay displayline = new RecordDisplay();
		RecordDisplay displayMessage = new RecordDisplay();
		Back back = new Back();
		
		System.out.println(" ");
		System.out.println("試合データの削除");
		
		
		recordManager.sort();
		
		ArrayList<RecordInformation1> results;
		
		while (true) {
			
			System.out.print("日付または試合形式の入力＞");
			
			String word = sc.nextLine();
		
			if(word.isEmpty()) {
				results = recordManager.getRecords();
			
			} else if(word.contains("/")) {
				results = recordManager.dateSearch(word);
			
			} else {
				results = recordManager.formatSearch(word);
			}
			
			if(results.isEmpty()) {
				System.out.println(" ");
				System.out.println("該当する試合が見つかりません");
				System.out.println("日付は\'yyyy/mm/dd\'または\'mm/dd\'の形式で入力してください");
				System.out.println(" ");
				continue;
				
			}
			
			break;
			
		}
		
		for (int i = 0; i < results.size(); i++) {
			RecordInformation1 record = results.get(i);
			
			System.out.println(" ");
			System.out.println((i + 1) + ": "
					+ record.getDate() + " "
					+record.getFormat()
					+record.getPa() + "打席" +" "
					+record.getHit() + "安打" +" "
					+record.getRbi() + "打点" +" "
					+record.getSteals() + "盗塁");
			displayline.displayline();
		}
		
		InputCheck inputCheck = new InputCheck();
		
		int number;
		
		while(true) {
			number = inputCheck.inputNumber(sc,"削除する試合の番号＞",back);
		
			if (number >= 1 && number <= results.size()) {
				break;
			}
			
			System.out.println("該当する番号がありません");
			System.out.println(" ");
			System.out.println("1：再入力する　2：" + displayMessage);
			
			int answer = inputCheck.inputNumber(sc,"＞",back);
			
			if(answer == 2) {
				displayMessage.displayMessage();
				return;
			}
			
			if(answer != 1) {
				System.out.println("1または2を入力してください");
			}
		}
		
		RecordDisplay display = new RecordDisplay();
		RecordInformation1 target = results.get(number - 1);
		
		System.out.println(" ");
		display.display(target);
		displayline.displayline();
		
		System.out.println("この試合の成績を削除しますか？");
		System.out.println("1：はい　2：いいえ");
		
		int answer = inputCheck.inputNumber(sc, "＞",back);
		
		if (answer != 1) {
			System.out.println("削除キャンセル");
			displayMessage.displayMessage();
			return;
		}
		
		recordManager.deleteRecord(target);
		csvManager.overwriteData(recordManager);
		System.out.println("成績を削除しました");
		displayMessage.displayMessage();
	}

}
