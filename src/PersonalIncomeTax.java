import java.text.DecimalFormat;
import java.util.Scanner;

public class PersonalIncomeTax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Khởi tạo format định dạng tiền tệ: 1,000,000
        DecimalFormat formatter = new DecimalFormat("#,###.##");
        double income = 0.0;
        boolean isContinue;
        do {
            System.out.print("Nhập thu nhập hàng năm của bạn (đồng): ");
            String input = scanner.nextLine();
            try {
                income = Double.parseDouble(input);
                if (income < 0) {
                    System.out.println("----------------------------------------");
                    System.out.println("Nhập liệu không hợp lệ! Thu nhập hàng năm phải lớn hơn hoặc bằng 0 đồng.");
                    isContinue = true;
                } else {
                    isContinue = false;
                }
            } catch (NumberFormatException e) { // Bắt chính xác lỗi định dạng số thay vì Exception chung
                System.out.println("----------------------------------------");
                System.out.println("Nhập sai! Vui lòng nhập số hợp lệ (không bao gồm ký tự hoặc khoảng trắng).");
                isContinue = true;
            }
        } while (isContinue);
        System.out.println("----------------------------------------");
        // In ra kết quả đã được format
        System.out.printf("Số thuế thu nhập phải nộp là: %s đồng\n", formatter.format(calculateTax(income)));
        scanner.close();
    }

    /* Mô tả: Viết một chương trình Java tính thuế thu nhập cá nhân dựa trên mức thu nhập hàng năm của
    một người. Chương trình sẽ yêu cầu người dùng nhập thu nhập hàng năm và sau đó tính thuế dựa
    trên các mức thuế sau:
            1.Thu nhập từ 0 đến 5 triệu đồng: 5%
            2.Thu nhập từ 5 triệu đến 10 triệu đồng: 10%
            3.Thu nhập từ 10 triệu đến 18 triệu đồng: 15%
            4.Thu nhập từ 18 triệu đến 32 triệu đồng: 20%
            5.Thu nhập từ 32 triệu đến 52 triệu đồng: 25%
            6.Thu nhập từ 52 triệu đến 80 triệu đồng: 30%
            7.Thu nhập trên 80 triệu đồng: 35%
    Yêu cầu:
            1.Nhập thu nhập hàng năm từ người dùng.
            2.Tính số thuế phải trả theo từng mức thuế suất.
            3.Xuất số thuế phải trả.
    */
    public static double calculateTax (double income)
    {
        // Các mốc thu nhập
        final double LIMIT_LEVEL_1 = 5_000_000.0;
        final double LIMIT_LEVEL_2 = 10_000_000.0;
        final double LIMIT_LEVEL_3 = 18_000_000.0;
        final double LIMIT_LEVEL_4 = 32_000_000.0;
        final double LIMIT_LEVEL_5 = 52_000_000.0;
        final double LIMIT_LEVEL_6 = 80_000_000.0;

        // Các mức thuế suất tương ứng
        final double RATE_LEVEL_1 = 0.05; // 5%
        final double RATE_LEVEL_2 = 0.10; // 10%
        final double RATE_LEVEL_3 = 0.15; // 15%
        final double RATE_LEVEL_4 = 0.20; // 20%
        final double RATE_LEVEL_5 = 0.25; // 25%
        final double RATE_LEVEL_6 = 0.30; // 30%
        final double RATE_LEVEL_7 = 0.35; // 35%

        double tax;
        if (income <= LIMIT_LEVEL_1)// Thuế của thu nhập từ 0 đến 5 triệu đồng
        {
            tax = income * RATE_LEVEL_1;
        } else if (income <= LIMIT_LEVEL_2)// Thuế của thu nhập từ 5 triệu đến 10 triệu đồng
        {
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (income - LIMIT_LEVEL_1) * RATE_LEVEL_2;
        } else if (income <= LIMIT_LEVEL_3)// Thuế của thu nhập từ 10 đến 18 triệu đồng
        {
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (LIMIT_LEVEL_2 - LIMIT_LEVEL_1) * RATE_LEVEL_2
                    + (income - LIMIT_LEVEL_2) * RATE_LEVEL_3;
        } else if (income <= LIMIT_LEVEL_4)// Thuế của thu nhập từ 18 đến 32 triệu đồng
        {
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (LIMIT_LEVEL_2 - LIMIT_LEVEL_1) * RATE_LEVEL_2
                    + (LIMIT_LEVEL_3 - LIMIT_LEVEL_2) * RATE_LEVEL_3
                    + (income - LIMIT_LEVEL_3) * RATE_LEVEL_4;
        } else if (income <= LIMIT_LEVEL_5)// Thuế của thu nhập từ 32 đến 52 triệu đồng
        {
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (LIMIT_LEVEL_2 - LIMIT_LEVEL_1) * RATE_LEVEL_2
                    + (LIMIT_LEVEL_3 - LIMIT_LEVEL_2) * RATE_LEVEL_3
                    + (LIMIT_LEVEL_4 - LIMIT_LEVEL_3) * RATE_LEVEL_4
                    + (income - LIMIT_LEVEL_4) * RATE_LEVEL_5;
        } else if (income <= LIMIT_LEVEL_6)// Thuế của thu nhập từ 52 đến 80 triệu đồng
        {
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (LIMIT_LEVEL_2 - LIMIT_LEVEL_1) * RATE_LEVEL_2
                    + (LIMIT_LEVEL_3 - LIMIT_LEVEL_2) * RATE_LEVEL_3
                    + (LIMIT_LEVEL_4 - LIMIT_LEVEL_3) * RATE_LEVEL_4
                    + (LIMIT_LEVEL_5 - LIMIT_LEVEL_4) * RATE_LEVEL_5
                    + (income - LIMIT_LEVEL_5) * RATE_LEVEL_6;
        } else {// Thuế của thu nhập trên 80 triệu đồng
            tax = (LIMIT_LEVEL_1 * RATE_LEVEL_1)
                    + (LIMIT_LEVEL_2 - LIMIT_LEVEL_1) * RATE_LEVEL_2
                    + (LIMIT_LEVEL_3 - LIMIT_LEVEL_2) * RATE_LEVEL_3
                    + (LIMIT_LEVEL_4 - LIMIT_LEVEL_3) * RATE_LEVEL_4
                    + (LIMIT_LEVEL_5 - LIMIT_LEVEL_4) * RATE_LEVEL_5
                    + (LIMIT_LEVEL_6 - LIMIT_LEVEL_5) * RATE_LEVEL_6
                    + (income - LIMIT_LEVEL_6) * RATE_LEVEL_7;
        }
        return tax;
    }
}