public class TestMatrix3 {
    public static void main(String[] args) {
        int[][][] cube = new int[3][3][3];

        cube[0][0][0] = 1;
        cube[0][0][1] = 2;
        cube[0][0][2] = 3;

        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    System.out.println("cube[" + i + "][" + j + "][" + k + "] = " + cube[i][j][k]);
                }
            }
        }

        System.out.println(cube[0][0][1]);
    }
}
