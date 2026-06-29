package jp.co.f1.study.bms_arraylist;

public class BmsArrayListTester {

	public static void main(String[] args) {
		
		//選択番号
		int menuNum;
		
		//BmsFunctionArrayListオブジェクト化
		BmsFunctionArrayList bms = new BmsFunctionArrayList();
		
		//初期設定を表示
		bms.writeIntoMemoryInitially();
		
		while(true) {
			
			//メニュー表示
			bms.displayMenu();
			
			//番号選択
			menuNum = bms.selectFunctionFromMenu();
			
			//選択番号が9のときにプログラムがbreak
			if(menuNum == 9) {
				break;
			}
			
			
			
		}
		
	}


}
