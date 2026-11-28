public class main {

    // 1) передаём отдельный элемент
    static int triple(int x) {
        return x * 3;
    }

    // 2) передаём 1D-массив
    static int[] triple(int[] a) {
        int[] r = new int[a.length];
        for (int i = 0; i < a.length; i++) r[i] = triple(a[i]);
        return r;
    }

    // 3) передаём 2D-массив
    static int[][] triple(int[][] a) {
        int[][] r = new int[a.length][];
        for (int i = 0; i < a.length; i++) r[i] = triple(a[i]);
        return r;
    }

    // 4) передаём весь 3D-массив
    static int[][][] triple(int[][][] a) {
        int[][][] r = new int[a.length][][];
        for (int i = 0; i < a.length; i++) r[i] = triple(a[i]);
        return r;
    }

    static void print(String title, int[][][] a) {
        System.out.println("******* " + title + " *******");
        for (int[][] plane : a) {
            for (int[] row : plane) {
                for (int v : row) System.out.printf("%4d", v);
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][][] array = {
                {{2, 4, 5}, {8, 7, 6}},
                {{3, 5, 6}, {9, 12, 10}}
        };
        print("Source data", array);

        // Способ 1: по элементам
        int[][][] r1 = new int[2][2][3];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 3; k++)
                    r1[i][j][k] = triple(array[i][j][k]);
        print("Triple data (1: element)", r1);

        // Способ 2: по 1D-массивам
        int[][][] r2 = new int[2][2][];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                r2[i][j] = triple(array[i][j]);
        print("Triple data (2: 1D array)", r2);

        // Способ 3: по 2D-массивам
        int[][][] r3 = new int[2][][];
        for (int i = 0; i < 2; i++)
            r3[i] = triple(array[i]);
        print("Triple data (3: 2D array)", r3);

        // Способ 4: весь 3D-массив
        int[][][] r4 = triple(array);
        print("Triple data (4: 3D array)", r4);
    }
}