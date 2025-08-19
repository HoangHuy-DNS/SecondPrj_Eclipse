package iuh.fit.khmt;
import java.util.Scanner;
/**
 * @description: TestRectangle - This is Hoang Huy's code
 * @author: Nguyen Hoang Huy
 * @version: 1.0
 * @created: 8/19/2025 6:49 PM
 */
public class TestRectangle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter length: ");
            double length = sc.nextDouble();

            System.out.print("Enter width: ");
            double width = sc.nextDouble();

            try {
                Rectangle rect = new Rectangle(length, width);
                System.out.println("Perimeter: " + rect.getPerimeter());
                System.out.println("Area: " + rect.getArea());
                System.out.println("Rectangle info: " + rect.toString());
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            sc.close();
        }
}

