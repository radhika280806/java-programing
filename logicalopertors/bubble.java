
\\bubble  sort
import java.util.*;
class Bubble
{
Static public void  main(String[]...srk)
{
Scanner s=new Scanner(System.in);
System.out.println("enter  array size:");
int n=s.nextInt();
int a[]=s.nextint();
System.out.println("enetr +n+ elements :");
for(int i=0;i<n;i++)
a[i]=s.nextInt();
System.out.println("before sorting");
for( int i=0;i<n;i++)
System.out.println("%5d",a[i]);
for(int  i=0;i<n;i++)
{
for(int j=0;j<n-i-1;j++)
{
if(a[j]>a[j+1])
{
int t=a[j];
a[j]=a[j+1];
a[j+1]=t;
}}}
System.out.println("elements after sorting:");
for(int i=0;i<n;i++)
System.out.println("%5d",a[i]);





}





}