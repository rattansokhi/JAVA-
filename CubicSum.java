class CubicSum  
{

public static void main(String args[])
 {
int t=Integer.parseInt(args[0]);
int y=Integer.parseInt(args[1]);
int sum=0;
for(int i=t;i<=y;i++) {
int x=(i*i*i);
sum+=x;
System.out.println("The cube of "+ i +" is " + x);
}
System.out.println("The sum of cube " + " is "+sum);
System.out.println("This code is written and executed by Tanuj Arora 0231BCA160" );
}
}

