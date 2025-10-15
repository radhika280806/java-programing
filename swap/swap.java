import java.util.*;
class Overload
{
void swap(int a,int b)
{
System.out.println("swap is :",+(a,b));
}
void swap(int a,int b,int c,int d)
{
System.out.println("swap is :",+(a,b,c,d));
}
static public void main(String...srk)
{

Scanner s=new Scanner(System.in);
System.out.println("enter two elements:");
int a=s.nextInt();
int b=s.nextInt();
Overload d=new Overload();
d.swap(a,b);
system.out.println("eneter four elements:");
int p=s.nextInt();
int q=s.nextInt();
int r=s.nextInt();
d.swap(a,b,c,d);

}
}