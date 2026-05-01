public class Pattern9
{
public static void main(String args[])
{
int n=5;
for(int row=1;row<=n;row++)
{
int spaces=row-1;
int stars=(n-row)*2+1;
for(int s=0;s<spaces;s++)
{
System.out.println("");
}
for(int s=0;s<stars;s++)
System.out.println("*");
}
System.out.println();
}}