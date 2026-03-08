import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số hàng: ");
        int rows = sc.nextInt();
        System.out.print("Nhập số cột: ");
        int cols = sc.nextInt();
        double[][] matrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++){
                System.out.print("Nhập phần tử [" + i + "][" + j +"]:");
                matrix[i][j] = sc.nextDouble();
            }
        }
        double max = matrix[0][0];
        int rowIndex = 0;
        int colIndex = 0;

        for (int i = 0; i < rows ; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                    rowIndex = i;
                    colIndex = j;
                }
            }
        }
        System.out.println("Giá trị lớn nhất: " + max);
        System.out.println("Tọa độ + [" + rowIndex +"][" + colIndex +"]");
    }
}
