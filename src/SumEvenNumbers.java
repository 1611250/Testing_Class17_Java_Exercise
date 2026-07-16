import java.text.DecimalFormat;

public class SumEvenNumbers {
    public static void main(String[] args) {
        int[] test= {
                10,  // TC 1: Số chẵn thông thường (0 + 2 + 4 + 6 + 8 + 10) -> Kết quả: 30
                5,   // TC 2: Số lẻ (0 + 2 + 4) -> Kết quả: 6
                0,   // TC 3: Biên nhỏ nhất -> Kết quả: 0
                1,   // TC 4: Số lẻ nhỏ nhất -> Kết quả: 0
                -5,  // TC 5: Số âm (không hợp lệ theo đề bài) -> Kết quả: 0
                Integer.MAX_VALUE, // TC 6: Số nguyên dương lớn nhất
                Integer.MIN_VALUE  // TC 7: Số nguyên âm nhỏ nhất
        };
        DecimalFormat formatter = new DecimalFormat("#,###");
        for (int n: test)
        {
            // Định dạng tên hiển thị cho các case đặc biệt
            String nStr;
            if (n == Integer.MAX_VALUE) {
                nStr = "Integer.MAX_VALUE (" + formatter.format(n)+ ")";
            } else if (n == Integer.MIN_VALUE) {
                nStr = "Integer.MIN_VALUE (" + formatter.format(n)+ ")";
            } else {
                nStr = formatter.format(n);
            }
            System.out.println("n = " + nStr + " -> Tổng chẵn: " + formatter.format(sumEvenNum(n)));
        }
    }

    /*
    Tính Tổng Các Số Chẵn
    Mô tả: Viết một hàm tính tổng các số chẵn từ 0 đến một số nguyên dương n cho trước.
    Yêu cầu:
        Hàm nhận vào một số nguyên dương n.
        Trả về tổng của tất cả các số chẵn từ 0 đến n.
     */
    public static long sumEvenNum(int endNum)
    {
        if (endNum < 0) return 0;

        // Tìm số lượng số chẵn (k) từ 1 đến n (không tính số 0 vì cộng 0 không đổi giá trị)
        long k = endNum / 2;

        // Công thức tính nhanh tổng cấp số cộng các số chẵn: k * (k + 1)
        return k * (k + 1);
    }
}
