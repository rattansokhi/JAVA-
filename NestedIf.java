class NestedIf{
public static void main(String args[])
{
int a=Integer.parseInt(args[0]);
int b=Integer.parseInt(args[1]);
int c=Integer.parseInt(args[2]);
if(a>b)
{
if(b>c)
{
System.out.println("a is greatest");
}
else
{
System.out.println("c is greatest");
}
}
else
{
System.out.println("b is greatest");
System.out.println("This program is written and executed by Tanuj Arora 0231BCA160");
}
}//main close
}//class close
