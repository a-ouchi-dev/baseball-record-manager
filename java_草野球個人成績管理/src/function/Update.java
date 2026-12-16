package function;

import java.util.ArrayList;
import java.util.Scanner;

import csvManager.CsvManager;
import inputCheck.Back;
import inputCheck.InputCheck;
import record.RecordInformation1;
import record.RecordInformation2;

public class Update {
	public void record(RecordInformation2 recordManager,Scanner sc, 
			CsvManager csvManager) {
		
		RecordDisplay displayline = new RecordDisplay();
		RecordDisplay displayMessage =new RecordDisplay();
		Back back = new Back();

		System.out.println(" ");
		System.out.println("試合データの変更");

		System.out.println(" ");

		recordManager.sort();

		ArrayList<RecordInformation1> results;

		while (true) {

			System.out.print("日付または試合形式の入力＞");

			String word = sc.nextLine();
			System.out.println(" ");

			if(word.isEmpty()) {
				results = recordManager.getRecords();

			} else if(word.contains("/")) {
				results = recordManager.dateSearch(word);

			} else {
				results = recordManager.formatSearch(word);
			}

			if(results.isEmpty()) {
				System.out.println("該当する試合が見つかりません");
				System.out.println("日付は\'yyyy/mm/dd\'または\'mm/dd\'の形式で入力してください");
				System.out.println(" ");
				continue;
	
			}

			break;

		}
		
		InputCheck inputCheck = new InputCheck();
		
		for (int i = 0; i < results.size(); i++) {
			RecordInformation1 record = results.get(i);
			
			System.out.println((i + 1) + ":"
					+ record.getDate() + " "
					+record.getFormat()
					+record.getPa() + "打席" + " "
					+record.getHit() + "安打" + " "
					+record.getRbi()+ "打点" + " "
					+record.getSteals() + "盗塁");
			displayline.displayline();
		}
		
		int number;
		
		while(true) {
			
			number = inputCheck.inputNumber(sc, "変更する試合の番号＞",back);
			System.out.println(" ");
			
			if(number >= 1 && number <= results.size()) {
				break;
			}
			
			System.out.println("該当する番号がありません");
			System.out.println("1：再入力する　2：" + displayMessage);
			
			int answer = inputCheck.inputNumber(sc, "＞",back);
			
			if (answer != 1) {
				displayMessage.displayMessage();
				break;
			}
		}
		
		System.out.println(" ");
		RecordDisplay display = new RecordDisplay();
		RecordInformation1 target = results.get(number - 1);
		
		RecordInformation1 newRecord = new RecordInformation1(
				
				target.getDate(),
				target.getFormat(),
				target.getPa(),
				target.getHit(),
				target.getRbi(),
				target.getHr(),
				target.getSh(),
				target.getSf(),
				target.getSteals(),
				target.getWalk());
				
		
			
		display.display(target);
		    
		System.out.println(" ");
		System.out.println("この試合の成績を変更しますか？");
		System.out.println("1：はい　2：いいえ");
		
		int answer = inputCheck.inputNumber(sc, "＞",back);
		
		if (answer != 1) {
			System.out.println("変更をキャンセル");
			displayMessage.displayMessage();
			return;
		}
		    
		   
		while(true) {
			
			System.out.println(" ");
			System.out.println("【変更する項目を選択】");
			System.out.println("1：試合日");
			System.out.println("2：試合形式");
			System.out.println("3：全打席数");
			System.out.println("4：安打数");
			System.out.println("5：打点");
			System.out.println("6：本塁打数");
			System.out.println("7：犠打数");
			System.out.println("8：犠飛数");
			System.out.println("9：盗塁数");
			System.out.println("10：四死球数");
			System.out.println("0：メニューに戻る");
			displayline.displayline();
			
			
			System.out.println(" ");
			int select = inputCheck.inputNumber(sc, "変更する項目の番号＞",back);
			
			if (select == 0) {
				System.out.println("変更を終了、" + displayMessage);
				break;
			}
			
			switch (select) {
				
			case 1:
				String newDate = inputCheck.inputDate(sc, "新しい日付＞",back);
				
				if (newDate.equals(newRecord.getDate())) {
					System.out.println(" ");
					System.out.println("同じ日付が入力されています");
					System.out.println("別の日付を入力してください");
					System.out.println(" ");
					continue;
				}
				
				newRecord.setDate(newDate);
				break;
				
			case 2:
				System.out.print("新しい試合形式＞");
				String newFormat = sc.nextLine();
				
				if (newFormat.equals(newRecord.getFormat())) {
					System.out.println(" ");
					System.out.println("同じ試合形式が入力されています");
					System.out.println("別の試合形式を入力してください");
					System.out.println(" ");
					continue;
				}
				
				newRecord.setFormat(newFormat);
				break;
				
			case 3:
				int newPa = inputCheck.inputNumber(sc,"新しい全打席数＞",back);
				
				if (newPa == newRecord.getPa()) {
					System.out.println(" ");
					System.out.println("同じ値が入力されています");
					System.out.println("別の値を入力してください");
					System.out.println(" ");
					continue;
				}
				
				newRecord.setPa(newPa);
				break;
				
			case 4:
				while(true) {
					
					int newHit = inputCheck.inputNumber(sc, "新しい安打数＞",back);
					
					if (newHit == newRecord.getHit()) {
						System.out.println(" ");
						System.out.println("同じ値が入力されています");
						System.out.println("別の値を入力してください");
						System.out.println(" ");
						continue;
						
					} else if(!inputCheck.statsCheck(
							  newRecord.getPa(),newHit,newRecord.getRbi(), newRecord.getHr(), 
							  newRecord.getSh(), newRecord.getSf(), newRecord.getWalk())) {
						
						System.out.println(" ");
						System.out.println("成績に矛盾があります");
						System.out.println("もう一度入力してください");
						System.out.println(" ");
						continue;
					}
					
					newRecord.setHit(newHit);
					System.out.println(" ");
					System.out.println("安打数を変更しました");
					break;
				}
				break;
				
			case 5:
				int newRbi = inputCheck.inputNumber(sc, "新しい打点＞",back);

				if (newRbi == newRecord.getRbi()) {
					System.out.println(" ");
					System.out.println("同じ値が入力されています");
					System.out.println("別の値を入力してください");
					System.out.println(" ");
					continue;
				}
				
				newRecord.setRbi(newRbi);
				break;
				
			case 6:
				while(true) {
					
					int newHr = inputCheck.inputNumber(sc, "新しい本塁打数＞",back);

					if (newHr == newRecord.getHr()) {
						System.out.println(" ");
						System.out.println("同じ値が入力されています");
						System.out.println("別の値を入力してください");
						System.out.println(" ");
						continue;
						
					} else if(!inputCheck.statsCheck(
							newRecord.getPa(),newRecord.getHit(), newRecord.getRbi(),newHr, 
							newRecord.getSh(), newRecord.getSf(), newRecord.getWalk())) {
					
						System.out.println(" ");
						System.out.println("成績に矛盾があります");
						System.out.println("もう一度入力してください");
						System.out.println(" ");
						continue;
					}
					
					newRecord.setHr(newHr);
					System.out.println(" ");
					System.out.println("本塁打数を変更しました");
					break;
				}
				break;
				
			case 7:
				while(true) {
					
					int newSh = inputCheck.inputNumber(sc, "新しい犠打数＞",back);

					if (newSh == newRecord.getSh()) {
						System.out.println(" ");
						System.out.println("同じ値が入力されています");
						System.out.println("別の値を入力してください");
						System.out.println(" ");
						continue;
						
					} else if(!inputCheck.statsCheck(
							    newRecord.getPa(),newRecord.getHit(), newRecord.getRbi(),newRecord.getHr(), 
						        newSh, newRecord.getSf(), newRecord.getWalk())) {
					
						System.out.println(" ");
						System.out.println("成績に矛盾があります");
						System.out.println("もう一度入力してください");
						System.out.println(" ");
						continue;
					}
					
					newRecord.setSh(newSh);
					System.out.println(" ");
					System.out.println("犠飛数を変更しました");
					break;
				}
				break;
				
			case 8:
				while(true) {
					
					int newSf = inputCheck.inputNumber(sc, "新しい犠飛数＞",back);

					if (newSf == newRecord.getSf()) {
						System.out.println(" ");
						System.out.println("同じ値が入力されています");
						System.out.println("別の値を入力してください");
						System.out.println(" ");
						continue;
						
					} else if(!inputCheck.statsCheck(
							   newRecord.getPa(),newRecord.getHit(), newRecord.getRbi(),newRecord.getHr(), 
						       newRecord.getSh(), newSf, newRecord.getWalk())) {
					
						System.out.println(" ");
						System.out.println("成績に矛盾があります");
						System.out.println("もう一度入力してください");
						System.out.println(" ");
						continue;
					}
					
					newRecord.setSf(newSf);
					System.out.println(" ");
					System.out.println("犠飛数を変更しました");
					break;
				}
				break;

				
			case 9:
				int newSteals = inputCheck.inputNumber(sc,"新しい盗塁数＞",back);

				if (newSteals == newRecord.getSteals()) {
					System.out.println(" ");
					System.out.println("同じ値が入力されています");
					System.out.println("別の値を入力してください");
					System.out.println(" ");
					continue;
				}
				
				newRecord.setSteals(newSteals);
				break;
				
			case 10:
				while(true) {
					
					int newWalk = inputCheck.inputNumber(sc, "新しい四死球数＞",back);

					if (newWalk == newRecord.getWalk()) {
						System.out.println(" ");
						System.out.println("同じ値が入力されています");
						System.out.println("別の値を入力してください");
						System.out.println(" ");
						continue;
						
					}else if(!inputCheck.statsCheck(
							  newRecord.getPa(),newRecord.getHit(), newRecord.getRbi(), newRecord.getHr(), 
						      newRecord.getSh(), newRecord.getSf(), newWalk)) {
					
						System.out.println(" ");
						System.out.println("成績に矛盾があります");
						System.out.println("もう一度入力してください");
						System.out.println(" ");
						continue;
					}
					
					newRecord.setWalk(newWalk);
					System.out.println(" ");
					System.out.println("四死球数を変更しました");
					break;
				}
				break;
				
			default:
				System.out.println("該当する項目がありません");
				continue;
				
			}
			
			System.out.println(" ");
			System.out.println("試合成績の変更完了");
			System.out.println(" ");
			System.out.println("続けて別の項目を変更しますか？");
			System.out.print("1：はい　2：いいえ");
			
			int input = inputCheck.inputNumber(sc, "＞",back);
			
			if (input != 1) {
				break;
			}
		}
		
		if (recordManager.duplicateCheck(newRecord)) {
			System.out.println("同じ成績がすでに登録されています");
			System.out.print("このまま登録しますか？");
			System.out.println("1：はい　2：いいえ");
			
			while (true) {
				
				int input = inputCheck.inputNumber(sc, "＞",back);
				
				if(input == 1) {
					break;
					
				} else if (input == 2) {
					System.out.println("登録中止");
					displayMessage.displayMessage();
					return;
					
				} else {
					System.out.println("1か2を入力してください。");
				}
				
			}
		}
		
		target.setDate(newRecord.getDate());
		target.setFormat(newRecord.getFormat());
		target.setPa(newRecord.getPa());
		target.setHit(newRecord.getHit());
		target.setRbi(newRecord.getRbi());
		target.setHr(newRecord.getHr());
		target.setSh(newRecord.getSh());
		target.setSf(newRecord.getSf());
		target.setSteals(newRecord.getSteals());
		target.setWalk(newRecord.getWalk());
		
		System.out.println(" ");
		System.out.println("変更を終了します");
		
		
		System.out.println(" ");
		System.out.println("【変更後の成績】");
		displayline.displayline();
		display.display(target);
		displayline.displayline();
		
		displayMessage.displayMessage();
		csvManager.overwriteData(recordManager);
		
		
		
		
		
	}
	

}
