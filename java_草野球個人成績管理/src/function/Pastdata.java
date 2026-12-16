package function;

import java.util.ArrayList;
import java.util.Scanner;

import record.RecordInformation1;
import record.RecordInformation2;

public class Pastdata {
	public String display(RecordInformation2 recordManager, Scanner sc) {
		
		RecordDisplay displayline = new RecordDisplay();
		RecordDisplay displayMessage = new RecordDisplay();
		
		System.out.println(" ");
		System.out.println("過去の成績を表示する");
		System.out.println(" ");
		System.out.print("日付または試合形式を入力＞");
		
		String word = sc.nextLine();
		System.out.println(" ");
		
		recordManager.sort();
		
		ArrayList<RecordInformation1> results;
		
		if(word.isEmpty()) {
			results = recordManager.getRecords();
			
		} else if(word.contains("/")) {
			results = recordManager.dateSearch(word);
			
		} else {
			results = recordManager.formatSearch(word);
		}
		
		RecordDisplay displayWithStats  = new RecordDisplay();
		for(RecordInformation1 record : results) {
			
			displayWithStats.displayWithStats(record);
			displayline.displayline();
			
			
		}
		
		displayMessage.displayMessage();
		return word;
		
	}
	
}
