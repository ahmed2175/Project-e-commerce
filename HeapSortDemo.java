public class HeapSortDemo {

    static void heapify(int[] arr, int n, int i) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void heapSort(int[] arr) {

        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    static void printArray(int[] arr) {

        for (int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr1 = {14, 3, 22, 9, 11, 45, 0, 18, 7, 33};
        int[] arr2 = {90, 80, 70, 60, 50, 40, 30, 20, 10, 5};
        int[] arr3 = {105, -5, 42, 13, 88, -20, 64, 1, 50, 12};

        heapSort(arr1);
        heapSort(arr2);
        heapSort(arr3);

        printArray(arr1);
        printArray(arr2);
        printArray(arr3);
    }
}

