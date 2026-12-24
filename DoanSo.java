import java.util.Random;
import java.util.Scanner;

public class DoanSo {
    public static void main(String[] args) {
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        int secret = rd.nextInt(10) + 1;
        int a;

        do {
            System.out.print("Nhập số bạn chọn: ");
            a = sc.nextInt();

            if (a < secret) {
                System.out.println("Bạn cần đoán số lớn hơn");
            } else if (a > secret) {
                System.out.println("Bạn cần đoán số nhỏ hơn");
            } else {
                System.out.println("Bạn đã đoán đúng");
            }
        } while (a != secret);
    }
}