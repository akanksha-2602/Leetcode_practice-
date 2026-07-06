import java.util.Scanner;

public class PrintReverseNumbers {
    static void numbers(int i, int n) {
        if(n<i){
            return;
        }
        System.out.println(n);
        PrintReverseNumbers.numbers(i,n-1);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter i and n ");
        int i = scan.nextInt();
        int n = scan.nextInt();
        PrintReverseNumbers.numbers(i, n);
    }
}
