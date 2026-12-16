package record;

public class RecordInformation1 {
	
	String date;     //日付
	String format;   //試合形式
	int pa;          //全打席数
	int hit;         //安打数
	int rbi;         //打点
	int hr;          //本塁打数
	int sh;          //犠打数
	int sf;          //犠飛数
	int steals;      //盗塁数
	int walk;        //四死球数


	public  RecordInformation1(String date, String format,
                             int pa, int hit, int rbi, int hr,
                             int sh, int sf, int steals, int walk) {
		
		this.date = date;
		this.format = format;
		this.pa = pa;
		this.hit = hit;
		this.rbi = rbi;
		this.hr = hr;
		this.sh = sh;
		this.sf = sf;
		this.steals = steals;
		this.walk = walk;	
	}
	
	public String getDate() {
		return date;
	}
	
	public void setDate(String date) {
		this.date = date;
	}

	public String getFormat() {
		return format;
	}
	
	public void setFormat(String format) {
		this.format = format;
	}

	public int getPa() {
		return pa;
	}
	
	public void setPa(int pa) {
		this.pa = pa;
	}

	public int getHit() {
		return hit;
	}
	
	public void setHit(int hit) {
		this.hit = hit;
	}

	public int getRbi() {
		return rbi;
	}
	
	public void setRbi(int rbi) {
		this.rbi = rbi;
	}

	public int getHr() {
		return hr;
	}
	
	public void setHr(int hr) {
		this.hr = hr;
	}

	public int getSh() {
		return sh;
	}
	
	public void setSh(int sh) {
		this.sh = sh;
	}

	public int getSf() {
		return sf;
	}
	
	public void setSf(int sf) {
		this.sf = sf;
	}

	public int getSteals() {
		return steals;
	}
	
	public void setSteals(int steals) {
		this.steals = steals;
	}

	public int getWalk() {
		return walk;
	}
	
	public void setWalk(int walk) {
		this.walk = walk;
	}


	
	public double calculateAvg() {   //打率の計算メソッド
		
		//全打席数から四死球、犠飛、犠打を除く数を求める
		int ab = pa - (walk + sh + sf); 
		
		if ( ab == 0) {         //四死球、犠打、犠飛のみの場合は0打数扱い
			return 0.0;
		}
		
		double a = (double) hit / ab;    
		
		 //打率を1000倍し小数点以下4桁以降を切り捨て、最後に1000で割って求める。
		double b = a * 1000;  
		double c = Math.floor(b);
		double avg = c / 1000;
		
		return avg;
		
	}
	
	public double calculateObp() {  //出塁率の計算メソッド
		
		int denominator = pa - sh;
		
		if ( denominator == 0) {     //分母が0の場合計算しない
			return 0.0;
		}
		
		double a = (double)(hit + walk) / denominator;
		
		
		 //出塁率を1000倍し小数点以下4桁以降を切り捨て、最後に1000で割って求める。
		double b = a * 1000;
		double c = Math.floor(b);
		double obp = c / 1000;
		
		return obp;
	}
}