import java.time.LocalDateTime;

public class Bai3 {
    public static void main(String[] args) {

        int n = 10000;


        long start1 = System.currentTimeMillis();
        String s = "Thời gian: " + LocalDateTime.now() + "\n";
        for (int i = 1; i <= n; i++) {
            s = s + "MS" + i + " - 2026-01-28\n";
        }
        long end1 = System.currentTimeMillis();

        long start2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("Thời gian: " + LocalDateTime.now() + "\n");
        for (int i = 1; i <= n; i++) {
            sb.append("MS" + i + " - 2026-01-28\n");
        }
        String result = sb.toString();
        long end2 = System.currentTimeMillis();

        System.out.println("Dùng + : " + (end1 - start1) + " ms");
        System.out.println("Dùng StringBuilder: " + (end2 - start2) + " ms");
    }
}
