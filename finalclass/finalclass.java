final class A{
	int a;
	A(int x){
		a = x;
	}
	void display(){
		System.out.println("a = " + a);
	}
}
class B extends A{
	int b;
	B(int x,int y){
		super(x);
		this.b = y;
	}
	void display(){
		System.out.println("b = " + b);
	}
}
class finalclass{
	public static void main(String args[]){
		A Obj = new A(10);
		B Obj = new B(100,200);
		Obj A.display();
		Obj B.display();
	}
}