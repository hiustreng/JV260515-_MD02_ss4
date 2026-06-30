package btvn_ss4;

import java.util.Scanner;

public class B2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số hàng của mảng: ");
        int soHang = scanner.nextInt();

        System.out.print("Nhập số cột của mảng: ");
        int soCot = scanner.nextInt();

        int[][] mang = new int[soHang][soCot];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                System.out.print("Phần tử [" + i + "][" + j + "]: ");
                mang[i][j] = scanner.nextInt();
            }
        }

        int tongChan = 0;
        int tongLe = 0;

        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                if (mang[i][j] % 2 == 0) {
                    tongChan += mang[i][j];
                } else {
                    tongLe += mang[i][j];
                }
            }
        }

        System.out.println("Tổng các số chẵn: " + tongChan);
        System.out.println("Tổng các số lẻ: " + tongLe);

        scanner.close();
    }
}