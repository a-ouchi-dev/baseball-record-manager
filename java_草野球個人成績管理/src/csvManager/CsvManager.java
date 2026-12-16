package csvManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import record.RecordInformation1;
import record.RecordInformation2;

public class CsvManager {
	public void saveData(RecordInformation1 record) {
		
		try {
			FileWriter fw = new FileWriter("成績.csv", true);   //成績.csvを準備
			BufferedWriter bw = new BufferedWriter(fw);         //実際に書き込む
			
			bw.write(record.getDate());
			bw.write(",");
			bw.write(record.getFormat());
			bw.write(",");
			bw.write(String.valueOf(record.getPa()));
			bw.write(",");
			bw.write(String.valueOf(record.getHit()));
			bw.write(",");
			bw.write(String.valueOf(record.getRbi()));
			bw.write(",");
			bw.write(String.valueOf(record.getHr()));
			bw.write(",");
			bw.write(String.valueOf(record.getSh()));
			bw.write(",");
			bw.write(String.valueOf(record.getSf()));
			bw.write(",");
			bw.write(String.valueOf(record.getSteals()));
			bw.write(",");
			bw.write(String.valueOf(record.getWalk()));
			bw.newLine();
			bw.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void loadData(RecordInformation2 recordManager) {
		
		try {
			FileReader fr = new FileReader("成績.csv");
			BufferedReader br = new BufferedReader(fr);
			
			while(true) {
				
				String line = br.readLine();
				
				if(line == null) {
					break;
					
				}	
					String[] data = line.split(",");
					
					String date = data[0];
					String format = data[1];
					int pa = Integer.parseInt(data[2]);
					int hit = Integer.parseInt(data[3]);
					int rbi = Integer.parseInt( data[4]);
					int hr = Integer.parseInt(data[5]);
					int sh = Integer.parseInt(data[6]);
					int sf = Integer.parseInt(data[7]);
					int steals = Integer.parseInt(data[8]);
					int walk = Integer.parseInt(data[9]);
			
					RecordInformation1 record = new RecordInformation1(
					                    date, format, pa, hit, rbi, hr, 
					                    sh, sf, steals, walk);
			
					recordManager.RegistrationRecord(record);
	
			
			}
			
			br.close();
			
		}catch(IOException e) {
			e.printStackTrace();
			
		}
		
	}
	
	public void overwriteData(RecordInformation2 recordManager) {
		try(FileWriter fw = new FileWriter("成績.csv",false);
				BufferedWriter bw = new BufferedWriter(fw)){

			for(RecordInformation1 record : recordManager.getRecords()) {
				
				bw.write(record.getDate());
				bw.write(",");
				bw.write(record.getFormat());
				bw.write(",");
				bw.write(String.valueOf(record.getPa()));
				bw.write(",");
				bw.write(String.valueOf(record.getHit()));
				bw.write(",");
				bw.write(String.valueOf(record.getRbi()));
				bw.write(",");
				bw.write(String.valueOf(record.getHr()));
				bw.write(",");
				bw.write(String.valueOf(record.getSh()));
				bw.write(",");
				bw.write(String.valueOf(record.getSf()));
				bw.write(",");
				bw.write(String.valueOf(record.getSteals()));
				bw.write(",");
				bw.write(String.valueOf(record.getWalk()));
				bw.newLine();
				
			}
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
		
	}
}
