import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mã thẻ: ");
        String maThe = sc.nextLine();

        if (!maThe.startsWith("TV")) {
            System.out.println("Thiếu tiền tố TV");
        }
        else if (!maThe.substring(2, 6).matches("\\d{4}")) {
            System.out.println("Năm không hợp lệ");
        }
        else if (!maThe.matches("^[A-Z]{2}\\d{9}$")) {
            System.out.println("Định dạng mã thẻ không hợp lệ");
        }
        else {
            System.out.println("Mã thẻ hợp lệ");
        }
    }
}
