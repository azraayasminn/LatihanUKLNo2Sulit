import java.util.Scanner;

public class Matrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = sc.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = sc.nextInt();

        if (baris <= 0 || kolom <= 0) {
            System.out.println("Jumlah baris dan kolom harus lebih dari 0.");
            sc.close();
            return;
        }

        int[][] A = new int[baris][kolom];
        int[][] B = new int[baris][kolom];

        System.out.println("Masukkan elemen matriks A (baris per baris):");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("A[%d][%d]: ", i, j);
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Masukkan elemen matriks B (baris per baris):");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("B[%d][%d]: ", i, j);
                B[i][j] = sc.nextInt();
            }
        }

        int[][] C = new int[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("\nMatriks A:");
        printMatrix(A);
        System.out.println("\nMatriks B:");
        printMatrix(B);
        System.out.println("\nHasil A + B:");
        printMatrix(C);

        sc.close();
    }

    private static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

