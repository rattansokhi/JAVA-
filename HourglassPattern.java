public class HourglassPattern {
    public static void main(String[] args) {
        int n = 5;  // You can change this to adjust the size
        
        // Upper inverted triangle
        for (int i = n; i >= 1; i--) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower upright triangle
        for (int i = 2; i <= n; i++) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
	System.out.println(" This program is written and executed by Tanuj Arora ERP ID 0231BCA160");
    }
}