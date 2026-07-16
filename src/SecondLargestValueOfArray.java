import java.util.Arrays;

public class SecondLargestValueOfArray {
    public static void main(String[] args) {
        int[][] test = {
                {1, 3, 4, 5, 0, 2}, // TC 1: Mảng thông thường -> Kết quả: 4
                {10, 5, 10},        // TC 2: Có phần tử trùng với max -> Kết quả: 5
                {3},                // TC 3: Chỉ có 1 phần tử -> Kết quả: Integer.MIN_VALUE
                {8, 8, 8},          // TC 4: Các phần tử bằng nhau -> Kết quả: Integer.MIN_VALUE
                {-5, -1, -10, -3},  // TC 5: Mảng toàn số âm -> Kết quả: -3
                {},                 // TC 6: Mảng rỗng -> Kết quả: Integer.MIN_VALUE
                null                // TC 7: Mảng rỗng -> Kết quả: Integer.MIN_VALUE
        };
        for (int[] arr: test) {
            System.out.println("Tìm Giá Trị Lớn Thứ Hai Trong Mảng");
            System.out.println("  Đầu vào: " + Arrays.toString(arr));
            System.out.println("  Đầu ra : " + (findSecondMax(arr) == Integer.MIN_VALUE ? "Integer.MIN_VALUE" : findSecondMax(arr)));
            System.out.println("----------------------------------");
        }
    }

    /*
    Tìm Giá Trị Lớn Thứ Hai Trong Mảng
    Mô tả: Viết một hàm để tìm giá trị lớn thứ hai trong một mảng số nguyên. Hàm sẽ nhận vào một
    mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
    Yêu cầu:
        Hàm sẽ nhận vào một mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
        Nếu mảng có ít hơn hai phần tử, trả về một giá trị đặc biệt (ví dụ: Integer.MIN_VALUE).
    */
    public static int findSecondMax(int[] intArr) {
        //Nếu mảng null hoặc có ít hơn 2 phần tử thì trả về Integer.MIN_VALUE
        if (intArr == null || intArr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int num: intArr) {
            if (num > max) // 1. Nếu tìm thấy số lớn hơn cả max hiện tại
            {
                secondMax = max; // Cập nhật số lớn thứ hai cũ thành max cũ
                max = num;       // Cập nhật số lớn nhất mới
            }
            else if (num<max && num>secondMax) // 2. Nếu số lớn hơn secondMax nhưng nhỏ hơn max (để tránh trùng lặp)
            {
                secondMax = num;
            }
        }
        return secondMax;
    }
}

