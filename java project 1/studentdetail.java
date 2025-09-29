import java.util.Scanner;

class Innerstudentdetail {
 private int[] marks=new int[5];
private String[] sub=new String[5];
 public int min=0,max=0,roll_no;
 float average=0;
 int i,j;
String name;

public void getdata()
{
Scanner is=new Scanner(System.in);
System.out.print("ENTER YOUR NAME: ");
name=is.nextLine();
System.out.print("ENTER YOUR ROLL NO: ");
roll_no=is.nextInt();
for(i=0;i<5;i++)
{
    System.out.print("ENTER YOUR "+(i+1)+" SUBJECT: ");
    sub[i]=is.next();
    System.out.print("ENTER YOUR MARKS OF "+sub[i]+ " :");
    marks[i]=is.nextInt();
}
}
public void showdata()
{
    System.out.println("NAME: "+name+"    ROLL-NO "+roll_no);
for(i=0;i<5;i++)
{
    System.out.print("\nMARKS OF "+sub[i]+" IS "+marks[i]);
   
}
 System.out.print("\n");
}
public void minimum()
{
    min=marks[0];
    j=0;
  for(i=1;i<5;i++)
  {
if (min>marks[i])
 {
    min=marks[i];
    j=i;
}
  } 
  System.out.println("MINIMUM MARKS IN "+sub[j]+" IS "+marks[j]); 
}
public void maximum()
{
max=marks[0];
j=0;
  for(i=1;i<5;i++)
  {
if (max<marks[i]) {
    max=marks[i];
    j=i;
}
  } 
  System.out.println("MAXIMUM MARKS IN "+sub[j]+" IS "+marks[j]); 
}

public void average()
{
    for(i=0;i<5;i++)
    {average+=marks[i];
    }
    average/=5;
    System.out.println("AVERAGE OF ALL SUBJECTS IS "+average);
}

}


public class studentdetail{
    public static void main(String[] args) {
       
        int ch=1,i=0,rollno,j,k=0;
      new abs();
    
     Innerstudentdetail[] a=new Innerstudentdetail[30]; 
     Scanner is=new Scanner(System.in);
while(ch>=1&&ch<=6)
{
    System.out.println("\n");
    System.out.println("1.ADD STUDENT DETAILS\n2.PRINT PARTICULAR STUDENT's DETAILS\n3.TO KNOW THE MINIMUM MARKS OF PARTICULAR STUDENT\n4.TO KNOW THE MAXIMUM MARKS OF PARTICULAR STUDENT\n5.TO KNOW THE AVERAGE MARKS OF PARTICULAR STUDENT\n6.DETAILS OF ALL STUDENTS");
    System.out.print("ENTER YOUR CHOICE: ");
    ch=is.nextInt();
    switch (ch) {
        case 1:
          a[i]=new Innerstudentdetail();
          a[i].getdata();
          i++;  
          new abs();
            break;
        case 2:
         System.out.print("ENTER YOUR roll_no: ");
         rollno=is.nextInt();
         k=0;
            for(j=0;j<i;j++)
            {
                if(a[j].roll_no==rollno)
                {
                    a[j].showdata();
                    k=1;
                    break;
                }
            }
            if(k==0){
            System.out.println("INVALID roll_no");
            }
            break;
        case 3:
         System.out.print("ENTER YOUR roll_no: ");
         rollno=is.nextInt();
         k=0;
            for(j=0;j<i;j++)
            {
                if(a[j].roll_no==rollno)
                {
                    a[j].minimum();
                    k=1;
                    break;
                }
            }
            if(k==0){
            System.out.println("INVALID roll_no");
            }
            break;
        case 4:
          System.out.print("ENTER YOUR roll_no: ");
         rollno=is.nextInt();
         k=0;
            for(j=0;j<i;j++)
            {
                if(a[j].roll_no==rollno)
                {
                    a[j].maximum();
                    k=1;
                    break;
                }
            }
            if(k==0){
            System.out.println("INVALID roll_no");
            }
            break;
        case 5:
         System.out.print("ENTER YOUR roll_no: ");
         rollno=is.nextInt();
         k=0;
            for(j=0;j<i;j++)
            {
                if(a[j].roll_no==rollno)
                {
                    a[j].average();
                    k=1;
                    break;
                }
            }
           if(k==0){
            System.out.println("INVALID roll_no");
           }
            break; 
        case 6:
        if(i>0)
        {
        for(j=0;j<i;j++)  
        {
            a[j].showdata();
            System.out.println("\n");
        }        
        }
        else
        {
            System.out.println("NO DATA FOUND");
        }
        break;
        default:
        System.out.println("INVALID INPUT");
            break;
    }
}
    }
}
