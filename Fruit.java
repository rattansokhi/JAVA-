public class Fruit 
{
public static void main(String[]args)
{
char ch=args[0].charAt(0);

switch(ch){
     case'M':
          System.out.println("MANGO");
          break;
     case'A':
          System.out.println("APPLE");
          break;
     case'L':
          System.out.println("LITCHI");
          break;
     case'G':
          System.out.println("GRAPES");
          break;
     case'O':
          System.out.println("ORANGES");
          break;
     case'B':
          System.out.println("BANANA");
          break;
     case'K':
          System.out.println("KIWI");
          break;
          /* This is multiline comment which is not executed by the complier*/
          default:
          System.out.println("Invalid");
          break;
          } 
          System.out.println("This program is written and executed by Tanuj Arora ERP ID 0231BCA160");
      }
}
 