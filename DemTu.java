import java.util.Scanner;
public class DemTu {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Nhập từ của bạn: ");
    String word = sc.nextLine();

    String clean = word.trim();
    String[] parts = clean.split("[\\s,]+");

    System.out.println(parts.length);
    }
    }
