public class CountWords {
    public static void main(String[] args) {
        String[] test = {
            "Hello, World!",                 // 1. Chuỗi cơ bản
            "   Java   is   awesome   ",     // 2. Nhiều khoảng trắng dư thừa ở đầu, giữa và cuối
            "ten_cua_ban",                   // 3. Chỉ có một từ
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
            System.out.println("Đếm số từ trong chuỗi");
            System.out.println("  Đầu vào: " + (str == null ? "null" : "\"" + str + "\""));
            System.out.println("  Đầu ra : " + countWords(str) );
            System.out.println("----------------------------------");
        }
    }
    /*
    Đếm số từ trong một chuỗi
    Mô tả: Viết một hàm đếm số từ trong một chuỗi.
    Yêu cầu:
        Hàm nhận vào một chuỗi.
        Trả về số từ trong chuỗi.
    */

    public static int countWords (String input)
    {
        // Tránh lỗi null hoặc chuỗi chỉ toàn khoảng trắng
        if (input==null || input.trim().isEmpty())
        {
            return 0;
        }
        // Loại bỏ ký tự đặc biệt, emoji, giữ lại chữ, số và khoảng trắng
        String processedStr = input.replaceAll("[^\\p{L}\\p{N}\\s]", "");
        // Loại bỏ khoảng trắng ở đầu cuối
        String cleanStr = processedStr.trim();
        // Nếu sau khi lọc không còn chữ/số nào
        if (cleanStr.isEmpty()) {
            return 0;
        }
        // Cắt chuỗi thành các từ,sau đó đếm số từ
        return cleanStr.split("\\s+").length;
    }
}
