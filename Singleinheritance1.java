package pakage1;
class Dad{
	int money=2000;
	void showMoney() {
		System.out.println("Dad has Rs:"+money);
	}
}
class Son extends Dad{
	void useMoney() {
		System.out.println("Dad is using the money");
	}
}
		

public class Singleinheritance1 {

	public static void main(String[] args) {
		Son s=new Son();
		s.showMoney();
		s.useMoney();
		

	}

}
