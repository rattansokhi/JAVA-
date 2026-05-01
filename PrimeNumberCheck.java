public class PrimeNumberCheck
{
public static void main(String[] args)
{
int number=Integer.parseInt(args[0]);
if(number%number==0 && number%1==0)
{
System.out.println("The number is prime number.");
}
else
{
System.out.println("The number is not prime number.");
}
}
}