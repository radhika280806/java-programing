class person{
	void introduce(){
		System.out.println("Iam a person:");
  	}
}
classs student extends person{
	void study(){
		System.out.println("Iam studying:");
	}
}
class colllegestudent extends student{
	void attendlecture(){
		System.out.println("Iam attending a college lectures.in SRGEC");
	}
}
public class multilevelInheritanceperson{
	public static void main(String[]args){
		collegestudent cs = new colllegestudent();
                               	cs.introduce();
		cs.study();
		cs.attendlecture();
	}
}