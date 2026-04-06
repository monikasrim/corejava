class Method{
public static void num()
{
int a=0;
for(int i=1;i<=5; i++){
a++;
System.out.println(a);
}
}
public static void main(String[]args){
System.out.println("main starts");
num();
System.out.println("main ends");
}
}