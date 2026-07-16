import java.util.LinkedHashSet;

public class RemoveRepeatedChars {
    public static void main(String[] args) {
        String[] test = {
                "banana",                     // TC 1: Lặp thường -> Kết quả mong muốn: "ban"
                "  hello   world  ",          // TC 2: Có dấu cách -> Kết quả: " helowrd"
                "JavAProgramming",            // TC 3: Chữ hoa chữ thường -> Kết quả: "JavAProgmin"
                "lập trình java",             // TC 4: Tiếng Việt -> Kết quả: "lập trình jav"
                "11223300",                   // TC 5: Toàn số -> Kết quả: "1230"
                "",                           // TC 6: Chuỗi rỗng -> Kết quả: ""
                null,                         // TC 7: Chuỗi null -> Kết quả: null
                "☆*: .｡. o(≧▽≦)o .｡.:*☆" };  // TC 8: Chuỗi toàn kí tự -> Kết quả: "☆*: .｡o(≧▽≦)"
        for (String input: test)
        {
            System.out.println(" Xóa Ký Tự Lặp Lại Trong Chuỗi");
            System.out.println("  Đầu vào: " + (input == null ? "null" : "\"" + input + "\""));
            System.out.println("  Đầu ra : " + (distinctChars(input) == null ? "null" : "\"" + distinctChars(input) + "\""));
            System.out.println("----------------------------------");        }
    }
    /*
    Xóa Ký Tự Lặp Lại Trong Chuỗi
    Mô tả: Viết một hàm xóa các ký tự lặp lại trong chuỗi, chỉ giữ lại ký tự xuất hiện đầu tiên của mỗi
    loại.
    Yêu cầu:
        Hàm nhận vào một chuỗi và trả về chuỗi mới không chứa ký tự lặp lại.
     */

    public static String distinctChars (String input)
    {
        if (input == null || input.isEmpty()) {
            return input;
        }

        // LinkedHashSet tự động lọc trùng và giữ nguyên thứ tự xuất hiện
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for (int i = 0; i < input.length(); i++) {
            set.add(input.charAt(i));
        }

        // Ghép các ký tự trong set lại thành chuỗi
        StringBuilder result = new StringBuilder();
        for (Character ch : set) {
            result.append(ch);
        }
        return result.toString();
    }
}
