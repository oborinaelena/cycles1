import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        final int X = 5;
        final int Y = 10;
        final int Z = 15;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        boolean found = false;
        for (int value : arr) {
            if (value == X || value == Y || value == Z) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Данное значение имеется в константах");
        }

        scanner.close();
    }
}