import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoSumII {
    public static void main(String[] args) {
        Object[][] test = {
                {new int[]{2, 2, 3, 3, 4, 4}, 6},
                {new int[]{-5, -1, 0, 2, 25}, -3},
                {new int[]{-5, -1, 0, 1, 5}, 0},
                {new int[]{2, 7, 11, 15}, 9},
                {new int[]{9}, 9},
                {new int[]{}, 9}
        };
        for (Object[] objects : test) {
            // Ép kiểu (cast) dữ liệu từ Object về đúng kiểu ban đầu
            int[] numbers = (int[]) objects[0];
            int target = (int) objects[1];
            List<int[]> result = twoSum(numbers, target);
            System.out.println("Two Sum II - Input Array Is Sorted");
            System.out.println(" Input : numbers =" + Arrays.toString(numbers) + ", target = " + target);
            System.out.print(" Output: ");
            if (result.isEmpty()) {
                System.out.print(result);
            } else {
                for (int j = 0; j < result.size(); j++) {
                    System.out.print(Arrays.toString(result.get(j)));
                    if (j < result.size() - 1) {
                        System.out.print("; ");
                    }
                }
            }
            System.out.println("\n----------------------------------------------------------------");
        }
    }

    /*
    Two Sum II - Input Array Is Sorted
    Mô tả: Cho một mảng đã được sắp xếp tăng dần và một số nguyên target, hãy tìm hai số trong
    mảng có tổng bằng target và trả về chỉ số (index) của chúng (bắt đầu từ 1).
    Ví dụ:
    Input: numbers = [2,7,11,15], target = 9
    Output: [1,2]
     */
    public static List<int[]> twoSum(int[] numbers, int target) {
        List<int[]> results = new ArrayList<>();
        //Nếu mảng null hoặc có ít hơn 2 phần tử thì trả về list rỗng
        if (numbers == null || numbers.length < 2) {
            return results;
        }
        // Duyệt 2 vòng lặp để tìm ra các cặp số phù hợp
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    results.add(new int[]{i + 1, j + 1});
                }
            }
        }
        return results;
    }
}
