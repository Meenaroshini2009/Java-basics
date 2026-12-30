package inheritance;
class Dad{
	int money=2000;
	void showMoney() {
		System.out.println("dad has Rs:"+money);
	}
}
class Son extends Dad{
	void useMoney() {
		System.out.println("Son is using the money");
	}
}
public class Single_Inheritance1 {

	public static void main(String[] args) {
		Son s=new Son();
		s.showMoney();
		s.useMoney();

	}

}
