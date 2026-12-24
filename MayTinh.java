import java.util.Scanner;
public class MayTinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số thứ nhất: ");

        int a = sc.nextInt();

        System.out.print("Nhập phép tính: ");

        String op = sc.next();

        System.out.print("Nhập số thứ hai: ");

        int b = sc.nextInt();

        switch(op) {
            case "+":
                int tong = a + b;
                System.out.println("Tổng là: " + tong);
                break;
            case "-":
                int hieu = a - b;
                System.out.println("Hiệu là: " + hieu);
                break;
            case "*":
                int tich = a * b;
                System.out.println("Tích là: " + tich);
                break;
            case "/":
                if (b == 0) {
                    System.out.println("Không thể chia cho 0");
                } else {
                    double thuong = (double) a / b;
                    System.out.println("Thương là:" + thuong);
                }
                break;

            default:
                System.out.println("Phep tinh ko hợp lệ");
        }


    }
}
