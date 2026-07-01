package session04;

import java.util.Scanner;

public class TongChanLe2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Nhập kích thước
        System.out.print("Nhập số hàng của mảng: ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số cột của mảng: ");
        int cols = scanner.nextInt();

        int[][] arr = new int[rows][cols];
        int tongChan = 0;
        int tongLe = 0;

        // 2. Nhập giá trị và tính tổng
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phần tử [" + i + "][" + j + "]: ");
                arr[i][j] = scanner.nextInt();

                // Kiểm tra chẵn lẻ
                if (arr[i][j] % 2 == 0) {
                    tongChan += arr[i][j];
                } else {
                    tongLe += arr[i][j];
                }
            }
        }

        // 3. Hiển thị kết quả
        System.out.println("Tổng các số chẵn: " + tongChan);
        System.out.println("Tổng các số lẻ: " + tongLe);

        scanner.close();
    }
}
