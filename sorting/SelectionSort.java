public class SelectionSort {

    // Function to perform Selection Sort
    public static void selectionSort(int[] arr) {
        int n = arr.length;

        // Outer loop for each position in the array
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i; // Assume the current position holds the smallest element

            // Inner loop to find the minimum element in the unsorted part
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Update index of the minimum element
                }
            }

            // Swap the found minimum with the current position
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Utility function to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Main method to test the sorting
    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11};
        System.out.println("Original Array:");
        printArray(data);

        selectionSort(data);

        System.out.println("Sorted Array:");
        printArray(data);
    }
}
