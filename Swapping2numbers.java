import java.util.Scanner;
public class Swapping2numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int a = sc.nextInt();
        System.out.print("Enter a number:");
        int b = sc.nextInt();
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a + ", b = "+ b);
        sc.close();
    }
}
