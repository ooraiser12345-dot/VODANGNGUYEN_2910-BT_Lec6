package Lec6;

import java.util.Scanner;
import java.util.Arrays;

public class lec6_bt5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] a = new int[n];
        nhapMang(a, n, scanner);
        hienThiMang(a, n);
        daoNguocMang(a, n);
        hienThiSoChan(a, n);
        tongChiaHet3va5(a, n);
        sapXepTangDan(a, n);
        sapXepGiamDan(a, n);
    }

    public static void nhapMang(int[] a, int n, Scanner scanner) {
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử " + (i + 1) + ": ");
            a[i] = scanner.nextInt();
        }
    }

    public static void hienThiMang(int[] a, int n) {
        System.out.print("Các số trong mảng: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void daoNguocMang(int[] a, int n) {
        System.out.print("Mảng đảo ngược: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void hienThiSoChan(int[] a, int n) {
        System.out.print("Các số chẵn trong mảng: ");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }

    public static void tongChiaHet3va5(int[] a, int n) {
        int tong = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 3 == 0 && a[i] % 5 == 0) {
                tong += a[i];
            }
        }
        System.out.println("Tổng các phần tử chia hết cho 3 và 5: " + tong);
    }

    public static void sapXepTangDan(int[] a, int n) {
        Arrays.sort(a, 0, n);
        System.out.print("Mảng sắp xếp tăng dần: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void sapXepGiamDan(int[] a, int n) {
        Arrays.sort(a, 0, n);
        System.out.print("Mảng sắp xếp giảm dần: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

}
