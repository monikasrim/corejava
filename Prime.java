import java.util.Scanner;
class Prime{
public static void range()
{
Scanner s=new Scanner(System.in);
System.out.println("Enter the lower range:");
int m=s.nextInt();
System.out.println("Enter the higher range:");
int n=s.nextInt();
for(int i=m;i<=n;i++)
{
boolean res=checkprime(i);
if(res==true)
{
System.out.println(i);
}

public static boolean checkprime(int n)
{
int count=0;
for(int i=1;i<=n;i++)
{
if(n%i==0)
{
count++;
}
}
if(count==2)
{
return true;
}
else{
return false;
}
}
}
public static void main(String[]args)
{
range();
}