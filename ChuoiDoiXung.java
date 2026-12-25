import java.util.Scanner;
public class ChuoiDoiXung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chữ: ");
        String word = sc.next();
        String text = "";
        int last = word.length() - 1;
        for(int i = last; i >= 0 ; i--) {
            text = text + word.charAt(i);
        }
        if (text.equals(word)) {
            System.out.println("Chuỗi đối xứng");
        } else {
            System.out.println("Chuỗi ko đối xứng");
        }

    }
}
