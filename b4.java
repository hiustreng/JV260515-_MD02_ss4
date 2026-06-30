package btvn_ss4;

import java.util.Scanner;

public class b4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Mảng không có phần tử");
            scanner.close();
            return;
        }

        int[] mang = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            mang[i] = scanner.nextInt();
        }

        int[] mangChan = new int[n];
        int[] mangLe = new int[n];
        int demChan = 0;
        int demLe = 0;

        for (int i = 0; i < n; i++) {
            if (mang[i] % 2 == 0) {
                mangChan[demChan] = mang[i];
                demChan++;
            } else {
                mangLe[demLe] = mang[i];
                demLe++;
            }
        }

        int index = 0;
        for (int i = 0; i < demChan; i++) {
            mang[index] = mangChan[i];
            index++;
        }
        for (int i = 0; i < demLe; i++) {
            mang[index] = mangLe[i];
            index++;
        }

        System.out.println("Mảng sau khi sắp xếp:");
        for (int i = 0; i < n; i++) {
            System.out.print(mang[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}