
public class PrintName {
    static void name(String n, int count) {

        if (count == 6) {
            return;
        }

        System.out.println(n);
        count++;
        PrintName.name(n,count);

    }

    public static void main(String[] args) {
        String input = "Akanksha";
        int count = 1;
        PrintName.name(input, count);
    }
}
