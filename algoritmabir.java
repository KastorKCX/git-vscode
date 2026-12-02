public class algoritmabir {
    public static void main(String[] args) {
        int[] dizi = {5, 2, 9, 1, 5, 6};
        int n = dizi.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (dizi[j] > dizi[j + 1]) {
                    // swap dizi[j] and dizi[j+1]
                    int temp = dizi[j];
                    dizi[j] = dizi[j + 1];
                    dizi[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        System.out.println("Sorted array:");
        for (int num : dizi) {
            System.out.print(num + " ");
        }
    }
}