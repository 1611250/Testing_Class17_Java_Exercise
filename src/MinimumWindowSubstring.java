import java.util.ArrayList;
import java.util.List;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String[][] test={
            {"ADOBECODEBANC","ABC" },
            {"CNABECODEBANC","ABC" },
            {"a","a" },
            {"a","aa" },
            {"","a"},
            {"a",""},
            {"",""},
            {null,"a"},
            {"a",null},
            {null,null}
        };

        for (String[] input: test)
        {
            System.out.println("Longest Palindromic Substring");
            System.out.println("  Input : s = " + (input[0] == null ? "null" : "\"" + input[0] + "\"")
                    + ", t = " + (input[1] == null ? "null" : "\"" + input[1] + "\""));
            System.out.print("  Output: ");
            List<String> result= findSubstring(input[0],input[1]);
            if (result.isEmpty())
            {
                System.out.println("\"\"");// In chuỗi rỗng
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
    Minimum Window Substring
    Mô tả: Cho hai chuỗi s và t, tìm chuỗi con nhỏ nhất của s chứa tất cả các ký tự trong t.
    Ví dụ:
        Input: s = "ADOBECODEBANC" , t =  "ABC"
        Output: "BANC"
     */
    public static List<String> findSubstring (String s, String t)
    {
        List<String> result = new ArrayList<>();
        if (s == null || s.isEmpty() || t == null || t.isEmpty() || s.length() < t.length() ) {
            return result;
        }
        // Tìm tất cả các chuỗi con của chuỗi s có độ dài lớn hơn hoặc bằng chuỗi t
        List<String> handle = new ArrayList<>();
        for (int i = 0; i <= s.length()-t.length(); i++)
        {
            for (int j = i + t.length(); j <= s.length(); j++)
            {
                boolean isExist = true;
                for (int l = 0; l <t.length() ; l++)
                {
                    if (s.substring(i, j).indexOf(t.charAt(l))<0)
                    {
                        isExist = false;
                        break;
                    }
                }
                if (isExist)
                {
                    handle.add(s.substring(i, j));
                }
            }
        }
        //Tìm chuỗi con có độ dài nhỏ nhất
        int min=Integer.MAX_VALUE;
        for (String subString: handle) {
            if (subString.length()<min)
            {
                min=subString.length();
            }
        }
        for (String subString: handle)
        {
            if (subString.length()==min)
            {
                result.add(subString);
            }
        }
        return result;
    }
}
