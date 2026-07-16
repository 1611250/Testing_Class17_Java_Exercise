public class Palindrome {
    public static void main(String[] args) {
        String[] test = {
            "radar", "121",  "12321", "99999",  // TC 1: Chuỗi đối xứng lẻ -> Kết quả: true
            "ABBA", "1331",                     // TC 2: Chuỗi đối xứng chẵn -> Kết quả: true
            "hello", "02/02/2020",              // TC 3: Chuỗi không đối xứng -> Kết quả: false
            "a","1","@",                        // TC 4: Chỉ có 1 ký tự -> Kết quả: true
            "",                                 // TC 5: Chuỗi rỗng -> Kết quả: true
            null,                               // TC 6: Chuỗi null -> Kết quả: false
            "sator arepo tenet opera rotas",    // TC 7: Chuỗi text dài đối xứng -> Kết quả: true
             "(❁´◡`❁)"                         // TC 8: Chuối ký tự dài không đối xứng -> Kết quả: false
        };
        for (String input: test)
        {
            if (checkPalindrome(input)) {
                System.out.println("=> Kết quả: \"" + input + "\"" + " LÀ chuỗi đối xứng (true).");
            } else {
                System.out.println("=> Kết quả: " + (input == null ? "null" : "\"" + input + "\"") + " KHÔNG đối xứng (false).");
            }
        }
    }

    /*
    Kiểm Tra Chuỗi Đối Xứng
    Mô tả: Viết một hàm kiểm tra xem một chuỗi có phải là chuỗi đối xứng (palindrome) không.
    Yêu cầu:
        Hàm nhận vào một chuỗi.
        Trả về true nếu chuỗi là đối xứng, false nếu không
    */
    public static boolean checkPalindrome(String input)
    {
        // Chốt chặn: null không phải đối xứng.
        if (input == null) {
            return false;
        }

        // Chuỗi rỗng "" hoặc chuỗi 1 ký tự "a" luôn là chuỗi đối xứng
        if (input.length() <= 1) {
            return true;
        }

        char[] arrchar = input.toCharArray();
        for (int i = 0; i < arrchar.length / 2; i++) {
            // So sánh ký tự đầu và ký tự cuối đối xứng tương ứng
            if (arrchar[i] != arrchar[arrchar.length - 1 - i]) {
                return false; // Trả về false ngay lập tức khi thấy không khớp
            }
        }

        return true; // Duyệt hết vòng lặp mà không sai -> Đúng là đối xứng
    }
}
