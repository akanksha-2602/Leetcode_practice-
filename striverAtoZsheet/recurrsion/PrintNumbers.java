import java.util.Scanner;

public class PrintNumbers {
    static void numbers(int i, int n) {
        if(i > n){
            return;
        }
        System.out.println(i);
        PrintNumbers.numbers(i+1,n);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter i and n ");
        int i = scan.nextInt();
        int n = scan.nextInt();
        PrintNumbers.numbers(i, n);
    }
}
