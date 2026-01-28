import java.util.regex.*;

public class Bai5 {
    public static void main(String[] args) {

        String[] logs = {
                "2024-05-20 | User: NguyenVanA | Action: BORROW | BookID: BK12345",
                "2024-05-21 | User: TranVanB | Action: RETURN | BookID: BK12345",
                "2024-05-22 | User: NguyenVanA | Action: BORROW | BookID: BK67890"
        };

        String regex = "(\\d{4}-\\d{2}-\\d{2}) \\| User: (\\w+) \\| Action: (BORROW|RETURN) \\| BookID: (\\w+)";
        Pattern p = Pattern.compile(regex);

        int borrow = 0;
        int ret = 0;

        for (int i = 0; i < logs.length; i++) {
            Matcher m = p.matcher(logs[i]);
            if (m.find()) {
                String date = m.group(1);
                String user = m.group(2);
                String action = m.group(3);
                String book = m.group(4);

                System.out.println(date + " - " + user + " - " + action + " - " + book);

                if (action.equals("BORROW")) borrow++;
                else ret++;
            }
        }

        System.out.println("BORROW: " + borrow);
        System.out.println("RETURN: " + ret);
    }
}
