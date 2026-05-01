class MarksIfElseLadder
{
	public static void main(String args[])
	{
		int S1=40,S2=50,S3=60,S4=65,S5=70;
		int total =(S1+S2+S3+S4+S5);
		float marksp=(total)/5;
		if(marksp>=60)
		{
			System.out.println("first class");
		}
		else if(marksp>50 && marksp<=60)
		{
			System.out.println("Higher Second Class");
		}
		else if(marksp>=40 && marksp<=50)
		{
			System.out.println("Second Class");
		}
		else
		{
			System.out.println("Fail");
		}
		System.out.println("This program is written and executed by Tanuj Arora 0231BCA60");
	}//main class
}//class close
