package btvn_ss4;

import java.util.Scanner;

public class b3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();

        int[] mang = new int[n];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            mang[i] = scanner.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            int idxMax = i;
            for (int j = i + 1; j < n; j++) {
                if (mang[j] > mang[idxMax]) {
                    idxMax = j;
                }
            }
            int temp = mang[idxMax];
            mang[idxMax] = mang[i];
            mang[i] = temp;
        }

        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int i = 0; i < n; i++) {
            System.out.print(mang[i] + " ");
        }
        System.out.println();

        System.out.print("Nhập số cần tìm: ");
        int soCanTim = scanner.nextInt();

        int viTriTuyenTinh = -1;
        for (int i = 0; i < n; i++) {
            if (mang[i] == soCanTim) {
                viTriTuyenTinh = i + 1;
                break;
            }
        }

        if (viTriTuyenTinh != -1) {
            System.out.println("Tìm kiếm tuyến tính: Số " + soCanTim + " có tại vị trí " + viTriTuyenTinh);
        } else {
            System.out.println("Tìm kiếm tuyến tính: Không tìm thấy số " + soCanTim);
        }

        int viTriNhiPhan = -1;
        int low = 0;
        int high = n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (mang[mid] == soCanTim) {
                viTriNhiPhan = mid + 1;
                break;
            } else if (mang[mid] < soCanTim) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        if (viTriNhiPhan != -1) {
            System.out.println("Tìm kiếm nhị phân: Số " + soCanTim + " có tại vị trí " + viTriNhiPhan);
        } else {
            System.out.println("Tìm kiếm nhị phân: Không tìm thấy số " + soCanTim);
        }

    }
}