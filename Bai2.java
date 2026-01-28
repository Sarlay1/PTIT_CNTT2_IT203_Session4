public class Bai2 {
    public static void main(String[] args) {
        String description = "Sách giáo khoa toán lớp 12, Kệ: A1-102, tình trạng mới";
        String key = "Kệ:";

        System.out.println("Chuỗi ban đầu: " + description);

        if (description.contains(key)) {
            int start = description.indexOf(key) + key.length();
            int end = description.indexOf(",", start);
            if (end == -1) end = description.length();

            String viTri = description.substring(start, end).trim();
            System.out.println("Mã vị trí: " + viTri);

            description = description.replace(key, "Vị trí lưu trữ:");
        }

        System.out.println("Chuỗi mới: " + description);
    }
}
