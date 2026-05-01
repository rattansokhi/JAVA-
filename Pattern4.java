public class Pattern4
{
public static void main(String args[])
{
for(int i=1;i<=10;i++)
{
for(int j=10;j>=i;j--)
{
System.out.print(" ");
}
for(int k=1;k<=i;k++)
{
System.out.print("*");
}
for(int r=2;r<=i;r++)
{
System.out.print("*");
}
System.out.println();
}
System.out.println("This program is written and executed by Tanuj Arora 0231BCA160");
}
}