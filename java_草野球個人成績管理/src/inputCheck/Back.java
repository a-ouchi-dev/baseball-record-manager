package inputCheck;

//戻る機能の管理クラス
public class Back {
	
	private int inputPosition = 1;
	private boolean exit = false;

	public int getInputPosition() {   //現在の入力位置を取得
		return inputPosition;
	}

	public void setInputPosition(int inputPosition) {   //入力位置の指定
		this.inputPosition = inputPosition;
	}


	public void nextPosition() {    //入力位置を増やす
		inputPosition++;
	}
	
	public void backPosition() {     //入力位置を戻す
		
		if(inputPosition > 1) {
			inputPosition--;
		}
	}
	
	
	public boolean isExit() {   //中断状態を取得
		return exit;
	}
	
	public void exitMenu() {     //中断状態を変更
		exit = true;
	}
	
	
	
	public boolean backCheck(String word) {    //入力値の判定
		
		if(word.equals("b")) {
			backPosition();
			
			return true;
			
		}else if(word.equals("exit")) {
			exitMenu();
			
			return true;
		}
		return false;
	}
}
