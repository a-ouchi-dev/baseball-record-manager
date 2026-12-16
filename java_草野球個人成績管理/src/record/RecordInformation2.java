package record;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class RecordInformation2 {
	
  //複数の成績を管理するリストの作成
	ArrayList<RecordInformation1>records = new ArrayList<>();
	
	//成績情報１から受け取ったものをリストに追加
	public void RegistrationRecord(RecordInformation1 record) {
		
		records.add(record);
	}
	
	//データの重複チェック
	public boolean duplicateCheck(RecordInformation1 newRecord) {
		
		for(RecordInformation1 record : records) {
			
			if (record == newRecord){
				continue;
			}
			
			if(record.getDate().equals(newRecord.getDate())
					&& record.getFormat().equals(newRecord.getFormat())
					&& record.getPa() == newRecord.getPa()
					&& record.getHit() == newRecord.getHit()
					&& record.getHr() == newRecord.getHr()
					&& record.getRbi() == newRecord.getRbi()
					&& record.getSf() == newRecord.getSf()
					&& record.getSh() == newRecord.getSh()
					&& record.getSteals() == newRecord.getSteals()
					&& record.getWalk() == newRecord.getWalk()) {
				
				return true;
			}
			
		}
		return false;
	}
	
	//日付を受け取って探す
	public ArrayList<RecordInformation1>dateSearch(String word) {
		
		//受け取った日付と同じ日の成績情報を入れるリストの作成
		ArrayList<RecordInformation1>results = new ArrayList<RecordInformation1>();
				
		for(RecordInformation1 record : records) {
			
		if(word.isEmpty()) {	
				results.add(record);
		
		} else if(record.getDate().endsWith(word)) {
				results.add(record);
				
			
			}
		
		}
		
		
		return results;
	}
	//試合形式を受け取って探す
	public ArrayList<RecordInformation1>formatSearch(String word) {
			
			//受け取った試合形式と同じ日の成績情報を入れるリストの作成
		ArrayList<RecordInformation1>results = new ArrayList<RecordInformation1>();
					
		for(RecordInformation1 record : records) {
				
		if(word.isEmpty()) {	
				results.add(record);
			
		} else if(record.getFormat().contains(word)) {
				results.add(record);
					
				
			}
			
		}
			
			
		return results;
	}
		
	
	public ArrayList<RecordInformation1> getRecords(){
		return records;
	}
	
	//登録した試合データを昇順に並び変える
	public void sort() {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("uuuu/M/d");
		Comparator<RecordInformation1> comparator =
				(record1, record2) -> {
					
			LocalDate date1 =
					LocalDate.parse(record1.getDate(), fmt);
			
			LocalDate date2 =
			        LocalDate.parse(record2.getDate(), fmt);
			
			return date1.compareTo(date2);
			
				
		};
		
		Collections.sort(records, comparator);
	}
	
	//指定された成績をリストから削除
	public void deleteRecord(RecordInformation1 target) {
		records.remove(target);
		
	}

}