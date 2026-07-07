import java.util.Scanner;

public class BacktrackingNumber{
    static void backtracking(int i, int n){
        if(i<n){
            return;
        }
        BacktrackingNumber.backtracking(i-1,n);
        System.out.println(i);
    }

    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();
        int n = scan.nextInt();
        BacktrackingNumber.backtracking(i,n);
    }
}