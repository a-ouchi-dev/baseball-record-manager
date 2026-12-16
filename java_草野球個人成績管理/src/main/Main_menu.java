package main;


import java.util.Scanner;

import csvManager.CsvManager;
import function.Careerstats;
import function.Delete;
import function.Pastdata;
import function.Registration;
import function.Update;
import inputCheck.Back;
import inputCheck.InputCheck;
import record.RecordInformation1;
import record.RecordInformation2;

public class Main_menu {
	public static void main(String[] args) {
		
		Registration registration = new Registration();
		Pastdata pastdate = new Pastdata();
		Careerstats careerstats = new Careerstats();
		Update update = new Update();
		Delete delete = new Delete();
	
		RecordInformation2 recordManager = new RecordInformation2();
		CsvManager csvManager = new CsvManager();
		
		Scanner sc = new Scanner(System.in);
		InputCheck inputCheck = new InputCheck();
		Back back = new Back();
		
		
		csvManager.loadData(recordManager);
		
		System.out.println("草野球成績管理システム");
	
		while(true) {
			
			System.out.println(" ");
			System.out.println("[メニュー] 1:成績の登録　2:過去の成績の表示　3:通算成績の表示　"
					+ "4：成績の変更　5：成績の削除　0:終了");
			int input = inputCheck.inputNumber(sc,"＞", back);
		
			switch(input) {
			case 1:       //成績の登録
			
				RecordInformation1 record = registration.record(sc,recordManager);
				
				if (record ==null) {
					break;
				 }
				
				recordManager.RegistrationRecord(record);
				csvManager.saveData(record);
				break;
				
			case 2:      //過去成績の表示
			
				pastdate.display(recordManager, sc);
				break;
			
			case 3:      //通算成績の表示
			
				careerstats.careerstats(recordManager);
				break;
				
			case 4:     //成績の変更
				
				update.record(recordManager, sc, csvManager);
				break;
				
			case 5:     //成績の削除
				
				delete.record(recordManager, sc, csvManager);
				break;
				
			}
			if(input == 0) {
				System.out.println("システム終了");
				
				break;
			}
		}
	}

}
