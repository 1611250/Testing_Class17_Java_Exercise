public class FirstLetterWord {
    public static void main(String[] args) {
        String[] test = {
                "Hello, World!",                 // 1. Chuỗi cơ bản
                "   Java   is   awesome   ",     // 2. Nhiều khoảng trắng dư thừa ở đầu, giữa và cuối
                "ten_cua_ban",                    // 3. Chỉ có một từ
                " ",                             // 4. Chỉ có một khoảng trắng
                "     ",                         // 5. Nhiều khoảng trắng liên tiếp
                "",                              // 6. Chuỗi hoàn toàn rỗng
                null,                            // 7. Chuỗi null
                "Xin chào các bạn",              // 8. Chuỗi tiếng Việt có dấu câu
                "😊 😂",                         // 9. Emoji
                "(❁´◡`❁)"                       // 10. Chuỗi toàn kí tự
        };
        for (String str: test)
        {
            System.out.println("Chữ Cái Đầu Của Mỗi Từ");
            System.out.println("  Đầu vào: " + (str == null ? "null" : "\"" + str + "\""));
            System.out.println("  Đầu ra : " + (fistLetterWords(str).isEmpty()  ? "\"\"" : "\"" +  fistLetterWords(str) + "\"") );
            System.out.println("----------------------------------");
        }
    }
    
    /*
    In Chữ Cái Đầu Của Mỗi Từ
    Mô tả: Viết một hàm in ra chữ cái đầu tiên của mỗi từ trong một chuỗi.
    Yêu cầu:
        Hàm nhận vào một chuỗi.
        Trả về chuỗi chứa các chữ cái đầu của mỗi từ.
    */

    public static String fistLetterWords (String input)
    {
        // Tránh lỗi null hoặc chuỗi chỉ toàn khoảng trắng
        if (input==null || input.trim().isEmpty())
        {
            return "";
        }
        // Loại bỏ ký tự đặc biệt, emoji, giữ lại chữ, số và khoảng trắng
        String processedStr = input.replaceAll("[^\\p{L}\\p{N}\\s]", "");
        // Loại bỏ khoảng trắng ở đầu cuối
        String cleanStr = processedStr.trim();
        // Nếu sau khi lọc không còn chữ/số nào
        if (cleanStr.isEmpty()) {
            return "";
        }
        // Lấy chữ cái đầu của mỗi từ và nối lại bằng khoảng trắng
        StringBuilder result = new StringBuilder();
        String[] words = cleanStr.split("\\s+");
        for (int i = 0; i < words.length; i++)
        {
            String word = words[i];
            if (!word.isEmpty())
            {
                result.append(word.charAt(0));
                // Chỉ thêm khoảng trắng nếu KHÔNG PHẢI là từ cuối cùng
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }
        return result.toString();
    }
}
