class DiscountOffer
{
public static void main(String args[])
{
int total_bill=Integer.parseInt(args[0]);
int temp=total_bill;
int sumofdigit=0;
while(temp>0)
{
sumofdigit+=(temp%10);
temp/=10;
}
float discountp=0;
if(total_bill<10000)
discountp=(sumofdigit/2);
else
discountp=sumofdigit;
System.out.println("The total bill is:" +total_bill+"Rs.");
System.out.println("The offered discount is:"+discountp+"%");
System.out.println("The total discount is:" +(total_bill*(discountp/100))+"Rs.");
System.out.println("The bill after discount is:" +(total_bill-(total_bill*(discountp/100)))+"Rs.");
System.out.println(" This program is written and executed by Tanuj Arora ERP ID 0231BCA160");
}
}
