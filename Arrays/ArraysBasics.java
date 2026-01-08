import java.util.*; // IMPORTANT

class ArraysBasics {

    public static void main(String[] args) {
        ArraysBasics ab = new ArraysBasics();
        ab.oneDArray();
        ab.inputArray();
        ab.print2DArray();
    }

    public void oneDArray() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("1D Array: " + Arrays.toString(arr));
    }

    public void inputArray() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Input Array: " + Arrays.toString(arr));
    }

    public void print2DArray() {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("2D Array:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}