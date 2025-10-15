interface A{
	void show();
}
interface B{
	void display();
}
class c implements A,B{
	public void show(){
		System.out.println("showable");
	}
	public void display(){
		System.out.println("printable");
	}
}
class Multiple1{
	public static void main(String args[]){
		c obj = new c ();
		obj.show();
		obj.display();
	}
}
