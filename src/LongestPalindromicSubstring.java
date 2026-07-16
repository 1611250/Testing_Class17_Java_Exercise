import java.util.ArrayList;
import java.util.List;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String[] test= {
            "babad",
            "cbbd",
            "racecar",
            "a",
            "abcdef",
            "ccccc",
            "",
            null
        };
        for (String input: test)
        {
            System.out.println("Longest Palindromic Substring");
            System.out.println("  Input : " + (input == null ? "null" : "\"" + input + "\""));
            System.out.print("  Output: ");
            List<String> result= longestPalindromic(input);
            if (result.isEmpty())
            {
                System.out.print("\"\"");// In chuỗi rỗng
            }
            else
            {
                for (int i = 0; i < result.size(); i++) {
                    System.out.print("\"" +result.get(i) +"\"");
                    if (i!=result.size()-1) {
                        System.out.print(", ");
                    }
                }
            }
            System.out.println("\n----------------------------------------------------------------");
        }
    }
    /*
    Longest Palindromic Substring
    Mô tả: Tìm chuỗi con đối xứng (palindromic substring) dài nhất trong một chuỗi cho trước.
    Ví dụ:
        Input: "babad"
        Output: "bab" (hoặc "aba" , vì cả hai đều là chuỗi con đối xứng dài nhất)
     */
    public static List<String> longestPalindromic (String input)
    {
        List<String> result = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            return result;
        }
        // Tìm tất cả các chuỗi con đối xứng
        List<String> handle = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            for (int j = i + 1; j <= input.length(); j++) {
                if (Palindrome.checkPalindrome(input.substring(i, j)))
                {
                    handle.add(input.substring(i, j));
                }
            }
        }
        // Tìm độ dài lớn nhất của chuỗi
        int max=Integer.MIN_VALUE;
        for (String subString: handle) {
            if (subString.length()>max)
            {
                max=subString.length();
            }
        }
        // Lấy chuỗi con có đó dài lớn nhất
        for (String subString: handle)
        {
            if (subString.length()==max)
            {
                result.add(subString);
            }
        }
        return result;
    }
}
