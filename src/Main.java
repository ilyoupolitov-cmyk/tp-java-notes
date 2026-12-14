import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre de notes : ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Note " + i + " : ");
            double note = sc.nextDouble();
        }
    }
}
