public class RemoveVowels {
    public static void main(String[] args) {
        String[] test = {
            "Hello World",       // Test case 1: Chuỗi thông thường chứa cả nguyên âm hoa và thường
            "Java Programming",  // Test case 2: Chứa nguyên âm 'a' và 'o'
            "AEIOUaeiou",        // Test case 3: Chỉ chứa nguyên âm
            "BCDFG bcdfg",       // Test case 4: Chỉ chứa phụ âm và khoảng trắng
            "12345 @#!",         // Test case 5: Chuỗi số và ký tự đặc biệt
            "",                  // Test case 6: Chuỗi rỗng
            null                 // Test case 7: Chuỗi null
        };
        for (String str:test)
        {
            System.out.println("Xóa Nguyên Âm Trong Chuỗi");
            System.out.println("  Đầu vào: " + (str == null ? "null" : "\"" + str + "\""));
            System.out.println("  Đầu ra : " + (removeVowels(str) == null ? "null" : "\"" + removeVowels(str) + "\""));
            System.out.println("----------------------------------");
        }
    }

    /*
    Xóa Nguyên Âm Trong Chuỗi
    Mô tả: Viết một hàm để xóa tất cả các nguyên âm (a, e, i, o, u) trong một chuỗi ký tự.
    Hàm sẽ nhận vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
    Yêu cầu:
    Hàm sẽ nhận vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
    Không sử dụng các hàm có sẵn để xóa ký tự.
    */
    public static String removeVowels(String str) {
        // Trả về chuỗi rỗng luôn nếu đầu vào là null hoặc rỗng
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        for (int j = 0; j < str.length(); j++) {
            switch(Character.toLowerCase(str.charAt(j))) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    break; // Nếu là nguyên âm, thì bỏ qua kiểm tra kí tự tiếp theo nếu còn
                default:
                    result.append(str.charAt(j));// Nếu không phải nguyên âm, thêm vào kết quả
            }
        }
        return result.toString();
    }
}
