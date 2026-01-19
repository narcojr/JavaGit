public class TestMatrix1 {
    public static void main(String[] args) {
        int[][] matrix = new int[3][3];

        matrix[0][0] = 1;
        matrix[0][1] = 2;
        matrix[0][2] = 3;
        matrix[1][0] = 4;
        matrix[1][1] = 5;
        matrix[1][2] = 6;

        System.out.println(matrix[0][1]);  // Output: 2 (first row, second column)
        System.out.println(matrix[2][2]);  // Output: 9 (third row, third column)
    }
}
