public class TestMatrix2 {
    public static void main(String[] args) {
        int[][] table = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < table.length; i++) {            // Loop over rows
            for (int j = 0; j < table[i].length; j++) {     // Loop over columns
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }
}
