class Return{
public static boolean check(int a)
{
if(a%2==0){
return true;
}
else{
return false;
}
}
public static void main(String[]args){
boolean b=check(9);
if(b==true){
System.out.println("even");
}
else{
System.out.println("odd");
}
}
}
