public class main {

    static int[][] separate(int[] data) {
        int evenCount = 0, oddCount = 0;
        for (int v : data) {
            if (v % 2 == 0) evenCount++;
            else oddCount++;
        }

        int[] even = new int[evenCount];
        int[] odd = new int[oddCount];
        int e = 0, o = 0;
        for (int v : data) {
            if (v % 2 == 0) even[e++] = v;
            else odd[o++] = v;
        }

        return new int[][] { even, odd };
    }

    static void printArray(String title, int[] arr) {
        System.out.print(title + " : ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] data = { 1, 7, 8, 2, 3, 4, 5, 6, 9 };
        int[][] result = separate(data);

        printArray("원본 배열", data);
        printArray("짝수 배열", result[0]);
        printArray("홀수 배열", result[1]);
    }
}