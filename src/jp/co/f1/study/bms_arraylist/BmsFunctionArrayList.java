package jp.co.f1.study.bms_arraylist;

import java.util.ArrayList;

import jp.co.f1.study.common.KeyIn;

public class BmsFunctionArrayList {
	
	// 書籍を格納する用のArrayList 
	private ArrayList<Book> bookList = new ArrayList<Book>();
	// 提供ライブラリのオブジェクト 
	private KeyIn objKeyIn = new KeyIn();
	// 水平タブを定数で扱う 
	private final String TAB = "\t";
			
	// 初期データ
	public void writeIntoMemoryInitially() {
		bookList.add(new Book("1111","java",1100));
		bookList.add(new Book("2222","perl",1200));
		bookList.add(new Book("3333","html",1300));
	}
	
	//メニュー
	public void displayMenu() {
		System.out.println("  ***書籍管理Menu***  ");
		System.out.println("1.登録");
		System.out.println("2.一覧");
		System.out.println("9.終了");
		System.out.println("--------------------");
	}
	
	
	//書籍一覧
	public void listFunction(){
		
		System.out.println("\n ***書籍一覧***");
		System.out.println("No." + TAB + "isbn" + TAB + "title" + TAB + "price");
		System.out.println("----------------------------------");
		
		for(int i = 0; i < bookList.size(); i++) {
			
			System.out.println((i + 1) + "." + "\t" + bookList.get(i).getIsbn() + "\t" + bookList.get(i).getTitle() +
					"\t" + bookList.get(i).getPrice());
			}	
		
		System.out.println("----------------------------------\n");
	}
	
	//番号選択で呼び出す処理
	public int selectFunctionFromMenu() {
		
		String message = "番号を選択してください⇒";
		
		int menuNum = objKeyIn.readInt(message);
		
		switch(menuNum) {
			case 1:
				addFunction();
				break;
			case 2:
				listFunction();
				break;
			case 9:
				System.out.println("\n**処理を終了しました**");
				break;
			default:
				System.out.println("正しいメニュー番号を入力してください。\n");
		}
		
		return menuNum;
		
	}
			
	//書籍登録
	public void addFunction() {
		
		String inputIsbn; // 入力ISBN
		String inputTitle; // 入力タイトル
		int inputPrice; // 入力価格
		
		Book book = new Book();
		
		System.out.println("\n***書籍情報登録***");
		
		System.out.println("ISBNを入力してください。");
		inputIsbn = objKeyIn.readKey("【ISBN】⇒");
		
		System.out.println("タイトルを入力してください。");
		inputTitle = objKeyIn.readKey("【タイトル】⇒");
		
		System.out.println("価格を入力してください。");
		inputPrice = objKeyIn.readInt("【価格】⇒");
		
		
		book.setIsbn(inputIsbn);
		book.setTitle(inputTitle);
		book.setPrice(inputPrice);
		
		bookList.add(book);
		
		System.out.println("\n***登録済書籍情報***");
		System.out.println("isbn \t title \t price");
		System.out.println("---------------------------");
		System.out.println(inputIsbn + "\t" + inputTitle + "\t" + inputPrice);
		System.out.println("---------------------------");
		
		System.out.println("\n上記書籍が登録されました。");
		
	}

}
