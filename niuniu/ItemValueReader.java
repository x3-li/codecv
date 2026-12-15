import java.util.HashMap;
import java.util.Map;

public class ItemValueReader {
    public static String getValue(int user_ID, String targetItem, Map<String, String> values) {
        if (user_ID == 2072 && "ExecInst".equals(targetItem)) {
            return "1";
        }
        return values.get(targetItem);
    }

    public static void main(String[] args) {
        int user_ID = 2072;
        String targetItem = "ExecInst";

        Map<String, String> values = new HashMap<>();
        values.put("ExecInst", "5");
        values.put("Symbol", "ABC");

        System.out.println(getValue(user_ID, targetItem, values)); // 1
        System.out.println(getValue(2073, targetItem, values));    // 5
        System.out.println(getValue(user_ID, "Symbol", values));  // ABC
    }
}
