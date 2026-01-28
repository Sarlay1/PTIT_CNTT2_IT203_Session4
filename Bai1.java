import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên sách: ");
        String tenSach = sc.nextLine().trim().replaceAll("\\s+", " ");

        System.out.print("Nhập tên tác giả: ");
        String tacGia = sc.nextLine().trim().replaceAll("\\s+", " ");

        System.out.print("Nhập thể loại: ");
        String theLoai = sc.nextLine(); // chỉ nhập cho đủ yêu cầu

        tenSach = tenSach.toUpperCase();

        String[] words = tacGia.toLowerCase().split(" ");
        tacGia = "";
        for (int i = 0; i < words.length; i++) {
            tacGia = tacGia
                    + words[i].substring(0, 1).toUpperCase()
                    + words[i].substring(1)
                    + " ";
        }
        tacGia = tacGia.trim();

        System.out.println(tenSach + " - Tác giả: " + tacGia);
    }
}
