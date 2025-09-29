import java.util.*;
 abstract class shape
{

public abstract void det();

public abstract void show();

}
class rect extends shape
{
private int l,b;
public void det()
{
 Scanner is =new Scanner(System.in);

System.out.print("\n enter the length of rectangle :");
l=is.nextInt();
System.out.print("\n enter the breadth of rectangle :");
b=is.nextInt();
}
public void show()
{
System.out.print("\n length of rectangle :"+l);
System.out.print("\n breadth of rectangle :"+b);
}
}
class sqr extends shape
{
private int a;
public void det()
{
 Scanner is =new Scanner(System.in);

System.out.print("\n enter the side of square :");
a=is.nextInt();
}
public void show()
{
System.out.print("\n area of square :"+a*a);
}
}
class cir extends shape
{
private int a;
public void det()
{
 Scanner is =new Scanner(System.in);

System.out.print("\n enter the radius of circle :");
a=is.nextInt();
}
public void show()
{
System.out.print("\n radius of a circle :"+a);
}
}
 public class abs
{
  public abs()
  {
    shape r=new rect();
shape q=new sqr();
shape c=new cir();
System.out.print("\n enter the details of rectangle :");
r.det();
r.show();
System.out.print("\n enter the details of square :");
q.det();
q.show();
System.out.print("\n enter the details of circle :");
c.det();
c.show();
  }  
public static void main(String[] s)
{

   new abs(); 

}
}
